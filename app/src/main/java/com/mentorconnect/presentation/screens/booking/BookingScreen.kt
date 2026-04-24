package com.mentorconnect.presentation.screens.booking

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.mentorconnect.presentation.components.*
import com.mentorconnect.presentation.theme.*
import java.time.LocalDate
import java.time.format.DateTimeFormatter

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun BookingScreen(
    uiState: BookingUiState,
    onBack: () -> Unit,
    onDateSelected: (String) -> Unit,
    onSlotSelected: (com.mentorconnect.domain.model.AvailabilitySlot) -> Unit,
    onNotesChanged: (String) -> Unit,
    onBook: () -> Unit,
    onBookingComplete: () -> Unit
) {
    // Navigate away after booking success
    LaunchedEffect(uiState.bookingSuccess) {
        if (uiState.bookingSuccess) {
            onBookingComplete()
        }
    }

    val datePickerState = rememberDatePickerState(
        initialSelectedDateMillis = System.currentTimeMillis()
    )

    var showDatePicker by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Book Session") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = BackgroundDark,
                    titleContentColor = OnSurfaceDark,
                    navigationIconContentColor = OnSurfaceDark
                )
            )
        },
        containerColor = BackgroundDark
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {
            // Mentor info
            uiState.mentor?.let { mentor ->
                Card(
                    colors = CardDefaults.cardColors(containerColor = SurfaceVariantDark),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Person, null, tint = PrimaryDark, modifier = Modifier.size(40.dp))
                        Spacer(Modifier.width(12.dp))
                        Column {
                            Text(mentor.displayName, style = MaterialTheme.typography.titleMedium, color = OnSurfaceDark)
                            Text(mentor.industry, style = MaterialTheme.typography.bodySmall, color = OnSurfaceVariantDark)
                        }
                    }
                }
            }

            Spacer(Modifier.height(20.dp))

            // Date selector
            Text("Select Date", style = MaterialTheme.typography.titleMedium, color = OnSurfaceDark, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(8.dp))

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

            // Available slots
            Text("Available Time Slots", style = MaterialTheme.typography.titleMedium, color = OnSurfaceDark, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(8.dp))

            if (uiState.isLoading) {
                CircularProgressIndicator(
                    modifier = Modifier.align(Alignment.CenterHorizontally).padding(16.dp),
                    color = PrimaryDark
                )
            } else if (uiState.availableSlots.isEmpty()) {
                Card(
                    colors = CardDefaults.cardColors(containerColor = SurfaceVariantDark),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        Modifier.padding(24.dp).fillMaxWidth(),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(Icons.Default.EventBusy, null, tint = OnSurfaceVariantDark, modifier = Modifier.size(40.dp))
                        Spacer(Modifier.height(8.dp))
                        Text(
                            "No available slots on this date",
                            style = MaterialTheme.typography.bodyMedium,
                            color = OnSurfaceVariantDark
                        )
                    }
                }
            } else {
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    uiState.availableSlots.forEach { slot ->
                        SlotChip(
                            slot = slot,
                            isSelected = uiState.selectedSlot?.id == slot.id,
                            onClick = { onSlotSelected(slot) }
                        )
                    }
                }
            }

            Spacer(Modifier.height(20.dp))

            // Notes
            Text("Session Notes (Optional)", style = MaterialTheme.typography.titleMedium, color = OnSurfaceDark)
            Spacer(Modifier.height(8.dp))
            OutlinedTextField(
                value = uiState.notes,
                onValueChange = onNotesChanged,
                placeholder = { Text("What would you like to discuss?") },
                modifier = Modifier.fillMaxWidth().height(100.dp),
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = PrimaryDark,
                    unfocusedBorderColor = CardBorder,
                    focusedContainerColor = SurfaceVariantDark,
                    unfocusedContainerColor = SurfaceVariantDark,
                    focusedTextColor = OnSurfaceDark,
                    unfocusedTextColor = OnSurfaceDark,
                    cursorColor = PrimaryDark
                )
            )

            // Error
            uiState.error?.let { err ->
                Spacer(Modifier.height(12.dp))
                Text(err, style = MaterialTheme.typography.bodySmall, color = ErrorRed)
            }

            Spacer(Modifier.height(24.dp))

            // Book button
            GradientButton(
                text = "Confirm Booking",
                onClick = onBook,
                modifier = Modifier.fillMaxWidth().height(52.dp),
                enabled = uiState.selectedSlot != null && !uiState.isLoading,
                icon = Icons.Default.CheckCircle
            )

            Spacer(Modifier.height(24.dp))
        }
    }
}
