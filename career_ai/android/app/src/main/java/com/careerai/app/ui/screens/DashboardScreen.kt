package com.careerai.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.careerai.app.ui.components.JobCard
import com.careerai.app.ui.components.LoadingIndicator
import com.careerai.app.ui.components.SkillChip
import com.careerai.app.ui.theme.*

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun DashboardScreen(
    onNavigateToChat: () -> Unit,
    onNavigateToProfile: () -> Unit,
    onNavigateToJobs: () -> Unit,
    viewModel: DashboardViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BgDark)
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        // Header
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = "ಸ್ವಾಗತ, ${uiState.userName}!",
                    style = MaterialTheme.typography.headlineMedium,
                    color = Color.White
                )
                Text(
                    text = "ನಿಮ್ಮ ವೃತ್ತಿ ಸಾರಾಂಶ ಇಲ್ಲಿದೆ",
                    style = MaterialTheme.typography.bodyMedium,
                    color = TextMuted
                )
            }
            Button(
                onClick = onNavigateToChat,
                shape = RoundedCornerShape(8.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Primary)
            ) {
                Text("AI ಚಾಟ್")
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Profile Summary Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = BgCard)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "ನಿಮ್ಮ ಪ್ರೊಫೈಲ್",
                        style = MaterialTheme.typography.titleLarge,
                        color = Color.White
                    )
                    TextButton(onClick = onNavigateToProfile) {
                        Text("ಸಂಪಾದಿಸಿ", color = Primary)
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                if (uiState.isLoading) {
                    LoadingIndicator()
                } else {
                    Text(
                        text = "ಕೌಶಲ್ಯಗಳು:",
                        style = MaterialTheme.typography.labelLarge,
                        color = TextMuted
                    )
                    Spacer(modifier = Modifier.height(8.dp))

                    if (uiState.skills.isNotEmpty()) {
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            uiState.skills.forEach { skill ->
                                SkillChip(text = skill)
                            }
                        }
                    } else {
                        Text(
                            text = "ಇನ್ನೂ ಕೌಶಲ್ಯಗಳನ್ನು ಸೇರಿಸಿಲ್ಲ",
                            style = MaterialTheme.typography.bodyMedium,
                            color = TextMuted
                        )
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // Resume Summary
                    Text(
                        text = "AI ರೆಸ್ಯೂಮ್ ಸಾರಾಂಶ:",
                        style = MaterialTheme.typography.labelLarge,
                        color = TextMuted
                    )
                    Spacer(modifier = Modifier.height(8.dp))

                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = BgInput
                    ) {
                        Row(modifier = Modifier.padding(12.dp)) {
                            Divider(
                                modifier = Modifier.width(3.dp).height(60.dp),
                                color = Primary
                            )
                            Spacer(modifier = Modifier.width(12.dp))
                            Text(
                                text = uiState.resumeSummary.ifEmpty {
                                    "ನಿಮ್ಮ ಪ್ರೊಫೈಲ್ ಮತ್ತು ಕೌಶಲ್ಯಗಳನ್ನು ನವೀಕರಿಸಿ, AI ಸಾರಾಂಶ ಪಡೆಯಿರಿ."
                                },
                                style = MaterialTheme.typography.bodyMedium,
                                fontStyle = FontStyle.Italic,
                                color = TextMain
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Job Matches Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = BgCard)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "ಉದ್ಯೋಗ ಹೊಂದಾಣಿಕೆಗಳು",
                        style = MaterialTheme.typography.titleLarge,
                        color = Color.White
                    )
                    TextButton(onClick = onNavigateToJobs) {
                        Text("ಎಲ್ಲಾ ನೋಡಿ", color = Primary)
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                if (uiState.isLoading) {
                    LoadingIndicator(message = "ಉದ್ಯೋಗಗಳನ್ನು ಹುಡುಕುತ್ತಿದೆ...")
                } else if (uiState.matchedJobs.isEmpty()) {
                    if (uiState.skills.isEmpty()) {
                        Column(
                            modifier = Modifier.fillMaxWidth().padding(vertical = 16.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = "ಉದ್ಯೋಗ ಶಿಫಾರಸುಗಳನ್ನು ನೋಡಲು ಕೌಶಲ್ಯಗಳನ್ನು ಸೇರಿಸಿ",
                                color = TextMuted,
                                style = MaterialTheme.typography.bodyMedium
                            )
                            Spacer(modifier = Modifier.height(12.dp))
                            Button(
                                onClick = onNavigateToProfile,
                                shape = RoundedCornerShape(8.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = BgInput)
                            ) {
                                Text("ಪ್ರೊಫೈಲ್ ನವೀಕರಿಸಿ")
                            }
                        }
                    } else {
                        Text(
                            text = "ಉದ್ಯೋಗಗಳು ಲೋಡ್ ಆಗಲಿಲ್ಲ. Jobs ಟ್ಯಾಬ್‌ನಲ್ಲಿ AI ಹುಡುಕಾಟ ಮಾಡಿ.",
                            color = TextMuted,
                            style = MaterialTheme.typography.bodyMedium,
                            modifier = Modifier.padding(vertical = 16.dp)
                        )
                    }
                } else {
                    uiState.matchedJobs.take(3).forEach { job ->
                        JobCard(
                            job = job,
                            showMatchScore = true,
                            modifier = Modifier.padding(bottom = 12.dp)
                        )
                    }
                }
            }
        }
    }
}
