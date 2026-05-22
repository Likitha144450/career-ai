package com.careerai.app.ui.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.careerai.app.data.local.SessionManager
import com.careerai.app.data.model.Job
import com.careerai.app.data.remote.JobSearchService
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class JobsUiState(
    val jobs: List<Job> = emptyList(),
    val webSearchJobs: List<Job> = emptyList(),
    val showingWebSearch: Boolean = false,
    val isLoading: Boolean = true,
    val isSearching: Boolean = false,
    val userSkills: List<String> = emptyList(),
    val error: String? = null
)

@HiltViewModel
class JobsViewModel @Inject constructor(
    private val jobSearchService: JobSearchService,
    private val sessionManager: SessionManager
) : ViewModel() {

    private val _uiState = MutableStateFlow(JobsUiState())
    val uiState: StateFlow<JobsUiState> = _uiState.asStateFlow()

    init {
        loadRecommended()
    }

    private fun loadRecommended() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            try {
                val skills = sessionManager.getSkills()
                _uiState.value = _uiState.value.copy(userSkills = skills)

                if (skills.isNotEmpty()) {
                    val jobs = jobSearchService.searchJobs(skills = skills)
                    _uiState.value = _uiState.value.copy(
                        jobs = jobs,
                        showingWebSearch = false
                    )
                } else {
                    _uiState.value = _uiState.value.copy(
                        jobs = emptyList(),
                        showingWebSearch = false
                    )
                }
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    error = "ಉದ್ಯೋಗಗಳನ್ನು ಲೋಡ್ ಮಾಡಲು ಸಾಧ್ಯವಾಗಿಲ್ಲ"
                )
            } finally {
                _uiState.value = _uiState.value.copy(isLoading = false)
            }
        }
    }

    /**
     * AI-powered web job search using OpenAI ChatGPT.
     */
    fun searchWebJobs() {
        val skills = _uiState.value.userSkills
        if (skills.isEmpty()) {
            _uiState.value = _uiState.value.copy(
                error = "ಮೊದಲು ನಿಮ್ಮ ಪ್ರೊಫೈಲ್‌ನಲ್ಲಿ ಕೌಶಲ್ಯಗಳನ್ನು ಸೇರಿಸಿ"
            )
            return
        }

        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isSearching = true, error = null)
            try {
                val webJobs = jobSearchService.searchJobs(skills = skills)
                _uiState.value = _uiState.value.copy(
                    webSearchJobs = webJobs,
                    showingWebSearch = true
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    error = "AI ಹುಡುಕಾಟ ವಿಫಲವಾಗಿದೆ: ${e.message}"
                )
            } finally {
                _uiState.value = _uiState.value.copy(isSearching = false)
            }
        }
    }

    fun toggleViewMode() {
        _uiState.value = _uiState.value.copy(showingWebSearch = false)
        loadRecommended()
    }
}
