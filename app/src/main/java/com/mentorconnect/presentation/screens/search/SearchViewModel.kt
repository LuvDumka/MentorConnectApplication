package com.mentorconnect.presentation.screens.search

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mentorconnect.domain.model.User
import com.mentorconnect.domain.repository.UserRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class SearchUiState(
    val query: String = "",
    val results: List<User> = emptyList(),
    val allMentors: List<User> = emptyList(),
    val selectedExpertise: String? = null,
    val isLoading: Boolean = false,
    val hasSearched: Boolean = false
)

@HiltViewModel
class SearchViewModel @Inject constructor(
    private val userRepository: UserRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(SearchUiState())
    val uiState = _uiState.asStateFlow()

    private var searchJob: Job? = null

    init {
        loadAllMentors()
    }

    private fun loadAllMentors() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            userRepository.getMentors().onSuccess { mentors ->
                _uiState.update {
                    it.copy(allMentors = mentors, results = mentors, isLoading = false)
                }
            }.onFailure {
                _uiState.update { it.copy(isLoading = false) }
            }
        }
    }

    fun onQueryChanged(query: String) {
        _uiState.update { it.copy(query = query) }

        searchJob?.cancel()
        searchJob = viewModelScope.launch {
            delay(300) // debounce
            search(query)
        }
    }

    fun filterByExpertise(expertise: String?) {
        _uiState.update { it.copy(selectedExpertise = expertise) }
        if (expertise != null) {
            viewModelScope.launch {
                _uiState.update { it.copy(isLoading = true) }
                userRepository.getMentorsByExpertise(expertise).onSuccess { mentors ->
                    _uiState.update { it.copy(results = mentors, isLoading = false, hasSearched = true) }
                }
            }
        } else {
            _uiState.update { it.copy(results = it.allMentors, hasSearched = false) }
        }
    }

    private suspend fun search(query: String) {
        if (query.isBlank()) {
            _uiState.update { it.copy(results = it.allMentors, hasSearched = false) }
            return
        }
        _uiState.update { it.copy(isLoading = true, hasSearched = true) }
        userRepository.searchMentors(query).onSuccess { mentors ->
            _uiState.update { it.copy(results = mentors, isLoading = false) }
        }.onFailure {
            _uiState.update { it.copy(isLoading = false) }
        }
    }
}
