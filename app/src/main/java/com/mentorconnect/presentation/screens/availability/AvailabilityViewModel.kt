package com.mentorconnect.presentation.screens.availability

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mentorconnect.domain.model.AvailabilitySlot
import com.mentorconnect.domain.repository.AuthRepository
import com.mentorconnect.domain.repository.BookingRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import javax.inject.Inject

data class AvailabilityUiState(
    val isLoading: Boolean = false,
    val selectedDate: String = LocalDate.now().format(DateTimeFormatter.ISO_LOCAL_DATE),
    val allSlots: List<AvailabilitySlot> = emptyList(),
    val error: String? = null,
    val saveSuccess: Boolean = false
)

@HiltViewModel
class AvailabilityViewModel @Inject constructor(
    private val authRepository: AuthRepository,
    private val bookingRepository: BookingRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(AvailabilityUiState())
    val uiState = _uiState.asStateFlow()

    private val mentorId: String
        get() = authRepository.currentUserId ?: ""

    init {
        Log.d("AvailabilityVM", "init — mentorId=$mentorId")
        if (mentorId.isNotEmpty()) {
            observeSlots()
        } else {
            _uiState.update { it.copy(error = "Not logged in. Please sign in again.") }
        }
    }

    private fun observeSlots() {
        viewModelScope.launch {
            try {
                bookingRepository.observeAvailability(mentorId).collect { slots ->
                    Log.d("AvailabilityVM", "Received ${slots.size} slots from Firestore")
                    _uiState.update { it.copy(allSlots = slots) }
                }
            } catch (e: Exception) {
                Log.e("AvailabilityVM", "Error observing slots", e)
                _uiState.update { it.copy(error = "Error loading slots: ${e.message}") }
            }
        }
    }

    fun selectDate(date: String) {
        _uiState.update { it.copy(selectedDate = date) }
    }

    fun addSlot(startTime: String, endTime: String) {
        val id = mentorId
        if (id.isEmpty()) {
            _uiState.update { it.copy(error = "Not logged in. Please sign in again.") }
            return
        }

        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }

            val slot = AvailabilitySlot(
                mentorId = id,
                date = _uiState.value.selectedDate,
                startTime = startTime,
                endTime = endTime
            )

            Log.d("AvailabilityVM", "Adding slot: date=${slot.date}, $startTime-$endTime, mentorId=$id")

            bookingRepository.addAvailabilitySlot(id, slot).fold(
                onSuccess = {
                    Log.d("AvailabilityVM", "Slot added successfully")
                    _uiState.update { it.copy(isLoading = false, saveSuccess = true) }
                },
                onFailure = { e ->
                    Log.e("AvailabilityVM", "Failed to add slot", e)
                    _uiState.update { it.copy(isLoading = false, error = "Failed to save: ${e.message}") }
                }
            )
        }
    }

    fun removeSlot(slotId: String) {
        viewModelScope.launch {
            bookingRepository.removeAvailabilitySlot(mentorId, slotId)
        }
    }

    fun clearSuccess() {
        _uiState.update { it.copy(saveSuccess = false) }
    }
}
