package com.mentorconnect.presentation.screens.onboarding

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mentorconnect.domain.model.User
import com.mentorconnect.domain.repository.AuthRepository
import com.mentorconnect.domain.repository.UserRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class OnboardingUiState(
    val isLoading: Boolean = false,
    val isComplete: Boolean = false,
    val selectedRole: String = "",
    val error: String? = null
)

@HiltViewModel
class OnboardingViewModel @Inject constructor(
    private val authRepository: AuthRepository,
    private val userRepository: UserRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(OnboardingUiState())
    val uiState = _uiState.asStateFlow()

    fun selectRole(role: String) {
        _uiState.update { it.copy(selectedRole = role) }
    }

    fun saveMentorProfile(
        displayName: String,
        bio: String,
        expertise: List<String>,
        industry: String,
        yearsOfExperience: Int
    ) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }

            val uid = authRepository.currentUserId ?: run {
                _uiState.update { it.copy(isLoading = false, error = "Not authenticated") }
                return@launch
            }

            val existingUser = authRepository.getCurrentUser()
            val user = User(
                uid = uid,
                displayName = displayName,
                email = existingUser?.email ?: "",
                role = "mentor",
                bio = bio,
                expertise = expertise,
                industry = industry,
                yearsOfExperience = yearsOfExperience,
                createdAt = System.currentTimeMillis()
            )

            val result = userRepository.createUser(user)
            result.fold(
                onSuccess = {
                    _uiState.update { it.copy(isLoading = false, isComplete = true) }
                },
                onFailure = { e ->
                    _uiState.update { it.copy(isLoading = false, error = e.message) }
                }
            )
        }
    }

    fun saveMenteeProfile(
        displayName: String,
        bio: String,
        interests: List<String>
    ) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }

            val uid = authRepository.currentUserId ?: run {
                _uiState.update { it.copy(isLoading = false, error = "Not authenticated") }
                return@launch
            }

            val existingUser = authRepository.getCurrentUser()
            val user = User(
                uid = uid,
                displayName = displayName,
                email = existingUser?.email ?: "",
                role = "mentee",
                bio = bio,
                expertise = interests,
                createdAt = System.currentTimeMillis()
            )

            val result = userRepository.createUser(user)
            result.fold(
                onSuccess = {
                    _uiState.update { it.copy(isLoading = false, isComplete = true) }
                },
                onFailure = { e ->
                    _uiState.update { it.copy(isLoading = false, error = e.message) }
                }
            )
        }
    }
}
