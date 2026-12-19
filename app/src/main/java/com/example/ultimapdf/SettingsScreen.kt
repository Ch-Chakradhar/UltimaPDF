package com.example.ultimapdf

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.rememberSliderState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.math.roundToInt

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    currentMode: PdfViewMode,
    onModeSelected: (PdfViewMode) -> Unit,
    currentAppTheme: AppTheme,
    onAppThemeSelected: (AppTheme) -> Unit,
    currentPageGap: Int,
    onPageGapChanged: (Int) -> Unit,
    isOcrEnabled: Boolean,
    onOcrToggled: (Boolean) -> Unit,
    onBack: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Settings") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .selectableGroup()
        ) {
            SettingsSection(title = "App Theme") {
                AppTheme.entries.forEach { theme ->
                    ListItem(
                        leadingContent = {
                            RadioButton(
                                selected = (theme == currentAppTheme),
                                onClick = null
                            )
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .selectable(
                                selected = (theme == currentAppTheme),
                                onClick = { onAppThemeSelected(theme) },
                                role = Role.RadioButton
                            )
                    ) {
                        Text(theme.label)
                    }
                }
            }

            HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))

            SettingsSection(title = "PDF View Mode") {
                PdfViewMode.entries.forEach { mode ->
                    ListItem(
                        leadingContent = {
                            RadioButton(
                                selected = (mode == currentMode),
                                onClick = null
                            )
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .selectable(
                                selected = (mode == currentMode),
                                onClick = { onModeSelected(mode) },
                                role = Role.RadioButton
                            )
                    ) {
                        Text(mode.label)
                    }
                }
            }
            
            HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))

            SettingsSection(title = "Page Layout") {
                val sliderState = rememberSliderState(
                    value = currentPageGap.toFloat(),
                    steps = 19,
                    trackRange = 0f..20f
                )

                LaunchedEffect(currentPageGap) {
                    if (!sliderState.isDragging && sliderState.value != currentPageGap.toFloat()) {
                        sliderState.value = currentPageGap.toFloat()
                    }
                }

                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "Page Gap: ${currentPageGap}dp",
                        style = MaterialTheme.typography.bodyLarge
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Slider(
                        state = sliderState,
                        onValueChange = { newValue ->
                            sliderState.value = newValue
                            onPageGapChanged(newValue.roundToInt())
                        }
                    )
                }
            }

            HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))

            SettingsSection(title = "Experimental Features") {
                ListItem(
                    supportingContent = { Text("Enable text recognition for scanned PDF documents") },
                    trailingContent = {
                        Switch(
                            checked = isOcrEnabled,
                            onCheckedChange = null
                        )
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .toggleable(
                            value = isOcrEnabled,
                            onValueChange = onOcrToggled,
                            role = Role.Switch
                        )
                ) {
                    Text("Experimental OCR Support")
                }
            }

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Made with ❤️ by Ch.Chakradhar",
                    style = MaterialTheme.typography.bodyMedium.copy(
                        fontWeight = FontWeight.Medium,
                        letterSpacing = 0.5.sp,
                        color = MaterialTheme.colorScheme.secondary
                    )
                )
            }
        }
    }
}

@Composable
fun SettingsSection(title: String, content: @Composable () -> Unit) {
    Column {
        Text(
            text = title,
            style = MaterialTheme.typography.titleSmall,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(start = 16.dp, top = 16.dp, bottom = 8.dp)
        )
        content()
    }
}
