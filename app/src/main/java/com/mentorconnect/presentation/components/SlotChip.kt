package com.mentorconnect.presentation.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.mentorconnect.domain.model.AvailabilitySlot
import com.mentorconnect.presentation.theme.*

@Composable
fun SlotChip(
    slot: AvailabilitySlot,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val bgColor by animateColorAsState(
        targetValue = when {
            slot.isBooked -> SlotBooked
            isSelected -> SlotSelected
            else -> SlotAvailable
        },
        label = "slotBg"
    )

    val borderColor by animateColorAsState(
        targetValue = when {
            slot.isBooked -> ErrorRed.copy(alpha = 0.4f)
            isSelected -> PrimaryDark
            else -> SuccessGreen.copy(alpha = 0.4f)
        },
        label = "slotBorder"
    )

    Surface(
        modifier = modifier
            .clickable(enabled = !slot.isBooked, onClick = onClick)
            .border(1.dp, borderColor, RoundedCornerShape(12.dp)),
        shape = RoundedCornerShape(12.dp),
        color = bgColor
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Default.AccessTime,
                contentDescription = null,
                tint = if (slot.isBooked) ErrorRed.copy(alpha = 0.6f)
                       else if (isSelected) PrimaryDark
                       else SuccessGreen,
                modifier = Modifier.size(16.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = slot.displayTime,
                style = MaterialTheme.typography.labelLarge,
                color = if (slot.isBooked) OnSurfaceVariantDark.copy(alpha = 0.5f)
                        else OnSurfaceDark
            )
        }
    }
}
