package com.cropguard.ai.presentation.screens.settings

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.cropguard.ai.R
import com.cropguard.ai.presentation.components.SectionLabel
import com.cropguard.ai.presentation.theme.CropGuardColors

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    viewModel: SettingsViewModel = hiltViewModel()
) {
    val largeTextMode by viewModel.largeTextMode.collectAsState()
    val showConfidence by viewModel.showConfidence.collectAsState()
    val currentLanguage by viewModel.currentLanguage.collectAsState()
    var showLanguageDialog by remember { mutableStateOf(false) }
    var showClearDialog by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(stringResource(R.string.settings_title), fontWeight = FontWeight.Bold)
                        Text(stringResource(R.string.settings_subtitle), style = MaterialTheme.typography.labelSmall, color = CropGuardColors.OnBackgroundSecondary)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = CropGuardColors.Surface)
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
        ) {
            SettingsSection(stringResource(R.string.settings_display)) {
                SettingsActionRow(
                    label = "App Language",
                    value = currentLanguage.displayName,
                    onClick = { showLanguageDialog = true }
                )
                SettingsToggleRow(
                    label = stringResource(R.string.settings_large_text),
                    checked = largeTextMode,
                    onCheckedChange = { viewModel.setLargeTextMode(it) }
                )
                SettingsToggleRow(
                    label = stringResource(R.string.settings_show_confidence),
                    checked = showConfidence,
                    onCheckedChange = { viewModel.setShowConfidence(it) }
                )
            }

            SettingsSection(stringResource(R.string.settings_model_data)) {
                SettingsInfoRow(
                    label = stringResource(R.string.settings_model_version),
                    value = stringResource(R.string.settings_model_value),
                    badge = stringResource(R.string.settings_model_status),
                    actionLabel = "Check for Updates",
                    onActionClick = { viewModel.checkForModelUpdates() }
                )
                SettingsInfoRow(
                    label = stringResource(R.string.settings_supported_crops),
                    value = stringResource(R.string.settings_crops_value)
                )
                SettingsActionRow(
                    label = stringResource(R.string.settings_clear_history),
                    color = CropGuardColors.DiseaseRed,
                    onClick = { showClearDialog = true }
                )
            }

            SettingsSection(stringResource(R.string.settings_about)) {
                SettingsInfoRow(
                    label = stringResource(R.string.settings_about_app),
                    value = stringResource(R.string.settings_about_value)
                )
                SettingsInfoRow(
                    label = "Disclaimer",
                    value = stringResource(R.string.settings_disclaimer)
                )
            }

            Spacer(Modifier.height(32.dp))
        }
    }

    if (showLanguageDialog) {
        AlertDialog(
            onDismissRequest = { showLanguageDialog = false },
            title = { Text("Select Language") },
            text = {
                Column {
                    com.cropguard.ai.util.LanguageManager.Language.values().forEach { language ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    viewModel.setLanguage(language)
                                    showLanguageDialog = false
                                }
                                .padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            RadioButton(
                                selected = language == currentLanguage,
                                onClick = {
                                    viewModel.setLanguage(language)
                                    showLanguageDialog = false
                                }
                            )
                            Spacer(Modifier.width(8.dp))
                            Text(language.displayName)
                        }
                    }
                }
            },
            confirmButton = {}
        )
    }

    if (showClearDialog) {
        AlertDialog(
            onDismissRequest = { showClearDialog = false },
            title = { Text(stringResource(R.string.settings_clear_confirm_title)) },
            text = { Text(stringResource(R.string.settings_clear_confirm_body)) },
            confirmButton = {
                TextButton(onClick = {
                    viewModel.clearHistory()
                    showClearDialog = false
                }) {
                    Text(stringResource(R.string.settings_clear_confirm_yes), color = CropGuardColors.DiseaseRed)
                }
            },
            dismissButton = {
                TextButton(onClick = { showClearDialog = false }) {
                    Text(stringResource(R.string.settings_clear_confirm_no))
                }
            }
        )
    }
}

@Composable
fun SettingsSection(title: String, content: @Composable ColumnScope.() -> Unit) {
    Column(modifier = Modifier.padding(top = 24.dp)) {
        SectionLabel(title, modifier = Modifier.padding(horizontal = 16.dp))
        Spacer(Modifier.height(8.dp))
        Column(content = content)
    }
}

@Composable
fun SettingsToggleRow(label: String, checked: Boolean, onCheckedChange: (Boolean) -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onCheckedChange(!checked) }
            .padding(16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(label, style = MaterialTheme.typography.bodyLarge)
        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange,
            colors = SwitchDefaults.colors(checkedThumbColor = CropGuardColors.Primary, checkedTrackColor = CropGuardColors.HealthyBg)
        )
    }
    Divider(color = CropGuardColors.Divider, thickness = 0.5.dp, modifier = Modifier.padding(horizontal = 16.dp))
}

// ... updating helper rows ...

@Composable
fun SettingsInfoRow(
    label: String, 
    value: String, 
    badge: String? = null,
    actionLabel: String? = null,
    onActionClick: (() -> Unit)? = null
) {
    Column(
        modifier = Modifier.fillMaxWidth().padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(label, style = MaterialTheme.typography.bodyLarge)
                if (badge != null) {
                    Spacer(Modifier.width(8.dp))
                    Box(
                        modifier = Modifier
                            .background(CropGuardColors.HealthyBg, RoundedCornerShape(4.dp))
                            .padding(horizontal = 4.dp, vertical = 2.dp)
                    ) {
                        Text(badge, style = MaterialTheme.typography.labelSmall, color = CropGuardColors.HealthyBadgeText)
                    }
                }
            }
            if (actionLabel != null && onActionClick != null) {
                TextButton(onClick = onActionClick) {
                    Text(actionLabel, style = MaterialTheme.typography.labelLarge, color = CropGuardColors.Primary)
                }
            }
        }
        Text(value, style = MaterialTheme.typography.bodyMedium, color = CropGuardColors.OnBackgroundSecondary)
    }
    Divider(color = CropGuardColors.Divider, thickness = 0.5.dp, modifier = Modifier.padding(horizontal = 16.dp))
}

@Composable
fun SettingsActionRow(
    label: String, 
    value: String? = null,
    color: Color = CropGuardColors.OnBackground, 
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column {
            Text(label, style = MaterialTheme.typography.bodyLarge, color = color)
            if (value != null) {
                Text(value, style = MaterialTheme.typography.bodyMedium, color = CropGuardColors.OnBackgroundSecondary)
            }
        }
        Icon(Icons.Default.ChevronRight, contentDescription = null, tint = CropGuardColors.OnBackgroundSecondary)
    }
    Divider(color = CropGuardColors.Divider, thickness = 0.5.dp, modifier = Modifier.padding(horizontal = 16.dp))
}
