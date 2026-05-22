package com.careerai.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.careerai.app.ui.components.JobCard
import com.careerai.app.ui.components.LoadingIndicator
import com.careerai.app.ui.theme.*

@Composable
fun JobsScreen(
    onNavigateToProfile: () -> Unit,
    viewModel: JobsViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BgDark)
            .padding(16.dp)
    ) {
        // Header
        Text(
            text = "ನಿಮಗೆ ಶಿಫಾರಸು ಮಾಡಿದ ಉದ್ಯೋಗಗಳು",
            style = MaterialTheme.typography.headlineMedium,
            color = Color.White,
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = "ನಿಮ್ಮ ಕೌಶಲ್ಯಗಳ ಆಧಾರದ ಮೇಲೆ AI ಆಯ್ಕೆ ಮಾಡಿದೆ",
            style = MaterialTheme.typography.bodyMedium,
            color = TextMuted,
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Action buttons
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = { viewModel.searchWebJobs() },
                shape = RoundedCornerShape(8.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (uiState.showingWebSearch) Primary else Saffron
                ),
                enabled = !uiState.isSearching,
                modifier = Modifier.weight(1f)
            ) {
                if (uiState.isSearching) {
                    CircularProgressIndicator(
                        color = Color.White,
                        modifier = Modifier.size(16.dp),
                        strokeWidth = 2.dp
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("ಹುಡುಕುತ್ತಿದೆ...", fontSize = 12.sp)
                } else {
                    Text("🔍 AI ಹುಡುಕಾಟ", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                }
            }

            Button(
                onClick = { viewModel.toggleViewMode() },
                shape = RoundedCornerShape(8.dp),
                colors = ButtonDefaults.buttonColors(containerColor = BgInput),
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = if (uiState.showingWebSearch) "ಶಿಫಾರಸು" else "ಮರು ಹುಡುಕಾಟ",
                    fontSize = 12.sp
                )
            }

            Button(
                onClick = onNavigateToProfile,
                shape = RoundedCornerShape(8.dp),
                colors = ButtonDefaults.buttonColors(containerColor = BgInput),
                modifier = Modifier.weight(1f)
            ) {
                Text("ಕೌಶಲ್ಯ", fontSize = 12.sp)
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Web search banner
        if (uiState.showingWebSearch) {
            Surface(
                shape = RoundedCornerShape(8.dp),
                color = Saffron.copy(alpha = 0.15f)
            ) {
                Row(
                    modifier = Modifier.padding(12.dp).fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("🌐 ", fontSize = 20.sp)
                    Column {
                        Text(
                            text = "AI ವೆಬ್ ಹುಡುಕಾಟ ಫಲಿತಾಂಶ",
                            color = Saffron,
                            fontWeight = FontWeight.Bold,
                            style = MaterialTheme.typography.labelLarge
                        )
                        Text(
                            text = "AI ನಿಮ್ಮ ಕೌಶಲ್ಯಗಳಿಗೆ ಹೊಂದಿಕೆಯಾಗುವ ಉದ್ಯೋಗಗಳನ್ನು ಕಂಡುಹಿಡಿದಿದೆ",
                            color = TextMuted,
                            style = MaterialTheme.typography.labelMedium
                        )
                    }
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
        }

        // Error
        if (uiState.error != null) {
            Surface(
                shape = RoundedCornerShape(8.dp),
                color = Danger.copy(alpha = 0.1f)
            ) {
                Text(
                    text = uiState.error!!,
                    color = Danger,
                    modifier = Modifier.padding(12.dp).fillMaxWidth(),
                    textAlign = TextAlign.Center,
                    style = MaterialTheme.typography.bodyMedium
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
        }

        // Job list
        val displayJobs = if (uiState.showingWebSearch) uiState.webSearchJobs else uiState.jobs

        if (uiState.isLoading) {
            LoadingIndicator(message = "ಉದ್ಯೋಗಗಳನ್ನು ಹುಡುಕಲಾಗುತ್ತಿದೆ...")
        } else if (displayJobs.isEmpty() && !uiState.isSearching) {
            Column(
                modifier = Modifier.fillMaxWidth().padding(48.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = if (uiState.userSkills.isEmpty()) "ಮೊದಲು ಕೌಶಲ್ಯ ಸೇರಿಸಿ"
                    else "AI ಉದ್ಯೋಗಗಳನ್ನು ಕಂಡುಹಿಡಿಯಲಿಲ್ಲ",
                    style = MaterialTheme.typography.titleLarge,
                    color = Color.White,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(8.dp))
                if (uiState.userSkills.isEmpty()) {
                    Button(
                        onClick = onNavigateToProfile,
                        shape = RoundedCornerShape(8.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Primary)
                    ) {
                        Text("ಪ್ರೊಫೈಲ್ ನವೀಕರಿಸಿ")
                    }
                } else {
                    Text(
                        text = "\"AI ಹುಡುಕಾಟ\" ಒತ್ತಿ ಉದ್ಯೋಗಗಳನ್ನು ಹುಡುಕಿ",
                        style = MaterialTheme.typography.bodyMedium,
                        color = TextMuted,
                        textAlign = TextAlign.Center
                    )
                }
            }
        } else {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(displayJobs) { job ->
                    JobCard(
                        job = job,
                        showMatchScore = true
                    )
                }
            }
        }
    }
}
