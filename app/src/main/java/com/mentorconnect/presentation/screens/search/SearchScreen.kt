package com.mentorconnect.presentation.screens.search

import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.mentorconnect.presentation.components.LoadingOverlay
import com.mentorconnect.presentation.components.MentorListCard
import com.mentorconnect.presentation.screens.home.EmptyState
import com.mentorconnect.presentation.theme.*

private val filterChips = listOf(
    "Android", "iOS", "Web Development", "Cloud Computing", "ML",
    "Data Science", "DevOps", "Product Management", "UI/UX Design",
    "Career Guidance", "Interview Prep", "System Design"
)

@Composable
fun SearchScreen(
    uiState: SearchUiState,
    onQueryChanged: (String) -> Unit,
    onFilterExpertise: (String?) -> Unit,
    onMentorClick: (String) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundDark)
            .statusBarsPadding()
    ) {
        // Search bar
        OutlinedTextField(
            value = uiState.query,
            onValueChange = onQueryChanged,
            placeholder = { Text("Search mentors, skills...") },
            leadingIcon = { Icon(Icons.Default.Search, null) },
            trailingIcon = {
                if (uiState.query.isNotEmpty()) {
                    IconButton(onClick = { onQueryChanged("") }) {
                        Icon(Icons.Default.Close, "Clear")
                    }
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp),
            shape = RoundedCornerShape(16.dp),
            singleLine = true,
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

        // Filter chips
        Row(
            modifier = Modifier
                .horizontalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 4.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            filterChips.forEach { chip ->
                FilterChip(
                    selected = uiState.selectedExpertise == chip,
                    onClick = {
                        onFilterExpertise(
                            if (uiState.selectedExpertise == chip) null else chip
                        )
                    },
                    label = { Text(chip, style = MaterialTheme.typography.labelMedium) },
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

        Spacer(Modifier.height(8.dp))

        // Results
        Box(modifier = Modifier.weight(1f)) {
            if (uiState.results.isEmpty() && uiState.hasSearched && !uiState.isLoading) {
                EmptyState(
                    message = "No mentors found matching your search",
                    modifier = Modifier.padding(16.dp)
                )
            } else {
                LazyColumn(
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 4.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(uiState.results, key = { it.uid }) { mentor ->
                        MentorListCard(
                            mentor = mentor,
                            onClick = { onMentorClick(mentor.uid) }
                        )
                    }
                    item { Spacer(Modifier.height(80.dp)) }
                }
            }

            if (uiState.isLoading) {
                LoadingOverlay(isLoading = true)
            }
        }
    }
}
