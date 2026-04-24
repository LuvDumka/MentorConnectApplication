package com.mentorconnect.data.model

import com.google.firebase.firestore.DocumentId
import com.google.firebase.firestore.ServerTimestamp
import com.mentorconnect.domain.model.ChatMessage
import java.util.Date

data class ChatMessageDto(
    @DocumentId val id: String = "",
    val bookingId: String = "",
    val senderId: String = "",
    val senderName: String = "",
    val text: String = "",
    @ServerTimestamp val timestamp: Date? = null,
    val type: String = "text"
) {
    fun toDomain() = ChatMessage(
        id = id,
        bookingId = bookingId,
        senderId = senderId,
        senderName = senderName,
        text = text,
        timestamp = timestamp?.time ?: System.currentTimeMillis(),
        type = type
    )

    companion object {
        fun fromDomain(msg: ChatMessage) = ChatMessageDto(
            id = msg.id,
            bookingId = msg.bookingId,
            senderId = msg.senderId,
            senderName = msg.senderName,
            text = msg.text,
            type = msg.type
        )
    }
}
