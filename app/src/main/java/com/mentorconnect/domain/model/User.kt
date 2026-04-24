package com.mentorconnect.domain.model

/**
 * Domain model representing a user (mentor or mentee).
 */
data class User(
    val uid: String = "",
    val displayName: String = "",
    val email: String = "",
    val role: String = "", // "mentor" or "mentee"
    val photoUrl: String = "",
    val bio: String = "",
    val expertise: List<String> = emptyList(),
    val industry: String = "",
    val yearsOfExperience: Int = 0,
    val rating: Double = 0.0,
    val totalSessions: Int = 0,
    val fcmToken: String = "",
    val createdAt: Long = System.currentTimeMillis()
) {
    val isMentor: Boolean get() = role == "mentor"
    val isMentee: Boolean get() = role == "mentee"

    val initials: String
        get() = displayName.split(" ")
            .take(2)
            .mapNotNull { it.firstOrNull()?.uppercase() }
            .joinToString("")
}
