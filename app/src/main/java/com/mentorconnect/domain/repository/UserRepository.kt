package com.mentorconnect.domain.repository

import com.mentorconnect.domain.model.Review
import com.mentorconnect.domain.model.User
import kotlinx.coroutines.flow.Flow

/**
 * Repository interface for user profile operations.
 */
interface UserRepository {
    suspend fun createUser(user: User): Result<Unit>
    suspend fun updateUser(user: User): Result<Unit>
    suspend fun getUserById(uid: String): Result<User>
    fun observeUser(uid: String): Flow<User?>
    suspend fun getMentors(): Result<List<User>>
    fun observeMentors(): Flow<List<User>>
    suspend fun searchMentors(query: String): Result<List<User>>
    suspend fun getMentorsByExpertise(expertise: String): Result<List<User>>
    suspend fun updateFcmToken(uid: String, token: String): Result<Unit>
    suspend fun getReviewsForMentor(mentorId: String): Result<List<Review>>
    suspend fun addReview(review: Review): Result<Unit>
}
