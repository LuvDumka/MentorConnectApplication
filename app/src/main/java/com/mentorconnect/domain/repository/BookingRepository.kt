package com.mentorconnect.domain.repository

import com.mentorconnect.domain.model.AvailabilitySlot
import com.mentorconnect.domain.model.Booking
import kotlinx.coroutines.flow.Flow

/**
 * Repository interface for booking and availability operations.
 */
interface BookingRepository {
    // Availability
    suspend fun addAvailabilitySlot(mentorId: String, slot: AvailabilitySlot): Result<Unit>
    suspend fun removeAvailabilitySlot(mentorId: String, slotId: String): Result<Unit>
    suspend fun getAvailableSlots(mentorId: String, date: String): Result<List<AvailabilitySlot>>
    fun observeAvailability(mentorId: String): Flow<List<AvailabilitySlot>>

    // Bookings
    suspend fun bookSlot(booking: Booking, mentorId: String, slotId: String): Result<Booking>
    suspend fun cancelBooking(bookingId: String, mentorId: String, slotId: String): Result<Unit>
    suspend fun completeBooking(bookingId: String): Result<Unit>
    suspend fun getBookingsForUser(userId: String): Result<List<Booking>>
    fun observeBookingsForUser(userId: String): Flow<List<Booking>>
    suspend fun getBookingById(bookingId: String): Result<Booking>
}
