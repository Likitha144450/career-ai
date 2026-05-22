package com.careerai.app.data.remote

import com.careerai.app.data.model.Job
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

/**
 * Uses OpenAI ChatGPT to find matching jobs/schemes for user's skills.
 */
class JobSearchService(private val openAIService: OpenAIService) {

    /**
     * Search for jobs matching user's skills using ChatGPT AI.
     */
    suspend fun searchJobs(
        skills: List<String>,
        location: String = "ಕರ್ನಾಟಕ",
        category: String = ""
    ): List<Job> {
        return withContext(Dispatchers.IO) {
            try {
                val skillsText = skills.joinToString(", ")
                val categoryFilter = if (category.isNotEmpty()) "ವರ್ಗ: $category" else ""

                val systemPrompt = """
                    ನೀವು ಉದ್ಯೋಗ ಹುಡುಕಾಟ AI. ಕರ್ನಾಟಕದ ರೈತರು, ಕಾರ್ಮಿಕರು, ಮತ್ತು ಉದ್ಯೋಗಾರ್ಥಿಗಳಿಗೆ 
                    ಸೂಕ್ತ ಉದ್ಯೋಗ ಮತ್ತು ಸರ್ಕಾರಿ ಯೋಜನೆಗಳನ್ನು ಸೂಚಿಸುತ್ತೀರಿ.
                    ಕೇವಲ "|" ಬೇರ್ಪಡಿಸಿದ ಡೇಟಾ ಸಾಲುಗಳನ್ನು ಮಾತ್ರ ನೀಡಿ, ಬೇರಾವುದೇ ಪಠ್ಯ ಸೇರಿಸಬೇಡಿ.
                """.trimIndent()

                val userMessage = """
                    ಈ ಕೆಳಗಿನ ಕೌಶಲ್ಯಗಳಿಗೆ ಹೊಂದಿಕೆಯಾಗುವ 8-10 ನಿಜವಾದ ಉದ್ಯೋಗಗಳು / ಸರ್ಕಾರಿ ಯೋಜನೆಗಳನ್ನು ಹುಡುಕಿ.
                    
                    ಕೌಶಲ್ಯಗಳು: $skillsText
                    ಸ್ಥಳ: $location
                    $categoryFilter
                    
                    ಪ್ರತಿ ಉದ್ಯೋಗಕ್ಕೆ ಈ ಫಾರ್ಮ್ಯಾಟ್‌ನಲ್ಲಿ ಉತ್ತರಿಸಿ (ಪ್ರತಿ ಉದ್ಯೋಗಕ್ಕೆ ಒಂದು ಸಾಲು):
                    ಹುದ್ದೆ | ಸಂಸ್ಥೆ | ಸ್ಥಳ | ಅಗತ್ಯ_ಕೌಶಲ್ಯ1,ಕೌಶಲ್ಯ2,ಕೌಶಲ್ಯ3 | ವರ್ಗ
                    
                    ನಿಯಮಗಳು:
                    - ಕರ್ನಾಟಕದಲ್ಲಿ ಲಭ್ಯವಿರುವ ನಿಜವಾದ ಉದ್ಯೋಗಗಳು / ಯೋಜನೆಗಳನ್ನು ಸೂಚಿಸಿ
                    - ಸರ್ಕಾರಿ ಯೋಜನೆಗಳನ್ನು ಸೇರಿಸಿ (PM-KISAN, MGNREGA, ಇತ್ಯಾದಿ)
                    - ಖಾಸಗಿ ಕಂಪನಿ ಉದ್ಯೋಗಗಳನ್ನು ಸೇರಿಸಿ
                    - ಕೌಶಲ್ಯ ತರಬೇತಿ ಯೋಜನೆಗಳನ್ನು ಸೇರಿಸಿ
                    - ವರ್ಗ: ರೈತ / ವಿದ್ಯಾರ್ಥಿ / ಕಾರ್ಮಿಕ / ಮಹಿಳೆ
                    - ಕನ್ನಡದಲ್ಲಿ ಮಾತ್ರ ಬರೆಯಿರಿ
                    - ಬೇರೆ ಯಾವುದೇ ಪಠ್ಯ ಸೇರಿಸಬೇಡಿ, ಕೇವಲ "|" ಬೇರ್ಪಡಿಸಿದ ಸಾಲುಗಳು ಮಾತ್ರ
                """.trimIndent()

                val text = openAIService.callChatAPI(
                    systemPrompt = systemPrompt,
                    userMessage = userMessage,
                    maxTokens = 2000,
                    temperature = 0.3
                ) ?: return@withContext emptyList()

                parseJobResults(text, skills)
            } catch (e: Exception) {
                emptyList()
            }
        }
    }

    private fun parseJobResults(text: String, userSkills: List<String>): List<Job> {
        val userSkillsLower = userSkills.map { it.lowercase() }
        val jobs = mutableListOf<Job>()

        text.lines()
            .map { it.trim() }
            .filter { it.contains("|") && it.split("|").size >= 4 }
            .forEach { line ->
                try {
                    val parts = line.split("|").map { it.trim() }
                    if (parts.size >= 4) {
                        val title = parts[0]
                        val company = parts[1]
                        val location = parts[2]
                        val requiredSkills = parts[3].split(",").map { it.trim() }.filter { it.isNotEmpty() }
                        val category = if (parts.size >= 5) parts[4] else ""

                        val jobSkillsLower = requiredSkills.map { it.lowercase() }
                        val matchedSkills = userSkillsLower.filter { userSkill ->
                            jobSkillsLower.any { jobSkill ->
                                jobSkill.contains(userSkill) || userSkill.contains(jobSkill)
                            }
                        }

                        val job = Job(
                            _id = "ai_${System.currentTimeMillis()}_${jobs.size}",
                            title = title,
                            company = company,
                            required_skills = requiredSkills,
                            location = location,
                            category = category,
                            match_score = matchedSkills.size,
                            matched_skills = matchedSkills
                        )
                        jobs.add(job)
                    }
                } catch (e: Exception) {
                    // Skip malformed lines
                }
            }

        return jobs.sortedByDescending { it.match_score }
    }
}
