package com.mentorconnect.domain.model

/**
 * Domain model for a booking between a mentor and mentee.
 */
data class Booking(
    val id: String = "",
    val mentorId: String = "",
    val menteeId: String = "",
    val mentorName: String = "",
    val menteeName: String = "",
    val date: String = "", // "2026-04-15"
    val startTime: String = "", // "10:00"
    val endTime: String = "", // "11:00"
    val status: String = "confirmed", // confirmed, completed, cancelled
    val jitsiRoomId: String = "",
    val slotId: String = "",
    val notes: String = "",
    val createdAt: Long = System.currentTimeMillis()
) {
    val isConfirmed get() = status == "confirmed"
    val isCompleted get() = status == "completed"
    val isCancelled get() = status == "cancelled"
    val displayTime get() = "$startTime - $endTime"
}
