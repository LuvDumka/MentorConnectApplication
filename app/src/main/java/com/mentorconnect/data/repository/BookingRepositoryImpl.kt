package com.mentorconnect.data.repository

import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import com.mentorconnect.data.model.AvailabilitySlotDto
import com.mentorconnect.data.model.BookingDto
import com.mentorconnect.domain.model.AvailabilitySlot
import com.mentorconnect.domain.model.Booking
import com.mentorconnect.domain.repository.BookingRepository
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await
import javax.inject.Inject

class BookingRepositoryImpl @Inject constructor(
    private val firestore: FirebaseFirestore
) : BookingRepository {

    private val availabilityCollection = firestore.collection("availability")
    private val bookingsCollection = firestore.collection("bookings")

    // ── Availability ────────────────────────────────────────────────

    override suspend fun addAvailabilitySlot(mentorId: String, slot: AvailabilitySlot): Result<Unit> {
        return try {
            val dto = AvailabilitySlotDto.fromDomain(slot.copy(mentorId = mentorId))
            availabilityCollection
                .document(mentorId)
                .collection("slots")
                .add(dto)
                .await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun removeAvailabilitySlot(mentorId: String, slotId: String): Result<Unit> {
        return try {
            availabilityCollection
                .document(mentorId)
                .collection("slots")
                .document(slotId)
                .delete()
                .await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getAvailableSlots(mentorId: String, date: String): Result<List<AvailabilitySlot>> {
        return try {
            val slotsRef = availabilityCollection
                .document(mentorId)
                .collection("slots")

            // We fetch ALL slots for the mentor, and filter/sort completely client-side.
            // This 100% guarantees no "FAILED_PRECONDITION" index errors or silent empty cache returns.
            val snapshot = slotsRef.get().await()

            val slots = snapshot.documents.mapNotNull {
                it.toObject(AvailabilitySlotDto::class.java)?.toDomain()
            }.filter { 
                it.date == date && !it.isBooked 
            }.sortedBy { it.startTime }

            Result.success(slots)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override fun observeAvailability(mentorId: String): Flow<List<AvailabilitySlot>> = callbackFlow {
        val listener = availabilityCollection
            .document(mentorId)
            .collection("slots")
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    trySend(emptyList())
                    return@addSnapshotListener
                }
                val slots = snapshot?.documents?.mapNotNull {
                    it.toObject(AvailabilitySlotDto::class.java)?.toDomain()
                }?.sortedWith(compareBy({ it.date }, { it.startTime })) ?: emptyList()
                trySend(slots)
            }
        awaitClose { listener.remove() }
    }

    // ── Bookings ────────────────────────────────────────────────────

    override suspend fun bookSlot(
        booking: Booking,
        mentorId: String,
        slotId: String
    ): Result<Booking> {
        return try {
            // Use Firestore transaction to atomically book
            val result = firestore.runTransaction { transaction ->
                val slotRef = availabilityCollection
                    .document(mentorId)
                    .collection("slots")
                    .document(slotId)

                val slotSnapshot = transaction.get(slotRef)
                val slot = slotSnapshot.toObject(AvailabilitySlotDto::class.java)
                    ?: throw Exception("Slot not found")

                if (slot.isBooked) {
                    throw Exception("This slot has already been booked")
                }

                // Mark slot as booked
                transaction.update(slotRef, "isBooked", true)

                // Create booking document
                val bookingRef = bookingsCollection.document()
                val bookingWithId = booking.copy(
                    id = bookingRef.id,
                    jitsiRoomId = "mentorconnect-${bookingRef.id}"
                )
                val dto = BookingDto.fromDomain(bookingWithId)
                transaction.set(bookingRef, dto)

                bookingWithId
            }.await()

            Result.success(result)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun cancelBooking(
        bookingId: String,
        mentorId: String,
        slotId: String
    ): Result<Unit> {
        return try {
            firestore.runTransaction { transaction ->
                // Update booking status
                val bookingRef = bookingsCollection.document(bookingId)
                transaction.update(bookingRef, "status", "cancelled")

                // Free up the slot
                val slotRef = availabilityCollection
                    .document(mentorId)
                    .collection("slots")
                    .document(slotId)
                transaction.update(slotRef, "isBooked", false)
            }.await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun completeBooking(bookingId: String): Result<Unit> {
        return try {
            bookingsCollection.document(bookingId)
                .update("status", "completed")
                .await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getBookingsForUser(userId: String): Result<List<Booking>> {
        return try {
            // Query bookings where user is either mentor or mentee
            val asMentee = try {
                bookingsCollection
                    .whereEqualTo("menteeId", userId)
                    .get()
                    .await()
                    .documents.mapNotNull {
                        it.toObject(BookingDto::class.java)?.toDomain()
                    }
            } catch (e: Exception) { emptyList() }

            val asMentor = try {
                bookingsCollection
                    .whereEqualTo("mentorId", userId)
                    .get()
                    .await()
                    .documents.mapNotNull {
                        it.toObject(BookingDto::class.java)?.toDomain()
                    }
            } catch (e: Exception) { emptyList() }

            val all = (asMentee + asMentor)
                .distinctBy { it.id }
                .sortedByDescending { it.createdAt }

            Result.success(all)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override fun observeBookingsForUser(userId: String): Flow<List<Booking>> = callbackFlow {
        // Listen for bookings as mentee
        val menteeListener = bookingsCollection
            .whereEqualTo("menteeId", userId)
            .addSnapshotListener { snapshot, _ ->
                val menteeBookings = snapshot?.documents?.mapNotNull {
                    it.toObject(BookingDto::class.java)?.toDomain()
                } ?: emptyList()

                // Also fetch mentor bookings
                bookingsCollection
                    .whereEqualTo("mentorId", userId)
                    .get()
                    .addOnSuccessListener { mentorSnapshot ->
                        val mentorBookings = mentorSnapshot.documents.mapNotNull {
                            it.toObject(BookingDto::class.java)?.toDomain()
                        }
                        val all = (menteeBookings + mentorBookings)
                            .distinctBy { it.id }
                            .sortedByDescending { it.createdAt }
                        trySend(all)
                    }
            }
        awaitClose { menteeListener.remove() }
    }

    override suspend fun getBookingById(bookingId: String): Result<Booking> {
        return try {
            val snapshot = bookingsCollection.document(bookingId).get().await()
            val dto = snapshot.toObject(BookingDto::class.java)
                ?: throw Exception("Booking not found")
            Result.success(dto.toDomain())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
