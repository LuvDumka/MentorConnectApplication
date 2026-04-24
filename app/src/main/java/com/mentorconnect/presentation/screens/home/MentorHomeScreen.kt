package com.mentorconnect.presentation.screens.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.mentorconnect.domain.model.Booking
import com.mentorconnect.presentation.components.*
import com.mentorconnect.presentation.theme.*

@Composable
fun MentorHomeScreen(
    uiState: HomeUiState,
    onBookingJoinCall: (Booking) -> Unit,
    onBookingChat: (Booking) -> Unit,
    onCompleteBooking: (Booking) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundDark)
            .verticalScroll(rememberScrollState())
    ) {
        // Header
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.verticalGradient(
                        listOf(SecondaryContainer.copy(alpha = 0.3f), BackgroundDark)
                    )
                )
                .padding(24.dp)
                .statusBarsPadding()
        ) {
            Column {
                Text(
                    text = "Welcome, ${uiState.currentUser?.displayName?.split(" ")?.firstOrNull() ?: "Mentor"} 🎓",
                    style = MaterialTheme.typography.headlineLarge,
                    color = OnSurfaceDark,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    "Your mentoring dashboard",
                    style = MaterialTheme.typography.bodyMedium,
                    color = OnSurfaceVariantDark
                )
            }
        }

        // Stats row
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            StatCard(
                label = "Rating",
                value = String.format("%.1f", uiState.currentUser?.rating ?: 0.0),
                icon = Icons.Default.Star,
                color = StarFilled,
                modifier = Modifier.weight(1f)
            )
            StatCard(
                label = "Sessions",
                value = "${uiState.currentUser?.totalSessions ?: 0}",
                icon = Icons.Default.Groups,
                color = SecondaryDark,
                modifier = Modifier.weight(1f)
            )
            StatCard(
                label = "Upcoming",
                value = "${uiState.upcomingBookings.size}",
                icon = Icons.Default.CalendarMonth,
                color = PrimaryDark,
                modifier = Modifier.weight(1f)
            )
        }

        Spacer(Modifier.height(24.dp))

        // Upcoming sessions
        SectionHeader(title = "Upcoming Sessions", icon = Icons.Default.Schedule)
        Spacer(Modifier.height(8.dp))

        if (uiState.upcomingBookings.isEmpty()) {
            EmptyState(
                message = "No upcoming sessions",
                modifier = Modifier.padding(horizontal = 16.dp)
            )
        } else {
            uiState.upcomingBookings.forEach { booking ->
                BookingCard(
                    booking = booking,
                    currentUserId = uiState.currentUser?.uid ?: "",
                    onJoinCall = { onBookingJoinCall(booking) },
                    onChat = { onBookingChat(booking) },
                    onComplete = { onCompleteBooking(booking) },
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)
                )
            }
        }

        Spacer(Modifier.height(100.dp))
    }

    if (uiState.isLoading) {
        LoadingOverlay(isLoading = true)
    }
}

@Composable
fun StatCard(
    label: String,
    value: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    color: Color,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(containerColor = SurfaceVariantDark)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(icon, null, tint = color, modifier = Modifier.size(24.dp))
            Spacer(Modifier.height(8.dp))
            Text(value, style = MaterialTheme.typography.headlineMedium, color = OnSurfaceDark, fontWeight = FontWeight.Bold)
            Text(label, style = MaterialTheme.typography.labelSmall, color = OnSurfaceVariantDark)
        }
    }
}
