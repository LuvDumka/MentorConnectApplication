package com.mentorconnect.domain.model

/**
 * Domain model for a session review left by a mentee.
 */
data class Review(
    val id: String = "",
    val bookingId: String = "",
    val mentorId: String = "",
    val menteeId: String = "",
    val menteeName: String = "",
    val rating: Int = 0, // 1-5
    val comment: String = "",
    val createdAt: Long = System.currentTimeMillis()
)
