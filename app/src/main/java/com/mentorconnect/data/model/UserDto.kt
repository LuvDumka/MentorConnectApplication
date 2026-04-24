package com.mentorconnect.data.model

import com.google.firebase.firestore.DocumentId
import com.google.firebase.firestore.ServerTimestamp
import com.mentorconnect.domain.model.User
import java.util.Date

/**
 * Firestore DTO for User documents.
 */
data class UserDto(
    @DocumentId val uid: String = "",
    val displayName: String = "",
    val email: String = "",
    val role: String = "",
    val photoUrl: String = "",
    val bio: String = "",
    val expertise: List<String> = emptyList(),
    val industry: String = "",
    val yearsOfExperience: Int = 0,
    val rating: Double = 0.0,
    val totalSessions: Int = 0,
    val fcmToken: String = "",
    @ServerTimestamp val createdAt: Date? = null
) {
    fun toDomain() = User(
        uid = uid,
        displayName = displayName,
        email = email,
        role = role,
        photoUrl = photoUrl,
        bio = bio,
        expertise = expertise,
        industry = industry,
        yearsOfExperience = yearsOfExperience,
        rating = rating,
        totalSessions = totalSessions,
        fcmToken = fcmToken,
        createdAt = createdAt?.time ?: System.currentTimeMillis()
    )

    companion object {
        fun fromDomain(user: User) = UserDto(
            uid = user.uid,
            displayName = user.displayName,
            email = user.email,
            role = user.role,
            photoUrl = user.photoUrl,
            bio = user.bio,
            expertise = user.expertise,
            industry = user.industry,
            yearsOfExperience = user.yearsOfExperience,
            rating = user.rating,
            totalSessions = user.totalSessions,
            fcmToken = user.fcmToken
        )
    }
}
