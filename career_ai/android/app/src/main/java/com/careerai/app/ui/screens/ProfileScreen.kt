package com.careerai.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.careerai.app.ui.components.SkillChip
import com.careerai.app.ui.components.LoadingIndicator
import com.careerai.app.ui.components.Transliteration
import com.careerai.app.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun ProfileScreen(
    viewModel: ProfileViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    var newSkill by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BgDark)
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "ನನ್ನ ಪ್ರೊಫೈಲ್ ಸಂಪಾದಿಸಿ",
            style = MaterialTheme.typography.headlineMedium,
            color = Color.White
        )
        Spacer(modifier = Modifier.height(20.dp))

        if (uiState.isLoadingProfile) {
            LoadingIndicator()
            return@Column
        }

        // Status message
        if (uiState.statusMessage != null) {
            Surface(
                shape = RoundedCornerShape(8.dp),
                color = if (uiState.isSuccess) Secondary.copy(alpha = 0.1f) else Danger.copy(alpha = 0.1f)
            ) {
                Text(
                    text = uiState.statusMessage!!,
                    color = if (uiState.isSuccess) Secondary else Danger,
                    modifier = Modifier.padding(12.dp).fillMaxWidth(),
                    textAlign = TextAlign.Center,
                    style = MaterialTheme.typography.bodyMedium
                )
            }
            Spacer(modifier = Modifier.height(16.dp))
        }

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = BgCard)
        ) {
            Column(modifier = Modifier.padding(20.dp)) {

                // Name field
                Text("ನಿಮ್ಮ ಹೆಸರು", color = TextMuted, style = MaterialTheme.typography.labelLarge)
                Spacer(modifier = Modifier.height(6.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OutlinedTextField(
                        value = uiState.name,
                        onValueChange = { viewModel.updateName(it) },
                        placeholder = { Text("ಹೆಸರು ನಮೂದಿಸಿ", color = TextMuted) },
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(8.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = Primary,
                            unfocusedBorderColor = BorderColor,
                            focusedContainerColor = BgInput,
                            unfocusedContainerColor = BgInput,
                            focusedTextColor = TextMain,
                            unfocusedTextColor = TextMain
                        ),
                        singleLine = true
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Button(
                        onClick = {
                            if (uiState.name.isNotBlank()) {
                                viewModel.updateName(Transliteration.toKannadaName(uiState.name))
                            }
                        },
                        shape = RoundedCornerShape(8.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Saffron),
                        enabled = uiState.name.isNotBlank()
                    ) {
                        Text("ಕನ್ನಡ", fontWeight = FontWeight.Bold)
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Experience
                Text("ಅನುಭವ (ವರ್ಷಗಳಲ್ಲಿ)", color = TextMuted, style = MaterialTheme.typography.labelLarge)
                Spacer(modifier = Modifier.height(6.dp))
                OutlinedTextField(
                    value = uiState.experienceYears.toString(),
                    onValueChange = {
                        val num = it.toIntOrNull() ?: 0
                        viewModel.updateExperience(num)
                    },
                    placeholder = { Text("ಉದಾ: 3", color = TextMuted) },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(8.dp),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Primary,
                        unfocusedBorderColor = BorderColor,
                        focusedContainerColor = BgInput,
                        unfocusedContainerColor = BgInput,
                        focusedTextColor = TextMain,
                        unfocusedTextColor = TextMain
                    ),
                    singleLine = true
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Education
                Text("ಶಿಕ್ಷಣ / ಪದವಿ", color = TextMuted, style = MaterialTheme.typography.labelLarge)
                Spacer(modifier = Modifier.height(6.dp))
                OutlinedTextField(
                    value = uiState.education,
                    onValueChange = { viewModel.updateEducation(it) },
                    placeholder = { Text("ಉದಾ: SSLC, PUC, B.Sc", color = TextMuted) },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(8.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Primary,
                        unfocusedBorderColor = BorderColor,
                        focusedContainerColor = BgInput,
                        unfocusedContainerColor = BgInput,
                        focusedTextColor = TextMain,
                        unfocusedTextColor = TextMain
                    ),
                    singleLine = true
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Skills
                Text("ನಿಮ್ಮ ಕೌಶಲ್ಯಗಳು", color = TextMuted, style = MaterialTheme.typography.labelLarge)
                Spacer(modifier = Modifier.height(6.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OutlinedTextField(
                        value = newSkill,
                        onValueChange = { newSkill = it },
                        placeholder = { Text("ಉದಾ: ಕೃಷಿ, ಡ್ರೈವಿಂಗ್", color = TextMuted) },
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(8.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = Primary,
                            unfocusedBorderColor = BorderColor,
                            focusedContainerColor = BgInput,
                            unfocusedContainerColor = BgInput,
                            focusedTextColor = TextMain,
                            unfocusedTextColor = TextMain
                        ),
                        singleLine = true
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Button(
                        onClick = {
                            if (newSkill.isNotBlank()) {
                                viewModel.addSkill(newSkill.trim())
                                newSkill = ""
                            }
                        },
                        shape = RoundedCornerShape(8.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = BgInput)
                    ) {
                        Text("ಸೇರಿಸಿ")
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    uiState.skills.forEachIndexed { index, skill ->
                        SkillChip(
                            text = skill,
                            isMatched = true,
                            onRemove = { viewModel.removeSkill(index) }
                        )
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))
                Divider(color = BorderColor)
                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "*ಉಳಿಸಿದಾಗ AI ಸ್ವಯಂಚಾಲಿತವಾಗಿ ರೆಸ್ಯೂಮ್ ಸಾರಾಂಶ ರಚಿಸುತ್ತದೆ.",
                    style = MaterialTheme.typography.labelMedium,
                    color = TextMuted
                )
                Spacer(modifier = Modifier.height(12.dp))

                Button(
                    onClick = { viewModel.saveProfile() },
                    modifier = Modifier.fillMaxWidth().height(50.dp),
                    shape = RoundedCornerShape(8.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Primary),
                    enabled = !uiState.isSaving
                ) {
                    if (uiState.isSaving) {
                        CircularProgressIndicator(
                            color = Color.White,
                            modifier = Modifier.size(24.dp),
                            strokeWidth = 2.dp
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("AI ಯೋಚಿಸುತ್ತಿದೆ...")
                    } else {
                        Text(
                            "ಉಳಿಸಿ & ಸಾರಾಂಶ ರಚಿಸಿ",
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
            }
        }
    }
}
