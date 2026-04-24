package com.mentorconnect.presentation.screens.chat

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mentorconnect.domain.model.Booking
import com.mentorconnect.domain.model.ChatMessage
import com.mentorconnect.domain.repository.AuthRepository
import com.mentorconnect.domain.repository.BookingRepository
import com.mentorconnect.domain.repository.ChatRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class ChatUiState(
    val messages: List<ChatMessage> = emptyList(),
    val currentUserId: String = "",
    val currentUserName: String = "",
    val booking: Booking? = null,
    val isLoading: Boolean = true
)

@HiltViewModel
class ChatViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val authRepository: AuthRepository,
    private val chatRepository: ChatRepository,
    private val bookingRepository: BookingRepository
) : ViewModel() {

    private val bookingId: String = savedStateHandle["bookingId"] ?: ""

    private val _uiState = MutableStateFlow(ChatUiState())
    val uiState = _uiState.asStateFlow()

    init {
        loadData()
        observeMessages()
    }

    private fun loadData() {
        viewModelScope.launch {
            val user = authRepository.getCurrentUser()
            _uiState.update {
                it.copy(
                    currentUserId = user?.uid ?: "",
                    currentUserName = user?.displayName ?: ""
                )
            }

            bookingRepository.getBookingById(bookingId).onSuccess { booking ->
                _uiState.update { it.copy(booking = booking, isLoading = false) }
            }
        }
    }

    private fun observeMessages() {
        viewModelScope.launch {
            chatRepository.observeMessages(bookingId).collect { messages ->
                _uiState.update { it.copy(messages = messages, isLoading = false) }
            }
        }
    }

    fun sendMessage(text: String) {
        if (text.isBlank()) return
        val state = _uiState.value

        viewModelScope.launch {
            val message = ChatMessage(
                bookingId = bookingId,
                senderId = state.currentUserId,
                senderName = state.currentUserName,
                text = text.trim(),
                type = if (text.startsWith("http")) "link" else "text"
            )
            chatRepository.sendMessage(bookingId, message)
        }
    }
}
