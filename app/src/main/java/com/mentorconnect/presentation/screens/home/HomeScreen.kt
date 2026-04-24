package com.mentorconnect.presentation.screens.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.mentorconnect.domain.model.Booking
import com.mentorconnect.presentation.components.*
import com.mentorconnect.presentation.theme.*

@Composable
fun HomeScreen(
    uiState: HomeUiState,
    onMentorClick: (String) -> Unit,
    onSearchClick: () -> Unit,
    onBookingJoinCall: (Booking) -> Unit,
    onBookingChat: (Booking) -> Unit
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
                        listOf(PrimaryContainer.copy(alpha = 0.3f), BackgroundDark)
                    )
                )
                .padding(24.dp)
                .statusBarsPadding()
        ) {
            Column {
                Text(
                    text = "Hello, ${uiState.currentUser?.displayName?.split(" ")?.firstOrNull() ?: "there"} 👋",
                    style = MaterialTheme.typography.headlineLarge,
                    color = OnSurfaceDark,
                    fontWeight = FontWeight.Bold
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = "Find your perfect mentor today",
                    style = MaterialTheme.typography.bodyMedium,
                    color = OnSurfaceVariantDark
                )

                Spacer(Modifier.height(20.dp))

                // Search bar
                Surface(
                    onClick = onSearchClick,
                    shape = MaterialTheme.shapes.medium,
                    color = SurfaceVariantDark,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Default.Search, null, tint = OnSurfaceVariantDark)
                        Spacer(Modifier.width(12.dp))
                        Text(
                            "Search mentors, skills, industries...",
                            style = MaterialTheme.typography.bodyMedium,
                            color = OnSurfaceVariantDark
                        )
                    }
                }
            }
        }

        // Upcoming bookings section
        if (uiState.upcomingBookings.isNotEmpty()) {
            Spacer(Modifier.height(8.dp))
            SectionHeader(title = "Upcoming Sessions", icon = Icons.Default.CalendarToday)

            uiState.upcomingBookings.forEach { booking ->
                BookingCard(
                    booking = booking,
                    currentUserId = uiState.currentUser?.uid ?: "",
                    onJoinCall = { onBookingJoinCall(booking) },
                    onChat = { onBookingChat(booking) },
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)
                )
            }
        }

        // Top Mentors
        Spacer(Modifier.height(16.dp))
        SectionHeader(title = "Top Rated Mentors", icon = Icons.Default.Star)
        Spacer(Modifier.height(8.dp))

        if (uiState.topMentors.isEmpty() && !uiState.isLoading) {
            EmptyState(
                message = "No mentors available yet",
                modifier = Modifier.padding(horizontal = 16.dp)
            )
        } else {
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(uiState.topMentors, key = { it.uid }) { mentor ->
                    MentorCard(
                        mentor = mentor,
                        onClick = { onMentorClick(mentor.uid) }
                    )
                }
            }
        }

        // Recent Mentors
        Spacer(Modifier.height(24.dp))
        SectionHeader(title = "Recently Joined", icon = Icons.Default.FiberNew)
        Spacer(Modifier.height(8.dp))

        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(uiState.recentMentors, key = { it.uid }) { mentor ->
                MentorCard(
                    mentor = mentor,
                    onClick = { onMentorClick(mentor.uid) }
                )
            }
        }

        Spacer(Modifier.height(100.dp)) // space for bottom nav
    }

    if (uiState.isLoading) {
        LoadingOverlay(isLoading = true)
    }
}

@Composable
fun SectionHeader(title: String, icon: androidx.compose.ui.graphics.vector.ImageVector) {
    Row(
        modifier = Modifier.padding(horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icon, null, tint = SecondaryDark, modifier = Modifier.size(20.dp))
        Spacer(Modifier.width(8.dp))
        Text(
            title,
            style = MaterialTheme.typography.titleLarge,
            color = OnSurfaceDark,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
fun EmptyState(message: String, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = SurfaceVariantDark),
        shape = MaterialTheme.shapes.medium
    ) {
        Column(
            modifier = Modifier.padding(32.dp).fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                Icons.Default.SearchOff,
                null,
                tint = OnSurfaceVariantDark,
                modifier = Modifier.size(48.dp)
            )
            Spacer(Modifier.height(12.dp))
            Text(message, style = MaterialTheme.typography.bodyMedium, color = OnSurfaceVariantDark)
        }
    }
}
