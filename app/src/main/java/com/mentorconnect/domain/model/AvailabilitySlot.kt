package com.mentorconnect.domain.model

/**
 * Domain model representing an availability slot set by a mentor.
 */
data class AvailabilitySlot(
    val id: String = "",
    val mentorId: String = "",
    val date: String = "", // "2026-04-15"
    val startTime: String = "", // "10:00"
    val endTime: String = "", // "11:00"
    val isBooked: Boolean = false,
    val createdAt: Long = System.currentTimeMillis()
) {
    val displayTime get() = "$startTime - $endTime"
}
