package com.mentorconnect.presentation.screens.profile

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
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

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ProfileScreen(
    uiState: ProfileUiState,
    onSignOut: () -> Unit,
    onEditProfile: () -> Unit
) {
    val user = uiState.user

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundDark)
            .verticalScroll(rememberScrollState())
            .statusBarsPadding()
    ) {
        // Profile header
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.verticalGradient(
                        listOf(PrimaryContainer.copy(alpha = 0.3f), Color.Transparent)
                    )
                )
                .padding(24.dp),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                // Avatar
                Box(
                    modifier = Modifier
                        .size(100.dp)
                        .clip(CircleShape)
                        .background(
                            Brush.linearGradient(listOf(GradientStart, GradientEnd))
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    if (user?.photoUrl?.isNotEmpty() == true) {
                        AsyncImage(
                            model = user.photoUrl,
                            contentDescription = "Profile photo",
                            modifier = Modifier.fillMaxSize().clip(CircleShape),
                            contentScale = ContentScale.Crop
                        )
                    } else {
                        Text(
                            user?.initials ?: "?",
                            style = MaterialTheme.typography.displaySmall,
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                Spacer(Modifier.height(16.dp))

                Text(
                    user?.displayName ?: "Loading...",
                    style = MaterialTheme.typography.headlineMedium,
                    color = OnSurfaceDark,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    user?.email ?: "",
                    style = MaterialTheme.typography.bodyMedium,
                    color = OnSurfaceVariantDark
                )

                Spacer(Modifier.height(8.dp))

                // Role badge
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = if (user?.isMentor == true) SecondaryContainer else PrimaryContainer
                ) {
                    Text(
                        text = if (user?.isMentor == true) "👨‍🏫 Mentor" else "🎓 Mentee",
                        style = MaterialTheme.typography.labelLarge,
                        color = if (user?.isMentor == true) SecondaryDark else PrimaryDark,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp)
                    )
                }

                // Stats for mentor
                if (user?.isMentor == true) {
                    Spacer(Modifier.height(16.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(24.dp)) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                String.format("%.1f", user.rating),
                                style = MaterialTheme.typography.titleLarge,
                                color = StarFilled,
                                fontWeight = FontWeight.Bold
                            )
                            Text("Rating", style = MaterialTheme.typography.labelSmall, color = OnSurfaceVariantDark)
                        }
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                "${user.totalSessions}",
                                style = MaterialTheme.typography.titleLarge,
                                color = SecondaryDark,
                                fontWeight = FontWeight.Bold
                            )
                            Text("Sessions", style = MaterialTheme.typography.labelSmall, color = OnSurfaceVariantDark)
                        }
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                "${user.yearsOfExperience}y",
                                style = MaterialTheme.typography.titleLarge,
                                color = PrimaryDark,
                                fontWeight = FontWeight.Bold
                            )
                            Text("Experience", style = MaterialTheme.typography.labelSmall, color = OnSurfaceVariantDark)
                        }
                    }
                }
            }
        }

        // Bio section
        if (user?.bio?.isNotEmpty() == true) {
            ProfileSection(title = "About") {
                Text(user.bio, style = MaterialTheme.typography.bodyMedium, color = OnSurfaceVariantDark)
            }
        }

        // Expertise / Interests
        if (user?.expertise?.isNotEmpty() == true) {
            ProfileSection(title = if (user.isMentor) "Expertise" else "Interests") {
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    user.expertise.forEach { skill ->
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

        // Industry
        if (user?.industry?.isNotEmpty() == true) {
            ProfileSection(title = "Industry") {
                Text(user.industry, style = MaterialTheme.typography.bodyMedium, color = OnSurfaceVariantDark)
            }
        }

        Spacer(Modifier.height(16.dp))

        // Actions
        Card(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
            colors = CardDefaults.cardColors(containerColor = SurfaceVariantDark),
            shape = RoundedCornerShape(16.dp)
        ) {
            Column {
                ListItem(
                    headlineContent = { Text("Edit Profile", color = OnSurfaceDark) },
                    leadingContent = { Icon(Icons.Default.Edit, null, tint = PrimaryDark) },
                    modifier = Modifier.clickable(onClick = onEditProfile),
                    colors = ListItemDefaults.colors(containerColor = Color.Transparent)
                )
                HorizontalDivider(color = CardBorder)
                ListItem(
                    headlineContent = { Text("Sign Out", color = ErrorRed) },
                    leadingContent = { Icon(Icons.Default.Logout, null, tint = ErrorRed) },
                    modifier = Modifier.clickable(onClick = onSignOut),
                    colors = ListItemDefaults.colors(containerColor = Color.Transparent)
                )
            }
        }

        Spacer(Modifier.height(100.dp))
    }
}

@Composable
private fun ProfileSection(title: String, content: @Composable () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 6.dp),
        colors = CardDefaults.cardColors(containerColor = SurfaceVariantDark),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(Modifier.padding(16.dp)) {
            Text(title, style = MaterialTheme.typography.titleMedium, color = OnSurfaceDark, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(8.dp))
            content()
        }
    }
}
