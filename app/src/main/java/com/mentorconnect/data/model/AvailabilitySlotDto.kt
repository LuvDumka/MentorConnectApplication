package com.mentorconnect.data.model

import com.google.firebase.firestore.DocumentId
import com.google.firebase.firestore.ServerTimestamp
import com.mentorconnect.domain.model.AvailabilitySlot
import java.util.Date

data class AvailabilitySlotDto(
    @DocumentId val id: String = "",
    val mentorId: String = "",
    val date: String = "",
    val startTime: String = "",
    val endTime: String = "",
    val isBooked: Boolean = false,
    @ServerTimestamp val createdAt: Date? = null
) {
    fun toDomain() = AvailabilitySlot(
        id = id,
        mentorId = mentorId,
        date = date,
        startTime = startTime,
        endTime = endTime,
        isBooked = isBooked,
        createdAt = createdAt?.time ?: System.currentTimeMillis()
    )

    companion object {
        fun fromDomain(slot: AvailabilitySlot) = AvailabilitySlotDto(
            id = slot.id,
            mentorId = slot.mentorId,
            date = slot.date,
            startTime = slot.startTime,
            endTime = slot.endTime,
            isBooked = slot.isBooked
        )
    }
}
