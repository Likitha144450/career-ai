package com.careerai.app.ui.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.careerai.app.data.local.SessionManager
import com.careerai.app.data.model.Job
import com.careerai.app.data.remote.OpenAIService
import com.careerai.app.data.remote.JobSearchService
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class DashboardUiState(
    val userName: String = "",
    val skills: List<String> = emptyList(),
    val resumeSummary: String = "",
    val matchedJobs: List<Job> = emptyList(),
    val isLoading: Boolean = true,
    val isGeneratingSummary: Boolean = false,
    val error: String? = null
)

@HiltViewModel
class DashboardViewModel @Inject constructor(
    private val openAIService: OpenAIService,
    private val jobSearchService: JobSearchService,
    private val sessionManager: SessionManager
) : ViewModel() {

    private val _uiState = MutableStateFlow(DashboardUiState())
    val uiState: StateFlow<DashboardUiState> = _uiState.asStateFlow()

    init {
        loadDashboard()
    }

    fun loadDashboard() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            try {
                val name = sessionManager.getName()
                val skills = sessionManager.getSkills()
                val resumeSummary = sessionManager.getResumeSummary()

                _uiState.value = _uiState.value.copy(
                    userName = name,
                    skills = skills,
                    resumeSummary = resumeSummary
                )

                // If skills exist, find matching jobs via OpenAI ChatGPT
                if (skills.isNotEmpty()) {
                    val jobs = jobSearchService.searchJobs(skills = skills)
                    _uiState.value = _uiState.value.copy(matchedJobs = jobs)

                    // Auto-generate resume summary if none saved
                    if (resumeSummary.isEmpty()) {
                        generateResumeSummary(skills, sessionManager.getExperienceYears())
                    }
                }
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    error = "ಲೋಡ್ ಮಾಡಲು ಸಾಧ್ಯವಾಗಿಲ್ಲ"
                )
            } finally {
                _uiState.value = _uiState.value.copy(isLoading = false)
            }
        }
    }

    private fun generateResumeSummary(skills: List<String>, experienceYears: Int) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isGeneratingSummary = true)
            try {
                val summary = openAIService.generateResumeSummary(skills, experienceYears)
                sessionManager.saveResumeSummary(summary)
                _uiState.value = _uiState.value.copy(resumeSummary = summary)
            } finally {
                _uiState.value = _uiState.value.copy(isGeneratingSummary = false)
            }
        }
    }
}
