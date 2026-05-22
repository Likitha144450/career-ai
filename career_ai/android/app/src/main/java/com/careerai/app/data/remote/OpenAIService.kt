package com.careerai.app.data.remote

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONArray
import org.json.JSONObject
import java.util.concurrent.TimeUnit

/**
 * Direct OpenAI ChatGPT API service — calls OpenAI from the Android app.
 * No Flask backend needed.
 */
class OpenAIService {

    companion object {
        // Get your API key from https://platform.openai.com/api-keys
        const val API_KEY = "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"
        const val MODEL_NAME = "gpt-4o-mini"
        private const val BASE_URL = "https://api.openai.com/v1/chat/completions"
    }

    private val client = OkHttpClient.Builder()
        .connectTimeout(30, TimeUnit.SECONDS)
        .readTimeout(60, TimeUnit.SECONDS)
        .writeTimeout(30, TimeUnit.SECONDS)
        .build()

    // Base Kannada system prompt
    private val kannadaSystemPrompt = """
        ನೀವು "ಕೆರಿಯರ್ AI" — ಕರ್ನಾಟಕದ ರೈತರು, ನಿರುದ್ಯೋಗಿಗಳು, 
        ಮತ್ತು ಗ್ರಾಮೀಣ ಜನರಿಗೆ ಸಹಾಯ ಮಾಡುವ AI ಸಹಾಯಕ. 
        ನೀವು ಯಾವಾಗಲೂ ಕನ್ನಡದಲ್ಲಿ ಉತ್ತರಿಸಬೇಕು. 
        ಸರಳ ಭಾಷೆಯಲ್ಲಿ ಮಾತನಾಡಿ.
    """.trimIndent()

    // Base English system prompt
    private val englishSystemPrompt = """
        You are "CareerAI" — an AI assistant helping farmers, unemployed, 
        and rural people in Karnataka, India.
        You must always respond in English. Use simple language.
    """.trimIndent()

    // Context-specific system prompts (Kannada)
    private val kannadaContextPrompts = mapOf(
        "career" to """
            $kannadaSystemPrompt
            ನೀವು ವೃತ್ತಿಪರ ಉದ್ಯೋಗ ಸಲಹೆಗಾರ. ಉದ್ಯೋಗ ಶಿಫಾರಸುಗಳು, 
            ವೃತ್ತಿ ಮಾರ್ಗಗಳು, ಸಂದರ್ಶನ ತಯಾರಿಯಲ್ಲಿ ಸಹಾಯ ಮಾಡಿ.
            ಉತ್ತರ 150 ಪದಗಳಿಗಿಂತ ಕಡಿಮೆ ಇರಲಿ.
        """.trimIndent(),
        "farming" to """
            $kannadaSystemPrompt
            ನೀವು ಕೃಷಿ ತಜ್ಞ. ಬೆಳೆ ಮಾರ್ಗದರ್ಶನ, ಕೃಷಿ ಯೋಜನೆಗಳು, 
            ಮಂಡಿ ಬೆಲೆಗಳು, ಆಧುನಿಕ ಕೃಷಿ ತಂತ್ರಗಳ ಬಗ್ಗೆ ಸಲಹೆ ನೀಡಿ.
        """.trimIndent(),
        "schemes" to """
            $kannadaSystemPrompt
            ನೀವು ಸರ್ಕಾರಿ ಯೋಜನೆ ತಜ್ಞ. PM-KISAN, MGNREGA, ರೈತ ಸಿರಿ, 
            ಇತರ ಕೇಂದ್ರ/ರಾಜ್ಯ ಸರ್ಕಾರಿ ಯೋಜನೆಗಳ ಬಗ್ಗೆ ಮಾಹಿತಿ ನೀಡಿ.
            ಅರ್ಹತೆ ಮತ್ತು ಅರ್ಜಿ ಪ್ರಕ್ರಿಯೆಯನ್ನು ವಿವರಿಸಿ.
        """.trimIndent(),
        "skills" to """
            $kannadaSystemPrompt
            ನೀವು ಕೌಶಲ್ಯ ಅಭಿವೃದ್ಧಿ ತಜ್ಞ. ಕೌಶಲ್ಯ ಏನೆಂದು ವಿವರಿಸಿ, 
            ಕಲಿಯುವ ಮಾರ್ಗ ತಿಳಿಸಿ. ಉಚಿತ ತರಬೇತಿ ಯೋಜನೆಗಳ ಬಗ್ಗೆ ಮಾಹಿತಿ ನೀಡಿ.
        """.trimIndent()
    )

