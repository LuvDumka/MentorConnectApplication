package com.mentorconnect.data.model

import com.google.firebase.firestore.DocumentId
import com.google.firebase.firestore.ServerTimestamp
import com.mentorconnect.domain.model.Review
import java.util.Date

data class ReviewDto(
    @DocumentId val id: String = "",
    val bookingId: String = "",
    val mentorId: String = "",
    val menteeId: String = "",
    val menteeName: String = "",
    val rating: Int = 0,
    val comment: String = "",
    @ServerTimestamp val createdAt: Date? = null
) {
    fun toDomain() = Review(
        id = id,
        bookingId = bookingId,
        mentorId = mentorId,
        menteeId = menteeId,
        menteeName = menteeName,
        rating = rating,
        comment = comment,
        createdAt = createdAt?.time ?: System.currentTimeMillis()
    )

    companion object {
        fun fromDomain(review: Review) = ReviewDto(
            id = review.id,
            bookingId = review.bookingId,
            mentorId = review.mentorId,
            menteeId = review.menteeId,
            menteeName = review.menteeName,
            rating = review.rating,
            comment = review.comment
        )
    }
}
