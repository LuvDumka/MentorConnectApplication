package com.mentorconnect.data.repository

import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import com.mentorconnect.data.model.ReviewDto
import com.mentorconnect.data.model.UserDto
import com.mentorconnect.domain.model.Review
import com.mentorconnect.domain.model.User
import com.mentorconnect.domain.repository.UserRepository
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await
import javax.inject.Inject

class UserRepositoryImpl @Inject constructor(
    private val firestore: FirebaseFirestore
) : UserRepository {

    private val usersCollection = firestore.collection("users")
    private val reviewsCollection = firestore.collection("reviews")

    override suspend fun createUser(user: User): Result<Unit> {
        return try {
            val dto = UserDto.fromDomain(user)
            usersCollection.document(user.uid).set(dto).await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun updateUser(user: User): Result<Unit> {
        return try {
            val dto = UserDto.fromDomain(user)
            usersCollection.document(user.uid).set(dto).await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getUserById(uid: String): Result<User> {
        return try {
            val snapshot = usersCollection.document(uid).get().await()
            val dto = snapshot.toObject(UserDto::class.java)
                ?: throw Exception("User not found")
            Result.success(dto.toDomain())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override fun observeUser(uid: String): Flow<User?> = callbackFlow {
        val listener = usersCollection.document(uid)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    trySend(null)
                    return@addSnapshotListener
                }
                val user = snapshot?.toObject(UserDto::class.java)?.toDomain()
                trySend(user)
            }
        awaitClose { listener.remove() }
    }

    override suspend fun getMentors(): Result<List<User>> {
        return try {
            // Try the indexed query first (requires composite index: role ASC, rating DESC)
            val snapshot = try {
                usersCollection
                    .whereEqualTo("role", "mentor")
                    .orderBy("rating", Query.Direction.DESCENDING)
                    .get()
                    .await()
            } catch (e: Exception) {
                // Fallback: if composite index is missing, query without orderBy
                // and sort client-side instead
                usersCollection
                    .whereEqualTo("role", "mentor")
                    .get()
                    .await()
            }
            val mentors = snapshot.documents.mapNotNull {
                it.toObject(UserDto::class.java)?.toDomain()
            }.sortedByDescending { it.rating }
            Result.success(mentors)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override fun observeMentors(): Flow<List<User>> = callbackFlow {
        val listener = usersCollection
            .whereEqualTo("role", "mentor")
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    trySend(emptyList())
                    return@addSnapshotListener
                }
                val mentors = snapshot?.documents?.mapNotNull {
                    it.toObject(UserDto::class.java)?.toDomain()
                } ?: emptyList()
                trySend(mentors)
            }
        awaitClose { listener.remove() }
    }

    override suspend fun searchMentors(query: String): Result<List<User>> {
        return try {
            // Firestore doesn't support full-text search natively.
            // We fetch all mentors and filter client-side for a free-tier solution.
            val snapshot = usersCollection
                .whereEqualTo("role", "mentor")
                .get()
                .await()
            val mentors = snapshot.documents.mapNotNull {
                it.toObject(UserDto::class.java)?.toDomain()
            }.filter { mentor ->
                val q = query.lowercase()
                mentor.displayName.lowercase().contains(q) ||
                        mentor.bio.lowercase().contains(q) ||
                        mentor.expertise.any { it.lowercase().contains(q) } ||
                        mentor.industry.lowercase().contains(q)
            }
            Result.success(mentors)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getMentorsByExpertise(expertise: String): Result<List<User>> {
        return try {
            val snapshot = usersCollection
                .whereEqualTo("role", "mentor")
                .whereArrayContains("expertise", expertise)
                .get()
                .await()
            val mentors = snapshot.documents.mapNotNull {
                it.toObject(UserDto::class.java)?.toDomain()
            }
            Result.success(mentors)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun updateFcmToken(uid: String, token: String): Result<Unit> {
        return try {
            usersCollection.document(uid).update("fcmToken", token).await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getReviewsForMentor(mentorId: String): Result<List<Review>> {
        return try {
            val snapshot = reviewsCollection
                .whereEqualTo("mentorId", mentorId)
                .get()
                .await()
            val reviews = snapshot.documents.mapNotNull {
                it.toObject(ReviewDto::class.java)?.toDomain()
            }.sortedByDescending { it.createdAt }
            Result.success(reviews)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun addReview(review: Review): Result<Unit> {
        return try {
            val dto = ReviewDto.fromDomain(review)
            reviewsCollection.add(dto).await()

            // Update mentor's average rating
            val reviews = getReviewsForMentor(review.mentorId).getOrDefault(emptyList())
            val avgRating = if (reviews.isNotEmpty()) {
                reviews.map { it.rating }.average()
            } else {
                review.rating.toDouble()
            }
            usersCollection.document(review.mentorId).update(
                mapOf(
                    "rating" to avgRating,
                    "totalSessions" to reviews.size
                )
            ).await()

            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
