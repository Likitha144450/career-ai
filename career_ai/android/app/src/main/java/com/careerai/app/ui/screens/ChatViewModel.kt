package com.careerai.app.ui.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.careerai.app.data.model.ChatMessage
import com.careerai.app.data.remote.OpenAIService
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class ChatUiState(
    val messages: List<ChatMessage> = listOf(
        ChatMessage(
            text = "ನಮಸ್ಕಾರ! ನಾನು ನಿಮ್ಮ ವೃತ್ತಿ AI ಸಹಾಯಕ. ನಾನು ನಿಮಗೆ ಈ ವಿಷಯಗಳಲ್ಲಿ ಸಹಾಯ ಮಾಡಬಲ್ಲೆ:\n" +
                    "• ಉದ್ಯೋಗ ಬದಲಾವಣೆ ಮಾರ್ಗದರ್ಶನ\n" +
                    "• ಕೃಷಿ ಸಲಹೆ ಮತ್ತು ಯೋಜನೆಗಳು\n" +
                    "• ಕೌಶಲ್ಯ ಅಭಿವೃದ್ಧಿ\n" +
                    "• ಸರ್ಕಾರಿ ಯೋಜನೆಗಳ ಮಾಹಿತಿ\n\n" +
                    "ಇಂದು ನಿಮಗೆ ಏನು ಸಹಾಯ ಬೇಕು?",
            isUser = false
        )
    ),
    val isLoading: Boolean = false,
    val selectedContext: String = "career",
    val selectedLanguage: String = "kannada", // "kannada" or "english"
    val error: String? = null
)

@HiltViewModel
class ChatViewModel @Inject constructor(
    private val openAIService: OpenAIService
) : ViewModel() {

    private val _uiState = MutableStateFlow(ChatUiState())
    val uiState: StateFlow<ChatUiState> = _uiState.asStateFlow()

    fun updateContext(context: String) {
        _uiState.value = _uiState.value.copy(selectedContext = context)
    }

    fun updateLanguage(language: String) {
        _uiState.value = _uiState.value.copy(selectedLanguage = language)
    }

    fun sendMessage(message: String) {
        // Add user message
        val userMsg = ChatMessage(text = message, isUser = true)
        _uiState.value = _uiState.value.copy(
            messages = _uiState.value.messages + userMsg,
            isLoading = true
        )

        viewModelScope.launch {
            try {
                // Call OpenAI ChatGPT directly — no Flask backend needed!
                val reply = openAIService.chat(
                    message = message,
                    context = _uiState.value.selectedContext,
                    language = _uiState.value.selectedLanguage
                )
                val aiMsg = ChatMessage(text = reply, isUser = false)
                _uiState.value = _uiState.value.copy(
                    messages = _uiState.value.messages + aiMsg
                )
            } catch (e: Exception) {
                val errorMsg = ChatMessage(
                    text = "ದೋಷ: ${e.message ?: "AI ಗೆ ಸಂಪರ್ಕಿಸಲು ಸಾಧ್ಯವಾಗಿಲ್ಲ"}",
                    isUser = false
                )
                _uiState.value = _uiState.value.copy(
                    messages = _uiState.value.messages + errorMsg
                )
            } finally {
                _uiState.value = _uiState.value.copy(isLoading = false)
            }
        }
    }
}
