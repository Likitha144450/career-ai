package com.careerai.app.data.model

/**
 * Job data model — used by AI job search.
 */
data class Job(
    val _id: String = "",
    val title: String = "",
    val company: String = "",
    val required_skills: List<String> = emptyList(),
    val location: String = "",
    val category: String = "",
    val match_score: Int = 0,
    val matched_skills: List<String> = emptyList()
)

/**
 * Chat message for AI conversation.
 */
data class ChatMessage(
    val text: String,
    val isUser: Boolean,
    val timestamp: Long = System.currentTimeMillis()
)
