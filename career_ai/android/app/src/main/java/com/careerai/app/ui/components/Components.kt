package com.careerai.app.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.careerai.app.data.model.Job
import com.careerai.app.ui.theme.*

/**
 * Job card composable matching the web frontend design.
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun JobCard(
    job: Job,
    showMatchScore: Boolean = false,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = BgCard),
        border = androidx.compose.foundation.BorderStroke(1.dp, BorderColor)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            // Title + Match Score
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Text(
                    text = job.title,
                    style = MaterialTheme.typography.titleMedium,
                    color = Color.White,
                    modifier = Modifier.weight(1f)
                )
                if (showMatchScore && job.match_score > 0) {
                    Surface(
                        shape = RoundedCornerShape(999.dp),
                        color = MatchGreenBg,
                        border = androidx.compose.foundation.BorderStroke(1.dp, MatchGreen.copy(alpha = 0.3f))
                    ) {
                        Text(
                            text = "ಹೊಂದಾಣಿಕೆ: ${job.match_score}",
                            color = MatchGreen,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Medium,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Company + Location
            Text(
                text = "🏢 ${job.company} • 📍 ${job.location}",
                style = MaterialTheme.typography.bodyMedium,
                color = TextMuted
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Required Skills
            Text(
                text = "ಅಗತ್ಯ ಕೌಶಲ್ಯಗಳು:",
                style = MaterialTheme.typography.labelMedium,
                color = TextMuted
            )
            Spacer(modifier = Modifier.height(6.dp))

            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                job.required_skills.forEach { skill ->
                    val isMatched = showMatchScore &&
                            job.matched_skills.map { it.lowercase() }.contains(skill.lowercase())
                    SkillChip(
                        text = skill,
                        isMatched = isMatched
                    )
                }
            }
        }
    }
}

/**
 * Skill chip composable — green if matched, grey if not.
 */
@Composable
fun SkillChip(
    text: String,
    isMatched: Boolean = false,
    onRemove: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    val bgColor = if (isMatched) MatchGreenBg else BgInput
    val textColor = if (isMatched) MatchGreen else TextMuted
    val borderColor = if (isMatched) MatchGreen.copy(alpha = 0.3f) else Color.Transparent

    Surface(
        shape = RoundedCornerShape(999.dp),
        color = bgColor,
        border = if (isMatched) androidx.compose.foundation.BorderStroke(1.dp, borderColor) else null,
        modifier = modifier
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
        ) {
            Text(
                text = text,
                color = textColor,
                fontSize = 12.sp,
                fontWeight = FontWeight.Medium
            )
            if (onRemove != null) {
                Spacer(modifier = Modifier.width(4.dp))
                TextButton(
                    onClick = onRemove,
                    contentPadding = PaddingValues(0.dp),
                    modifier = Modifier.size(16.dp)
                ) {
                    Text("×", color = textColor, fontSize = 14.sp)
                }
            }
        }
    }
}

/**
 * Loading indicator composable.
 */
@Composable
fun LoadingIndicator(
    message: String = "ಲೋಡ್ ಆಗುತ್ತಿದೆ...",
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxWidth().padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        CircularProgressIndicator(color = Primary)
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = message,
            style = MaterialTheme.typography.bodyMedium,
            color = TextMuted
        )
    }
}
