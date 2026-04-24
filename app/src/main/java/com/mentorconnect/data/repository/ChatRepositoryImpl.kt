package com.mentorconnect.data.repository

import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import com.mentorconnect.data.model.ChatMessageDto
import com.mentorconnect.domain.model.ChatMessage
import com.mentorconnect.domain.repository.ChatRepository
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await
import javax.inject.Inject

class ChatRepositoryImpl @Inject constructor(
    private val firestore: FirebaseFirestore
) : ChatRepository {

    private fun messagesRef(bookingId: String) =
        firestore.collection("chats").document(bookingId).collection("messages")

    override suspend fun sendMessage(bookingId: String, message: ChatMessage): Result<Unit> {
        return try {
            val dto = ChatMessageDto.fromDomain(message.copy(bookingId = bookingId))
            messagesRef(bookingId).add(dto).await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override fun observeMessages(bookingId: String): Flow<List<ChatMessage>> = callbackFlow {
        val listener = messagesRef(bookingId)
            .orderBy("timestamp", Query.Direction.ASCENDING)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    trySend(emptyList())
                    return@addSnapshotListener
                }
                val messages = snapshot?.documents?.mapNotNull {
                    it.toObject(ChatMessageDto::class.java)?.toDomain()
                } ?: emptyList()
                trySend(messages)
            }
        awaitClose { listener.remove() }
    }

    override suspend fun getMessages(bookingId: String): Result<List<ChatMessage>> {
        return try {
            val snapshot = messagesRef(bookingId)
                .orderBy("timestamp", Query.Direction.ASCENDING)
                .get()
                .await()
            val messages = snapshot.documents.mapNotNull {
                it.toObject(ChatMessageDto::class.java)?.toDomain()
            }
            Result.success(messages)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
