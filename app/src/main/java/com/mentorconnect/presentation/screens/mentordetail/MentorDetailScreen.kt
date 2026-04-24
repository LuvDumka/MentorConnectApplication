package com.mentorconnect.presentation.screens.mentordetail

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.mentorconnect.presentation.components.*
import com.mentorconnect.presentation.theme.*

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun MentorDetailScreen(
    uiState: MentorDetailUiState,
    onBack: () -> Unit,
    onBookSession: (String) -> Unit
) {
    val mentor = uiState.mentor

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Mentor Profile") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Transparent,
                    titleContentColor = OnSurfaceDark,
                    navigationIconContentColor = OnSurfaceDark
                )
            )
        },
        containerColor = BackgroundDark
    ) { padding ->
        if (uiState.isLoading) {
            LoadingOverlay(isLoading = true)
            return@Scaffold
        }

        if (mentor == null) {
            Box(Modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center) {
                Text("Mentor not found", color = OnSurfaceVariantDark)
            }
            return@Scaffold
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
        ) {
            // Profile header
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Brush.verticalGradient(
                            listOf(PrimaryContainer.copy(alpha = 0.2f), Color.Transparent)
                        )
                    )
                    .padding(24.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Box(
                        modifier = Modifier
                            .size(100.dp)
                            .clip(CircleShape)
                            .background(
                                Brush.linearGradient(listOf(GradientStart, GradientEnd))
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        if (mentor.photoUrl.isNotEmpty()) {
                            AsyncImage(
                                model = mentor.photoUrl,
                                contentDescription = mentor.displayName,
                                modifier = Modifier.fillMaxSize().clip(CircleShape),
                                contentScale = ContentScale.Crop
                            )
                        } else {
                            Text(
                                mentor.initials,
                                style = MaterialTheme.typography.displaySmall,
                                color = Color.White,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }

                    Spacer(Modifier.height(16.dp))
                    Text(mentor.displayName, style = MaterialTheme.typography.headlineMedium, color = OnSurfaceDark)
                    Text(
                        mentor.industry.ifEmpty { "Industry Expert" },
                        style = MaterialTheme.typography.bodyMedium,
                        color = OnSurfaceVariantDark
                    )

                    Spacer(Modifier.height(8.dp))
                    ReviewStars(
                        rating = mentor.rating,
                        showCount = true,
                        count = uiState.reviews.size,
                        starSize = 22.dp
                    )

                    Spacer(Modifier.height(12.dp))

                    // Stats row
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(24.dp)
                    ) {
                        StatItem(value = "${mentor.yearsOfExperience}", label = "Years Exp")
                        StatItem(value = "${mentor.totalSessions}", label = "Sessions")
                        StatItem(value = String.format("%.1f", mentor.rating), label = "Rating")
                    }
                }
            }

            // Bio
            if (mentor.bio.isNotEmpty()) {
                Card(
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                    colors = CardDefaults.cardColors(containerColor = SurfaceVariantDark),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Column(Modifier.padding(16.dp)) {
                        Text("About", style = MaterialTheme.typography.titleMedium, color = OnSurfaceDark)
                        Spacer(Modifier.height(8.dp))
                        Text(mentor.bio, style = MaterialTheme.typography.bodyMedium, color = OnSurfaceVariantDark)
                    }
                }
            }

            // Expertise
            if (mentor.expertise.isNotEmpty()) {
                Spacer(Modifier.height(12.dp))
                Card(
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                    colors = CardDefaults.cardColors(containerColor = SurfaceVariantDark),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Column(Modifier.padding(16.dp)) {
                        Text("Expertise", style = MaterialTheme.typography.titleMedium, color = OnSurfaceDark)
                        Spacer(Modifier.height(8.dp))
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            mentor.expertise.forEach { skill ->
                                Surface(
                                    shape = RoundedCornerShape(10.dp),
                                    color = PrimaryContainer.copy(alpha = 0.6f)
                                ) {
                                    Text(
                                        skill,
                                        style = MaterialTheme.typography.labelMedium,
                                        color = PrimaryDark,
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Reviews section
            if (uiState.reviews.isNotEmpty()) {
                Spacer(Modifier.height(12.dp))
                Text(
                    "Reviews",
                    style = MaterialTheme.typography.titleLarge,
                    color = OnSurfaceDark,
                    modifier = Modifier.padding(horizontal = 16.dp),
                    fontWeight = FontWeight.Bold
                )
                Spacer(Modifier.height(8.dp))

                uiState.reviews.take(5).forEach { review ->
                    Card(
                        modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 4.dp),
                        colors = CardDefaults.cardColors(containerColor = SurfaceVariantDark),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Column(Modifier.padding(12.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(review.menteeName, style = MaterialTheme.typography.titleSmall, color = OnSurfaceDark)
                                Spacer(Modifier.weight(1f))
                                ReviewStars(rating = review.rating.toDouble(), starSize = 14.dp)
                            }
                            if (review.comment.isNotEmpty()) {
                                Spacer(Modifier.height(4.dp))
                                Text(review.comment, style = MaterialTheme.typography.bodySmall, color = OnSurfaceVariantDark)
                            }
                        }
                    }
                }
            }

            Spacer(Modifier.height(24.dp))

            // Book session CTA
            GradientButton(
                text = "Book a Session",
                onClick = { onBookSession(mentor.uid) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
                    .padding(horizontal = 16.dp),
                icon = Icons.Default.CalendarMonth
            )

            Spacer(Modifier.height(32.dp))
        }
    }
}

@Composable
private fun StatItem(value: String, label: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(value, style = MaterialTheme.typography.titleLarge, color = PrimaryDark, fontWeight = FontWeight.Bold)
        Text(label, style = MaterialTheme.typography.labelSmall, color = OnSurfaceVariantDark)
    }
}
