package com.mentorconnect.presentation.screens.mentordetail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mentorconnect.domain.model.Review
import com.mentorconnect.domain.model.User
import com.mentorconnect.domain.repository.UserRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class MentorDetailUiState(
    val isLoading: Boolean = true,
    val mentor: User? = null,
    val reviews: List<Review> = emptyList(),
    val error: String? = null
)

@HiltViewModel
class MentorDetailViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val userRepository: UserRepository
) : ViewModel() {

    private val mentorId: String = savedStateHandle["mentorId"] ?: ""

    private val _uiState = MutableStateFlow(MentorDetailUiState())
    val uiState = _uiState.asStateFlow()

    init {
        loadMentor()
    }

    private fun loadMentor() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }

            userRepository.getUserById(mentorId).onSuccess { mentor ->
                _uiState.update { it.copy(mentor = mentor) }
            }.onFailure { e ->
                _uiState.update { it.copy(error = e.message) }
            }

            userRepository.getReviewsForMentor(mentorId).onSuccess { reviews ->
                _uiState.update { it.copy(reviews = reviews) }
            }

            _uiState.update { it.copy(isLoading = false) }
        }
    }
}
