package com.mentorconnect.presentation.screens.booking

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mentorconnect.domain.model.AvailabilitySlot
import com.mentorconnect.domain.model.Booking
import com.mentorconnect.domain.model.User
import com.mentorconnect.domain.repository.AuthRepository
import com.mentorconnect.domain.repository.BookingRepository
import com.mentorconnect.domain.repository.UserRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import javax.inject.Inject

data class BookingUiState(
    val isLoading: Boolean = false,
    val mentor: User? = null,
    val selectedDate: String = LocalDate.now().format(DateTimeFormatter.ISO_LOCAL_DATE),
    val availableSlots: List<AvailabilitySlot> = emptyList(),
    val selectedSlot: AvailabilitySlot? = null,
    val notes: String = "",
    val bookingSuccess: Boolean = false,
    val error: String? = null
)

data class MyBookingsUiState(
    val isLoading: Boolean = true,
    val bookings: List<Booking> = emptyList(),
    val currentUserId: String = "",
    val currentUserRole: String = ""
)

@HiltViewModel
class BookingViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val authRepository: AuthRepository,
    private val userRepository: UserRepository,
    private val bookingRepository: BookingRepository
) : ViewModel() {

    private val mentorId: String = savedStateHandle["mentorId"] ?: ""

    private val _bookingState = MutableStateFlow(BookingUiState())
    val bookingState = _bookingState.asStateFlow()

    private val _myBookingsState = MutableStateFlow(MyBookingsUiState())
    val myBookingsState = _myBookingsState.asStateFlow()

    init {
        if (mentorId.isNotEmpty()) {
            loadMentor()
            loadSlots()
        }
        loadMyBookings()
    }

    private fun loadMentor() {
        viewModelScope.launch {
            userRepository.getUserById(mentorId).onSuccess { mentor ->
                _bookingState.update { it.copy(mentor = mentor) }
            }
        }
    }

    fun selectDate(date: String) {
        _bookingState.update { it.copy(selectedDate = date, selectedSlot = null) }
        loadSlots()
    }

    fun selectSlot(slot: AvailabilitySlot) {
        _bookingState.update { it.copy(selectedSlot = slot) }
    }

    fun updateNotes(notes: String) {
        _bookingState.update { it.copy(notes = notes) }
    }

    private fun loadSlots() {
        viewModelScope.launch {
            _bookingState.update { it.copy(isLoading = true, error = null) }
            val date = _bookingState.value.selectedDate
            bookingRepository.getAvailableSlots(mentorId, date).onSuccess { slots ->
                _bookingState.update { it.copy(availableSlots = slots, isLoading = false) }
            }.onFailure { e ->
                _bookingState.update { it.copy(isLoading = false, error = "Failed to load slots: ${e.message}") }
            }
        }
    }

    fun bookSelectedSlot() {
        val state = _bookingState.value
        val slot = state.selectedSlot ?: return
        val mentor = state.mentor ?: return

        viewModelScope.launch {
            _bookingState.update { it.copy(isLoading = true, error = null) }

            val currentUser = authRepository.getCurrentUser() ?: run {
                _bookingState.update { it.copy(isLoading = false, error = "Not logged in") }
                return@launch
            }

            val booking = Booking(
                mentorId = mentorId,
                menteeId = currentUser.uid,
                mentorName = mentor.displayName,
                menteeName = currentUser.displayName,
                date = state.selectedDate,
                startTime = slot.startTime,
                endTime = slot.endTime,
                slotId = slot.id,
                notes = state.notes
            )

            bookingRepository.bookSlot(booking, mentorId, slot.id).fold(
                onSuccess = {
                    _bookingState.update { it.copy(isLoading = false, bookingSuccess = true) }
                },
                onFailure = { e ->
                    _bookingState.update { it.copy(isLoading = false, error = e.message) }
                }
            )
        }
    }

    fun loadMyBookings() {
        viewModelScope.launch {
            val user = authRepository.getCurrentUser() ?: return@launch
            _myBookingsState.update {
                it.copy(isLoading = true, currentUserId = user.uid, currentUserRole = user.role)
            }

            bookingRepository.getBookingsForUser(user.uid).onSuccess { bookings ->
                _myBookingsState.update { it.copy(bookings = bookings, isLoading = false) }
            }.onFailure {
                _myBookingsState.update { it.copy(isLoading = false) }
            }
        }
    }

    fun cancelBooking(booking: Booking) {
        viewModelScope.launch {
            bookingRepository.cancelBooking(booking.id, booking.mentorId, booking.slotId)
            loadMyBookings()
        }
    }

    fun completeBooking(booking: Booking) {
        viewModelScope.launch {
            bookingRepository.completeBooking(booking.id)
            loadMyBookings()
        }
    }
}
