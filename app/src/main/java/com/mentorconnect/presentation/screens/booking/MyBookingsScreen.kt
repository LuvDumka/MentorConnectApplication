package com.mentorconnect.presentation.screens.booking

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.mentorconnect.domain.model.Booking
import com.mentorconnect.presentation.components.*
import com.mentorconnect.presentation.screens.home.EmptyState
import com.mentorconnect.presentation.theme.*

@Composable
fun MyBookingsScreen(
    uiState: MyBookingsUiState,
    onJoinCall: (Booking) -> Unit,
    onChat: (Booking) -> Unit,
    onCancel: (Booking) -> Unit,
    onComplete: (Booking) -> Unit,
    onReview: (Booking) -> Unit
) {
    var selectedTab by remember { mutableIntStateOf(0) }
    val tabs = listOf("Upcoming", "Completed", "Cancelled")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundDark)
            .statusBarsPadding()
    ) {
        // Header
        Row(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(Icons.Default.CalendarMonth, null, tint = PrimaryDark, modifier = Modifier.size(28.dp))
            Spacer(Modifier.width(12.dp))
            Text(
                "My Bookings",
                style = MaterialTheme.typography.headlineMedium,
                color = OnSurfaceDark,
                fontWeight = FontWeight.Bold
            )
        }

        // Tabs
        TabRow(
            selectedTabIndex = selectedTab,
            containerColor = SurfaceContainerDark,
            contentColor = PrimaryDark,
            indicator = {
                TabRowDefaults.SecondaryIndicator(
                    color = PrimaryDark
                )
            }
        ) {
            tabs.forEachIndexed { index, title ->
                Tab(
                    selected = selectedTab == index,
                    onClick = { selectedTab = index },
                    text = {
                        Text(
                            title,
                            color = if (selectedTab == index) PrimaryDark else OnSurfaceVariantDark
                        )
                    }
                )
            }
        }

        // Filtered bookings
        val filteredBookings = when (selectedTab) {
            0 -> uiState.bookings.filter { it.isConfirmed }
            1 -> uiState.bookings.filter { it.isCompleted }
            2 -> uiState.bookings.filter { it.isCancelled }
            else -> uiState.bookings
        }

        if (uiState.isLoading) {
            LoadingOverlay(isLoading = true)
        } else if (filteredBookings.isEmpty()) {
            EmptyState(
                message = "No ${tabs[selectedTab].lowercase()} bookings",
                modifier = Modifier.padding(16.dp)
            )
        } else {
            LazyColumn(
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(filteredBookings, key = { it.id }) { booking ->
                    BookingCard(
                        booking = booking,
                        currentUserId = uiState.currentUserId,
                        onJoinCall = { onJoinCall(booking) },
                        onChat = { onChat(booking) },
                        onCancel = if (booking.isConfirmed) {{ onCancel(booking) }} else null,
                        onComplete = if (booking.isConfirmed && uiState.currentUserRole == "mentor")
                            {{ onComplete(booking) }} else null,
                        onReview = if (booking.isCompleted && uiState.currentUserRole == "mentee")
                            {{ onReview(booking) }} else null
                    )
                }
                item { Spacer(Modifier.height(80.dp)) }
            }
        }
    }
}
