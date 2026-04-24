package com.mentorconnect.domain.model

/**
 * Domain model for a chat message within a booking session.
 */
data class ChatMessage(
    val id: String = "",
    val bookingId: String = "",
    val senderId: String = "",
    val senderName: String = "",
    val text: String = "",
    val timestamp: Long = System.currentTimeMillis(),
    val type: String = "text" // "text" or "link"
)
