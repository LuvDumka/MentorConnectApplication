package com.mentorconnect.presentation.screens.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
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
import javax.inject.Inject

data class HomeUiState(
    val isLoading: Boolean = true,
    val currentUser: User? = null,
    val topMentors: List<User> = emptyList(),
    val recentMentors: List<User> = emptyList(),
    val upcomingBookings: List<Booking> = emptyList(),
    val error: String? = null
)

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val authRepository: AuthRepository,
    private val userRepository: UserRepository,
    private val bookingRepository: BookingRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState = _uiState.asStateFlow()

    init {
        loadData()
    }

    fun loadData() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }

            val currentUser = authRepository.getCurrentUser()
            _uiState.update { it.copy(currentUser = currentUser) }

            // Load mentors
            val mentorsResult = userRepository.getMentors()
            mentorsResult.onSuccess { mentors ->
                val sorted = mentors.sortedByDescending { it.rating }
                _uiState.update {
                    it.copy(
                        topMentors = sorted.take(10),
                        recentMentors = mentors.sortedByDescending { m -> m.createdAt }.take(10)
                    )
                }
            }.onFailure { e ->
                _uiState.update { it.copy(error = "Failed to load mentors: ${e.message}") }
            }

            // Load upcoming bookings
            currentUser?.uid?.let { uid ->
                val bookingsResult = bookingRepository.getBookingsForUser(uid)
                bookingsResult.onSuccess { bookings ->
                    _uiState.update {
                        it.copy(
                            upcomingBookings = bookings.filter { b -> b.isConfirmed }.take(5)
                        )
                    }
                }
            }

            _uiState.update { it.copy(isLoading = false) }
        }
    }

    fun refresh() = loadData()
}
