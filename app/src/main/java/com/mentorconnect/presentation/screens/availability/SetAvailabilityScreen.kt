package com.mentorconnect.presentation.screens.availability

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.mentorconnect.presentation.components.GradientButton
import com.mentorconnect.presentation.theme.*
import java.time.LocalDate
import java.time.format.DateTimeFormatter

private val timeSlots = listOf(
    "09:00" to "10:00", "10:00" to "11:00", "11:00" to "12:00",
    "12:00" to "13:00", "13:00" to "14:00", "14:00" to "15:00",
    "15:00" to "16:00", "16:00" to "17:00", "17:00" to "18:00",
    "18:00" to "19:00", "19:00" to "20:00", "20:00" to "21:00"
)

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun SetAvailabilityScreen(
    uiState: AvailabilityUiState,
    onDateSelected: (String) -> Unit,
    onAddSlot: (String, String) -> Unit,
    onRemoveSlot: (String) -> Unit
) {
    var showDatePicker by remember { mutableStateOf(false) }
    val datePickerState = rememberDatePickerState(initialSelectedDateMillis = System.currentTimeMillis())

    val slotsForSelectedDate = uiState.allSlots.filter { it.date == uiState.selectedDate }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundDark)
            .verticalScroll(rememberScrollState())
            .statusBarsPadding()
            .padding(16.dp)
    ) {
        Text(
            "Set Availability",
            style = MaterialTheme.typography.headlineLarge,
            color = OnSurfaceDark,
            fontWeight = FontWeight.Bold
        )
        Text(
            "Choose dates and time slots when you're available",
            style = MaterialTheme.typography.bodyMedium,
            color = OnSurfaceVariantDark
        )

        // Show error prominently at the top
        uiState.error?.let { err ->
            Spacer(Modifier.height(12.dp))
            Card(
                colors = CardDefaults.cardColors(containerColor = ErrorRed.copy(alpha = 0.15f)),
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    err,
                    style = MaterialTheme.typography.bodyMedium,
                    color = ErrorRed,
                    modifier = Modifier.padding(12.dp)
                )
            }
        }

        Spacer(Modifier.height(24.dp))

        // Date selector
        OutlinedButton(
            onClick = { showDatePicker = true },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.outlinedButtonColors(contentColor = OnSurfaceDark)
        ) {
            Icon(Icons.Default.CalendarToday, null, modifier = Modifier.size(18.dp))
            Spacer(Modifier.width(8.dp))
            Text(uiState.selectedDate)
        }

        if (showDatePicker) {
            DatePickerDialog(
                onDismissRequest = { showDatePicker = false },
                confirmButton = {
                    TextButton(onClick = {
                        datePickerState.selectedDateMillis?.let { millis ->
                            val date = java.time.Instant.ofEpochMilli(millis)
                                .atZone(java.time.ZoneId.systemDefault())
                                .toLocalDate()
                                .format(DateTimeFormatter.ISO_LOCAL_DATE)
                            onDateSelected(date)
                        }
                        showDatePicker = false
                    }) { Text("OK") }
                },
                dismissButton = {
                    TextButton(onClick = { showDatePicker = false }) { Text("Cancel") }
                }
            ) {
                DatePicker(state = datePickerState)
            }
        }

        Spacer(Modifier.height(20.dp))

        // Time slots
        Text(
            "Available Time Slots",
            style = MaterialTheme.typography.titleMedium,
            color = OnSurfaceDark,
            fontWeight = FontWeight.Bold
        )
        Text(
            "Tap to add or remove slots",
            style = MaterialTheme.typography.bodySmall,
            color = OnSurfaceVariantDark
        )
        Spacer(Modifier.height(12.dp))

        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            timeSlots.forEach { (start, end) ->
                val existingSlot = slotsForSelectedDate.find { it.startTime == start && it.endTime == end }
                val isAdded = existingSlot != null
                val isBooked = existingSlot?.isBooked == true

                FilterChip(
                    selected = isAdded,
                    onClick = {
                        if (isBooked) return@FilterChip // Can't remove booked slots
                        if (isAdded) {
                            existingSlot?.id?.let { onRemoveSlot(it) }
                        } else {
                            onAddSlot(start, end)
                        }
                    },
                    label = { Text("$start - $end") },
                    leadingIcon = {
                        Icon(
                            if (isBooked) Icons.Default.Lock
                            else if (isAdded) Icons.Default.Check
                            else Icons.Default.Add,
                            null,
                            modifier = Modifier.size(16.dp)
                        )
                    },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = if (isBooked) SlotBooked else SlotAvailable,
                        selectedLabelColor = if (isBooked) ErrorRed else SuccessGreen,
                        containerColor = ChipUnselected,
                        labelColor = OnSurfaceVariantDark
                    ),
                    shape = RoundedCornerShape(10.dp)
                )
            }
        }

        // Error
        uiState.error?.let { err ->
            Spacer(Modifier.height(12.dp))
            Text(err, style = MaterialTheme.typography.bodySmall, color = ErrorRed)
        }

        Spacer(Modifier.height(24.dp))

        // Legend
        Card(
            colors = CardDefaults.cardColors(containerColor = SurfaceVariantDark),
            shape = RoundedCornerShape(12.dp)
        ) {
            Column(Modifier.padding(16.dp)) {
                Text("Legend", style = MaterialTheme.typography.titleSmall, color = OnSurfaceDark)
                Spacer(Modifier.height(8.dp))
                LegendItem(color = SuccessGreen, label = "Available (tap to remove)")
                LegendItem(color = ErrorRed, label = "Booked (cannot modify)")
                LegendItem(color = OnSurfaceVariantDark, label = "Not set (tap to add)")
            }
        }

        Spacer(Modifier.height(100.dp))
    }
}

@Composable
private fun LegendItem(color: androidx.compose.ui.graphics.Color, label: String) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.padding(vertical = 2.dp)
    ) {
        Surface(
            modifier = Modifier.size(12.dp),
            shape = RoundedCornerShape(4.dp),
            color = color
        ) {}
        Spacer(Modifier.width(8.dp))
        Text(label, style = MaterialTheme.typography.bodySmall, color = OnSurfaceVariantDark)
    }
}
