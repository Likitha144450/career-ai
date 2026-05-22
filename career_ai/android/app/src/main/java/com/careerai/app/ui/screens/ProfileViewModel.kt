package com.careerai.app.ui.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.careerai.app.data.local.SessionManager
import com.careerai.app.data.remote.OpenAIService
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class ProfileUiState(
    val name: String = "",
    val skills: List<String> = emptyList(),
    val education: String = "",
    val experienceYears: Int = 0,
    val isLoadingProfile: Boolean = true,
    val isSaving: Boolean = false,
    val statusMessage: String? = null,
    val isSuccess: Boolean = false
)

@HiltViewModel
class ProfileViewModel @Inject constructor(
    private val openAIService: OpenAIService,
    private val sessionManager: SessionManager
) : ViewModel() {

    private val _uiState = MutableStateFlow(ProfileUiState())
    val uiState: StateFlow<ProfileUiState> = _uiState.asStateFlow()

    init {
        loadProfile()
    }

    private fun loadProfile() {
        _uiState.value = _uiState.value.copy(
            name = sessionManager.getName(),
            skills = sessionManager.getSkills(),
            education = sessionManager.getEducation(),
            experienceYears = sessionManager.getExperienceYears(),
            isLoadingProfile = false
        )
    }

    fun updateName(name: String) {
        _uiState.value = _uiState.value.copy(name = name, statusMessage = null)
    }

    fun updateExperience(years: Int) {
        _uiState.value = _uiState.value.copy(experienceYears = years, statusMessage = null)
    }

    fun updateEducation(education: String) {
        _uiState.value = _uiState.value.copy(education = education, statusMessage = null)
    }

    fun addSkill(skill: String) {
        if (skill.isNotBlank() && !_uiState.value.skills.contains(skill)) {
            _uiState.value = _uiState.value.copy(
                skills = _uiState.value.skills + skill,
                statusMessage = null
            )
        }
    }

    fun removeSkill(index: Int) {
        _uiState.value = _uiState.value.copy(
            skills = _uiState.value.skills.toMutableList().apply { removeAt(index) },
            statusMessage = null
        )
    }

    fun saveProfile() {
        val state = _uiState.value
        viewModelScope.launch {
            _uiState.value = state.copy(isSaving = true, statusMessage = null)
            try {
                // Save locally
                sessionManager.saveName(state.name)
                sessionManager.saveSkills(state.skills)
                sessionManager.saveEducation(state.education)
                sessionManager.saveExperienceYears(state.experienceYears)

                // Generate resume summary via OpenAI ChatGPT
                val summary = if (state.skills.isNotEmpty()) {
                    openAIService.generateResumeSummary(state.skills, state.experienceYears)
                } else ""
                if (summary.isNotEmpty()) sessionManager.saveResumeSummary(summary)

                _uiState.value = _uiState.value.copy(
                    statusMessage = "ಪ್ರೊಫೈಲ್ ಯಶಸ್ವಿಯಾಗಿ ಉಳಿಸಲಾಗಿದೆ! " +
                            if (summary.isNotEmpty()) "AI ಸಾರಾಂಶ: $summary" else "",
                    isSuccess = true
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    statusMessage = "ಉಳಿಸಲು ಸಾಧ್ಯವಾಗಿಲ್ಲ: ${e.message}",
                    isSuccess = false
                )
            } finally {
                _uiState.value = _uiState.value.copy(isSaving = false)
            }
        }
    }
}
