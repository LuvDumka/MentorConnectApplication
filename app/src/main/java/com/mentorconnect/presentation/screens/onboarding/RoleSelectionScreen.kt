package com.mentorconnect.presentation.screens.onboarding

import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.mentorconnect.presentation.components.GradientButton
import com.mentorconnect.presentation.theme.*

@Composable
fun RoleSelectionScreen(
    onRoleSelected: (String) -> Unit
) {
    var selectedRole by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundDark)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Choose Your Role",
            style = MaterialTheme.typography.displaySmall,
            color = OnSurfaceDark,
            fontWeight = FontWeight.Bold
        )

        Spacer(Modifier.height(8.dp))

        Text(
            text = "Tell us how you'd like to participate",
            style = MaterialTheme.typography.bodyMedium,
            color = OnSurfaceVariantDark,
            textAlign = TextAlign.Center
        )

        Spacer(Modifier.height(48.dp))

        // Mentor card
        RoleCard(
            title = "I'm a Mentor",
            description = "Share your expertise and guide aspiring professionals",
            icon = Icons.Default.School,
            gradient = listOf(GradientStart, GradientMiddle),
            isSelected = selectedRole == "mentor",
            onClick = { selectedRole = "mentor" }
        )

        Spacer(Modifier.height(20.dp))

        // Mentee card
        RoleCard(
            title = "I'm a Mentee",
            description = "Connect with industry experts to accelerate your career",
            icon = Icons.Default.TrendingUp,
            gradient = listOf(SecondaryDark, PrimaryDark),
            isSelected = selectedRole == "mentee",
            onClick = { selectedRole = "mentee" }
        )

        Spacer(Modifier.height(48.dp))

        GradientButton(
            text = "Continue",
            onClick = { onRoleSelected(selectedRole) },
            modifier = Modifier.fillMaxWidth().height(52.dp),
            enabled = selectedRole.isNotEmpty()
        )
    }
}

@Composable
private fun RoleCard(
    title: String,
    description: String,
    icon: ImageVector,
    gradient: List<Color>,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    val borderColor by animateColorAsState(
        targetValue = if (isSelected) gradient.first() else CardBorder,
        label = "roleBorder"
    )

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .border(2.dp, borderColor, RoundedCornerShape(20.dp)),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isSelected)
                gradient.first().copy(alpha = 0.1f)
            else SurfaceVariantDark
        )
    ) {
        Row(
            modifier = Modifier.padding(24.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(56.dp)
                    .background(
                        Brush.linearGradient(gradient),
                        RoundedCornerShape(16.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, null, tint = Color.White, modifier = Modifier.size(28.dp))
            }

            Spacer(Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(title, style = MaterialTheme.typography.titleLarge, color = OnSurfaceDark)
                Spacer(Modifier.height(4.dp))
                Text(description, style = MaterialTheme.typography.bodySmall, color = OnSurfaceVariantDark)
            }

            if (isSelected) {
                Icon(
                    Icons.Default.CheckCircle,
                    null,
                    tint = gradient.first(),
                    modifier = Modifier.size(28.dp)
                )
            }
        }
    }
}
