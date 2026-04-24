package com.mentorconnect.presentation.screens.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.messaging.FirebaseMessaging
import com.mentorconnect.domain.model.User
import com.mentorconnect.domain.repository.AuthRepository
import com.mentorconnect.domain.repository.UserRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await
import javax.inject.Inject

data class AuthUiState(
    val isLoading: Boolean = false,
    val isLoggedIn: Boolean = false,
    val currentUser: User? = null,
    val needsOnboarding: Boolean = false,
    val error: String? = null
)

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val authRepository: AuthRepository,
    private val userRepository: UserRepository,
    private val messaging: FirebaseMessaging
) : ViewModel() {

    private val _uiState = MutableStateFlow(AuthUiState())
    val uiState = _uiState.asStateFlow()

    init {
        checkAuthState()
    }

    private fun checkAuthState() {
        viewModelScope.launch {
            if (authRepository.isLoggedIn) {
                val user = authRepository.getCurrentUser()
                if (user != null && user.role.isNotEmpty()) {
                    updateFcmToken(user.uid)
                    _uiState.update {
                        it.copy(isLoggedIn = true, currentUser = user, needsOnboarding = false)
                    }
                } else if (user != null) {
                    _uiState.update {
                        it.copy(isLoggedIn = true, currentUser = user, needsOnboarding = true)
                    }
                } else {
                    // Auth exists but no profile — needs onboarding
                    val uid = authRepository.currentUserId ?: return@launch
                    _uiState.update {
                        it.copy(
                            isLoggedIn = true,
                            currentUser = User(uid = uid),
                            needsOnboarding = true
                        )
                    }
                }
            }
        }
    }

    fun signIn(email: String, password: String) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            val result = authRepository.signIn(email, password)
            result.fold(
                onSuccess = { user ->
                    updateFcmToken(user.uid)
                    val hasProfile = user.role.isNotEmpty()
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            isLoggedIn = true,
                            currentUser = user,
                            needsOnboarding = !hasProfile
                        )
                    }
                },
                onFailure = { e ->
                    _uiState.update {
                        it.copy(isLoading = false, error = e.message ?: "Sign in failed")
                    }
                }
            )
        }
    }

    fun signUp(name: String, email: String, password: String) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            val result = authRepository.signUp(email, password, name)
            result.fold(
                onSuccess = { user ->
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            isLoggedIn = true,
                            currentUser = user,
                            needsOnboarding = true
                        )
                    }
                },
                onFailure = { e ->
                    _uiState.update {
                        it.copy(isLoading = false, error = e.message ?: "Sign up failed")
                    }
                }
            )
        }
    }

    fun signOut() {
        viewModelScope.launch {
            authRepository.signOut()
            _uiState.update { AuthUiState() }
        }
    }

    fun refreshUser() {
        viewModelScope.launch {
            val uid = authRepository.currentUserId ?: return@launch
            val user = authRepository.getCurrentUser()
            if (user != null && user.role.isNotEmpty()) {
                updateFcmToken(user.uid)
                _uiState.update {
                    it.copy(isLoggedIn = true, currentUser = user, needsOnboarding = false)
                }
            }
        }
    }

    fun clearError() {
        _uiState.update { it.copy(error = null) }
    }

    private fun updateFcmToken(uid: String) {
        viewModelScope.launch {
            try {
                val token = messaging.token.await()
                userRepository.updateFcmToken(uid, token)
            } catch (_: Exception) { }
        }
    }
}
