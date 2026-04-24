package com.mentorconnect.data.model

import com.google.firebase.firestore.DocumentId
import com.google.firebase.firestore.ServerTimestamp
import com.mentorconnect.domain.model.Booking
import java.util.Date

data class BookingDto(
    @DocumentId val id: String = "",
    val mentorId: String = "",
    val menteeId: String = "",
    val mentorName: String = "",
    val menteeName: String = "",
    val date: String = "",
    val startTime: String = "",
    val endTime: String = "",
    val status: String = "confirmed",
    val jitsiRoomId: String = "",
    val slotId: String = "",
    val notes: String = "",
    @ServerTimestamp val createdAt: Date? = null
) {
    fun toDomain() = Booking(
        id = id,
        mentorId = mentorId,
        menteeId = menteeId,
        mentorName = mentorName,
        menteeName = menteeName,
        date = date,
        startTime = startTime,
        endTime = endTime,
        status = status,
        jitsiRoomId = jitsiRoomId,
        slotId = slotId,
        notes = notes,
        createdAt = createdAt?.time ?: System.currentTimeMillis()
    )

    companion object {
        fun fromDomain(booking: Booking) = BookingDto(
            id = booking.id,
            mentorId = booking.mentorId,
            menteeId = booking.menteeId,
            mentorName = booking.mentorName,
            menteeName = booking.menteeName,
            date = booking.date,
            startTime = booking.startTime,
            endTime = booking.endTime,
            status = booking.status,
            jitsiRoomId = booking.jitsiRoomId,
            slotId = booking.slotId,
            notes = booking.notes
        )
    }
}
