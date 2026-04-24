package com.mentorconnect.presentation.screens.onboarding

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.mentorconnect.presentation.components.GradientButton
import com.mentorconnect.presentation.components.LoadingOverlay
import com.mentorconnect.presentation.theme.*

private val expertiseOptions = listOf(
    "Android", "iOS", "Web Development", "Cloud Computing", "Machine Learning",
    "Data Science", "Cybersecurity", "DevOps", "Product Management", "UI/UX Design",
    "Blockchain", "AI/NLP", "Backend", "Frontend", "Full Stack",
    "System Design", "Interview Prep", "Resume Review", "Career Guidance", "Leadership"
)

private val industryOptions = listOf(
    "Technology", "Finance", "Healthcare", "Education", "E-Commerce",
    "Consulting", "Media", "Telecom", "Automotive", "Gaming", "Government"
)

@OptIn(ExperimentalLayoutApi::class, ExperimentalMaterial3Api::class)
@Composable
fun MentorProfileSetupScreen(
    uiState: OnboardingUiState,
    initialName: String,
    onSave: (String, String, List<String>, String, Int) -> Unit
) {
    var name by remember { mutableStateOf(initialName) }
    var bio by remember { mutableStateOf("") }
    var selectedExpertise by remember { mutableStateOf(setOf<String>()) }
    var selectedIndustry by remember { mutableStateOf("") }
    var yearsExp by remember { mutableStateOf("") }
    var industryExpanded by remember { mutableStateOf(false) }

    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(BackgroundDark)
                .verticalScroll(rememberScrollState())
                .padding(24.dp)
        ) {
            Spacer(Modifier.height(16.dp))

            Text(
                "Set Up Your Mentor Profile",
                style = MaterialTheme.typography.displaySmall,
                color = OnSurfaceDark,
                fontWeight = FontWeight.Bold
            )
            Text(
                "Help mentees find you by completing your profile",
                style = MaterialTheme.typography.bodyMedium,
                color = OnSurfaceVariantDark,
                modifier = Modifier.padding(top = 8.dp)
            )

            Spacer(Modifier.height(32.dp))

            // Name
            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Display Name") },
                leadingIcon = { Icon(Icons.Default.Person, null) },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                singleLine = true,
                colors = setupFieldColors()
            )

            Spacer(Modifier.height(16.dp))

            // Bio
            OutlinedTextField(
                value = bio,
                onValueChange = { bio = it },
                label = { Text("Bio / About You") },
                leadingIcon = { Icon(Icons.Default.Info, null) },
                modifier = Modifier.fillMaxWidth().height(120.dp),
                shape = RoundedCornerShape(12.dp),
                maxLines = 4,
                colors = setupFieldColors()
            )

            Spacer(Modifier.height(16.dp))

            // Industry dropdown
            Text("Industry", style = MaterialTheme.typography.titleSmall, color = OnSurfaceDark)
            Spacer(Modifier.height(8.dp))

            ExposedDropdownMenuBox(
                expanded = industryExpanded,
                onExpandedChange = { industryExpanded = it }
            ) {
                OutlinedTextField(
                    value = selectedIndustry,
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Select Industry") },
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(industryExpanded) },
                    modifier = Modifier.fillMaxWidth().menuAnchor(),
                    shape = RoundedCornerShape(12.dp),
                    colors = setupFieldColors()
                )
                ExposedDropdownMenu(
                    expanded = industryExpanded,
                    onDismissRequest = { industryExpanded = false }
                ) {
                    industryOptions.forEach { industry ->
                        DropdownMenuItem(
                            text = { Text(industry) },
                            onClick = {
                                selectedIndustry = industry
                                industryExpanded = false
                            }
                        )
                    }
                }
            }

            Spacer(Modifier.height(16.dp))

            // Years of experience
            OutlinedTextField(
                value = yearsExp,
                onValueChange = { if (it.length <= 2 && it.all { c -> c.isDigit() }) yearsExp = it },
                label = { Text("Years of Experience") },
                leadingIcon = { Icon(Icons.Default.WorkHistory, null) },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                colors = setupFieldColors()
            )

            Spacer(Modifier.height(20.dp))

            // Expertise tags
            Text("Areas of Expertise", style = MaterialTheme.typography.titleSmall, color = OnSurfaceDark)
            Text(
                "Select all that apply",
                style = MaterialTheme.typography.bodySmall,
                color = OnSurfaceVariantDark,
                modifier = Modifier.padding(top = 4.dp)
            )
            Spacer(Modifier.height(8.dp))

            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                expertiseOptions.forEach { skill ->
                    val isSelected = skill in selectedExpertise
                    FilterChip(
                        selected = isSelected,
                        onClick = {
                            selectedExpertise = if (isSelected)
                                selectedExpertise - skill
                            else
                                selectedExpertise + skill
                        },
                        label = { Text(skill) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = PrimaryContainer,
                            selectedLabelColor = PrimaryDark,
                            containerColor = ChipUnselected,
                            labelColor = OnSurfaceVariantDark
                        ),
                        shape = RoundedCornerShape(10.dp)
                    )
                }
            }

            Spacer(Modifier.height(32.dp))

            GradientButton(
                text = "Complete Profile",
                onClick = {
                    val years = yearsExp.toIntOrNull() ?: 0
                    onSave(name, bio, selectedExpertise.toList(), selectedIndustry, years)
                },
                modifier = Modifier.fillMaxWidth().height(52.dp),
                enabled = name.isNotBlank() && selectedExpertise.isNotEmpty() && !uiState.isLoading
            )

            Spacer(Modifier.height(24.dp))
        }

        LoadingOverlay(isLoading = uiState.isLoading)
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun MenteeProfileSetupScreen(
    uiState: OnboardingUiState,
    initialName: String,
    onSave: (String, String, List<String>) -> Unit
) {
    var name by remember { mutableStateOf(initialName) }
    var bio by remember { mutableStateOf("") }
    var selectedInterests by remember { mutableStateOf(setOf<String>()) }

    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(BackgroundDark)
                .verticalScroll(rememberScrollState())
                .padding(24.dp)
        ) {
            Spacer(Modifier.height(16.dp))

            Text(
                "Set Up Your Profile",
                style = MaterialTheme.typography.displaySmall,
                color = OnSurfaceDark,
                fontWeight = FontWeight.Bold
            )
            Text(
                "Tell us about your interests to find the right mentors",
                style = MaterialTheme.typography.bodyMedium,
                color = OnSurfaceVariantDark,
                modifier = Modifier.padding(top = 8.dp)
            )

            Spacer(Modifier.height(32.dp))

            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Display Name") },
                leadingIcon = { Icon(Icons.Default.Person, null) },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                singleLine = true,
                colors = setupFieldColors()
            )

            Spacer(Modifier.height(16.dp))

            OutlinedTextField(
                value = bio,
                onValueChange = { bio = it },
                label = { Text("Tell us about yourself") },
                leadingIcon = { Icon(Icons.Default.Info, null) },
                modifier = Modifier.fillMaxWidth().height(120.dp),
                shape = RoundedCornerShape(12.dp),
                maxLines = 4,
                colors = setupFieldColors()
            )

            Spacer(Modifier.height(20.dp))

            Text("What are you interested in?", style = MaterialTheme.typography.titleSmall, color = OnSurfaceDark)
            Spacer(Modifier.height(8.dp))

            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                expertiseOptions.forEach { interest ->
                    val isSelected = interest in selectedInterests
                    FilterChip(
                        selected = isSelected,
                        onClick = {
                            selectedInterests = if (isSelected)
                                selectedInterests - interest
                            else
                                selectedInterests + interest
                        },
                        label = { Text(interest) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = PrimaryContainer,
                            selectedLabelColor = PrimaryDark,
                            containerColor = ChipUnselected,
                            labelColor = OnSurfaceVariantDark
                        ),
                        shape = RoundedCornerShape(10.dp)
                    )
                }
            }

            Spacer(Modifier.height(32.dp))

            GradientButton(
                text = "Get Started",
                onClick = { onSave(name, bio, selectedInterests.toList()) },
                modifier = Modifier.fillMaxWidth().height(52.dp),
                enabled = name.isNotBlank() && !uiState.isLoading
            )

            Spacer(Modifier.height(24.dp))
        }

        LoadingOverlay(isLoading = uiState.isLoading)
    }
}

@Composable
private fun setupFieldColors() = OutlinedTextFieldDefaults.colors(
    focusedBorderColor = PrimaryDark,
    unfocusedBorderColor = CardBorder,
    focusedContainerColor = SurfaceVariantDark,
    unfocusedContainerColor = SurfaceVariantDark,
    focusedTextColor = OnSurfaceDark,
    unfocusedTextColor = OnSurfaceDark,
    cursorColor = PrimaryDark
)