    // Context-specific system prompts (English)
    private val englishContextPrompts = mapOf(
        "career" to """
            $englishSystemPrompt
            You are a career counselor. Help with job recommendations, 
            career paths, and interview preparation.
            Keep responses under 150 words.
        """.trimIndent(),
        "farming" to """
            $englishSystemPrompt
            You are a farming expert. Provide guidance on crops, 
            farming schemes, market prices, and modern farming techniques.
        """.trimIndent(),
        "schemes" to """
            $englishSystemPrompt
            You are a government schemes expert. Provide information about 
            PM-KISAN, MGNREGA, Farmer schemes, and other government programs.
            Explain eligibility and application process.
        """.trimIndent(),
        "skills" to """
            $englishSystemPrompt
            You are a skill development expert. Explain what skills are, 
            how to learn them. Provide information about free training programs.
        """.trimIndent()
    )

    /**
     * Send a chat message to OpenAI ChatGPT and get response.
     */
    suspend fun chat(message: String, context: String = "career", language: String = "kannada"): String {
        return withContext(Dispatchers.IO) {
            try {
                val prompts = if (language.lowercase() == "english") englishContextPrompts else kannadaContextPrompts
                val systemPrompt = prompts[context] ?: prompts["career"]!!
                val responseText = callChatAPI(systemPrompt, message, maxTokens = 500, temperature = 0.7)
                
                if (language.lowercase() == "english") {
                    responseText ?: "Sorry, I couldn't generate a response."
                } else {
                    responseText ?: "ಕ್ಷಮಿಸಿ, ಉತ್ತರ ನೀಡಲು ಸಾಧ್ಯವಾಗಿಲ್ಲ."
                }
            } catch (e: Exception) {
                if (language.lowercase() == "english") {
                    "Error: ${e.message ?: "Could not connect to AI"}"
                } else {
                    "ದೋಷ: ${e.message ?: "AI ಗೆ ಸಂಪರ್ಕಿಸಲು ಸಾಧ್ಯವಾಗಿಲ್ಲ"}"
                }
            }
        }
    }

    /**
     * Generate Kannada resume summary from user skills.
     */
    suspend fun generateResumeSummary(skills: List<String>, experienceYears: Int): String {
        return withContext(Dispatchers.IO) {
            try {
                val userMessage = """
                    ಈ ವ್ಯಕ್ತಿಯ ವೃತ್ತಿಪರ ಸಾರಾಂಶವನ್ನು ಕನ್ನಡದಲ್ಲಿ ಬರೆಯಿರಿ:
                    ಕೌಶಲ್ಯಗಳು: ${skills.joinToString(", ")}
                    ಅನುಭವ: $experienceYears ವರ್ಷಗಳು
                    
                    50 ಪದಗಳಿಗಿಂತ ಕಡಿಮೆಯಲ್ಲಿ ಬರೆಯಿರಿ. ವೃತ್ತಿಪರ ಧ್ವನಿಯಲ್ಲಿ ಇರಲಿ.
                """.trimIndent()
                val responseText = callChatAPI(kannadaSystemPrompt, userMessage, maxTokens = 200, temperature = 0.5)
                responseText ?: "ಸಾರಾಂಶ ರಚಿಸಲು ಸಾಧ್ಯವಾಗಿಲ್ಲ"
            } catch (e: Exception) {
                "AI ಸಾರಾಂಶ ರಚಿಸಲು ಸಾಧ್ಯವಾಗಿಲ್ಲ: ${e.message}"
            }
        }
    }

    /**
     * Internal helper to call OpenAI Chat Completions API.
     */
    fun callChatAPI(
        systemPrompt: String,
        userMessage: String,
        maxTokens: Int = 1000,
        temperature: Double = 0.7
    ): String? {
        val messagesArray = JSONArray().apply {
            put(JSONObject().apply {
                put("role", "system")
                put("content", systemPrompt)
            })
            put(JSONObject().apply {
                put("role", "user")
                put("content", userMessage)
            })
        }

        val requestBody = JSONObject().apply {
            put("model", MODEL_NAME)
            put("messages", messagesArray)
            put("max_tokens", maxTokens)
            put("temperature", temperature)
        }.toString()

        val request = Request.Builder()
            .url(BASE_URL)
            .addHeader("Authorization", "Bearer $API_KEY")
            .addHeader("Content-Type", "application/json")
            .post(requestBody.toRequestBody("application/json".toMediaType()))
            .build()

        val response = client.newCall(request).execute()
        val responseBodyStr = response.body?.string() ?: return null

        if (!response.isSuccessful) {
            throw Exception("OpenAI API error ${response.code}: $responseBodyStr")
        }

        val json = JSONObject(responseBodyStr)
        return json
            .getJSONArray("choices")
            .getJSONObject(0)
            .getJSONObject("message")
            .getString("content")
            .trim()
    }
}
