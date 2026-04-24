package com.mentorconnect.domain.repository

import com.mentorconnect.domain.model.ChatMessage
import kotlinx.coroutines.flow.Flow

/**
 * Repository interface for chat message operations.
 */
interface ChatRepository {
    suspend fun sendMessage(bookingId: String, message: ChatMessage): Result<Unit>
    fun observeMessages(bookingId: String): Flow<List<ChatMessage>>
    suspend fun getMessages(bookingId: String): Result<List<ChatMessage>>
}
