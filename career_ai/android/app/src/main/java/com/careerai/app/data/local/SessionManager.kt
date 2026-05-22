package com.careerai.app.data.local

import android.content.Context
import android.content.SharedPreferences
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Local profile store — no login/auth required.
 * Persists user profile data using SharedPreferences.
 */
@Singleton
class SessionManager @Inject constructor(
    @ApplicationContext context: Context
) {
    private val prefs: SharedPreferences =
        context.getSharedPreferences("career_ai_profile", Context.MODE_PRIVATE)
    private val gson = Gson()

    companion object {
        private const val KEY_NAME = "user_name"
        private const val KEY_SKILLS = "user_skills"
        private const val KEY_EDUCATION = "user_education"
        private const val KEY_EXPERIENCE = "user_experience_years"
        private const val KEY_RESUME_SUMMARY = "resume_summary"
        const val DEFAULT_NAME = "ಮಿತ್ರ" // Kannada for "Friend"
    }

    fun getName(): String = prefs.getString(KEY_NAME, DEFAULT_NAME) ?: DEFAULT_NAME

    fun saveName(name: String) {
        prefs.edit().putString(KEY_NAME, name).apply()
    }

    fun getSkills(): List<String> {
        val json = prefs.getString(KEY_SKILLS, null) ?: return emptyList()
        return try {
            val type = object : TypeToken<List<String>>() {}.type
            gson.fromJson(json, type) ?: emptyList()
        } catch (e: Exception) {
            emptyList()
        }
    }

    fun saveSkills(skills: List<String>) {
        prefs.edit().putString(KEY_SKILLS, gson.toJson(skills)).apply()
    }

    fun getEducation(): String = prefs.getString(KEY_EDUCATION, "") ?: ""

    fun saveEducation(education: String) {
        prefs.edit().putString(KEY_EDUCATION, education).apply()
    }

    fun getExperienceYears(): Int = prefs.getInt(KEY_EXPERIENCE, 0)

    fun saveExperienceYears(years: Int) {
        prefs.edit().putInt(KEY_EXPERIENCE, years).apply()
    }

    fun getResumeSummary(): String = prefs.getString(KEY_RESUME_SUMMARY, "") ?: ""

    fun saveResumeSummary(summary: String) {
        prefs.edit().putString(KEY_RESUME_SUMMARY, summary).apply()
    }

    fun clearAll() {
        prefs.edit().clear().apply()
    }
}
