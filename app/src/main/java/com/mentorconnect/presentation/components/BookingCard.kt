package com.mentorconnect.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.unit.dp
import com.mentorconnect.domain.model.Booking
import com.mentorconnect.presentation.theme.*

@Composable
fun BookingCard(
    booking: Booking,
    currentUserId: String,
    onJoinCall: () -> Unit,
    onChat: () -> Unit,
    onCancel: (() -> Unit)? = null,
    onComplete: (() -> Unit)? = null,
    onReview: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    val isMentor = booking.mentorId == currentUserId
    val otherName = if (isMentor) booking.menteeName else booking.mentorName

    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = SurfaceVariantDark),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            // Header row
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .clip(CircleShape)
                        .background(
                            Brush.linearGradient(
                                listOf(
                                    if (isMentor) SecondaryDark else PrimaryDark,
                                    if (isMentor) PrimaryDark else GradientEnd
                                )
                            )
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = if (isMentor) Icons.Default.Person else Icons.Default.School,
                        contentDescription = null,
                        tint = OnPrimaryDark,
                        modifier = Modifier.size(24.dp)
                    )
                }

                Spacer(Modifier.width(12.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = otherName,
                        style = MaterialTheme.typography.titleMedium,
                        color = OnSurfaceDark
                    )
                    Text(
                        text = if (isMentor) "Mentee" else "Mentor",
                        style = MaterialTheme.typography.bodySmall,
                        color = OnSurfaceVariantDark
                    )
                }

                // Status badge
                StatusBadge(status = booking.status)
            }

            Spacer(Modifier.height(12.dp))

            // Date & Time
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    Icons.Default.CalendarToday,
                    contentDescription = null,
                    tint = SecondaryDark,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(Modifier.width(8.dp))
                Text(
                    text = booking.date,
                    style = MaterialTheme.typography.bodyMedium,
                    color = OnSurfaceDark
                )
                Spacer(Modifier.width(16.dp))
                Icon(
                    Icons.Default.AccessTime,
                    contentDescription = null,
                    tint = SecondaryDark,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(Modifier.width(8.dp))
                Text(
                    text = booking.displayTime,
                    style = MaterialTheme.typography.bodyMedium,
                    color = OnSurfaceDark
                )
            }

            if (booking.notes.isNotEmpty()) {
                Spacer(Modifier.height(8.dp))
                Text(
                    text = booking.notes,
                    style = MaterialTheme.typography.bodySmall,
                    color = OnSurfaceVariantDark,
                    maxLines = 2
                )
            }

            Spacer(Modifier.height(12.dp))

            // Action buttons
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                if (booking.isConfirmed) {
                    GradientButton(
                        text = "Join Call",
                        onClick = onJoinCall,
                        modifier = Modifier.weight(1f),
                        icon = Icons.Default.VideoCall
                    )
                    OutlinedButton(
                        onClick = onChat,
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.outlinedButtonColors(
                            contentColor = SecondaryDark
                        )
                    ) {
                        Icon(Icons.Default.Chat, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(4.dp))
                        Text("Chat")
                    }
                }
                if (booking.isConfirmed && onCancel != null) {
                    IconButton(onClick = onCancel) {
                        Icon(Icons.Default.Cancel, "Cancel", tint = ErrorRed)
                    }
                }
                if (booking.isConfirmed && isMentor && onComplete != null) {
                    IconButton(onClick = onComplete) {
                        Icon(Icons.Default.CheckCircle, "Complete", tint = SuccessGreen)
                    }
                }
                if (booking.isCompleted && !isMentor && onReview != null) {
                    GradientButton(
                        text = "Review",
                        onClick = onReview,
                        modifier = Modifier.weight(1f),
                        icon = Icons.Default.RateReview
                    )
                }
            }
        }
    }
}

@Composable
fun StatusBadge(status: String) {
    val (bgColor, textColor, label) = when (status) {
        "confirmed" -> Triple(SuccessGreen.copy(alpha = 0.15f), SuccessGreen, "Confirmed")
        "completed" -> Triple(InfoBlue.copy(alpha = 0.15f), InfoBlue, "Completed")
        "cancelled" -> Triple(ErrorRed.copy(alpha = 0.15f), ErrorRed, "Cancelled")
        else -> Triple(OnSurfaceVariantDark.copy(alpha = 0.15f), OnSurfaceVariantDark, status)
    }

    Surface(
        shape = RoundedCornerShape(8.dp),
        color = bgColor
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = textColor,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
        )
    }
}
