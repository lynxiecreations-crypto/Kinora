package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Bolt
import androidx.compose.material.icons.outlined.BrightnessAuto
import androidx.compose.material.icons.outlined.Check
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.CloudQueue
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.HelpOutline
import androidx.compose.material.icons.outlined.PsychologyAlt
import androidx.compose.material.icons.outlined.SentimentDissatisfied
import androidx.compose.material.icons.outlined.SentimentSatisfied
import androidx.compose.material.icons.outlined.WbSunny
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.model.MoodOption
import com.example.model.SupportChoice
import com.example.ui.theme.ForestInk

private fun moodIcon(mood: MoodOption): ImageVector = when (mood) {
    MoodOption.SAD -> Icons.Outlined.SentimentDissatisfied
    MoodOption.ANGRY -> Icons.Outlined.Bolt
    MoodOption.CONFUSED -> Icons.Outlined.PsychologyAlt
    MoodOption.STRESSED -> Icons.Outlined.CloudQueue
    MoodOption.LONELY -> Icons.Outlined.FavoriteBorder
    MoodOption.HAPPY -> Icons.Outlined.SentimentSatisfied
    MoodOption.HOPEFUL -> Icons.Outlined.WbSunny
    MoodOption.NOT_SURE -> Icons.Outlined.HelpOutline
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun MoodSpaceSheet(
    selectedMood: MoodOption?,
    intensity: Float,
    supportChoice: SupportChoice?,
    onSelectMood: (MoodOption?) -> Unit,
    onChangeIntensity: (Float) -> Unit,
    onSelectSupportChoice: (SupportChoice?) -> Unit,
    onSkip: () -> Unit,
    onContinue: () -> Unit,
    onOpenCrisis: () -> Unit,
    onDismiss: () -> Unit,
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = MaterialTheme.colorScheme.background,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp)
                .padding(bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "What's going on inside?",
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onBackground,
                    )
                    Text(
                        text = "Choose what feels closest. You can skip this.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
                IconButton(onClick = onDismiss) {
                    Icon(
                        imageVector = Icons.Outlined.Close,
                        contentDescription = "Close Mood Space",
                    )
                }
            }

            // Voluntary Mood Tiles
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                MoodOption.entries.chunked(2).forEach { pair ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        pair.forEach { mood ->
                            val isSelected = selectedMood == mood
                            Surface(
                                shape = RoundedCornerShape(18.dp),
                                color = if (isSelected) mood.softContainer else MaterialTheme.colorScheme.surface,
                                border = BorderStroke(
                                    width = if (isSelected) 2.dp else 1.dp,
                                    color = if (isSelected) ForestInk else MaterialTheme.colorScheme.outline,
                                ),
                                modifier = Modifier
                                    .weight(1f)
                                    .clip(RoundedCornerShape(18.dp))
                                    .clickable {
                                        onSelectMood(if (isSelected) null else mood)
                                    }
                                    .testTag("mood_tile_${mood.name.lowercase()}"),
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = 12.dp, vertical = 14.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    ) {
                                        Box(
                                            modifier = Modifier
                                                .size(30.dp)
                                                .clip(CircleShape)
                                                .background(mood.accent.copy(alpha = 0.35f)),
                                            contentAlignment = Alignment.Center,
                                        ) {
                                            Icon(
                                                imageVector = moodIcon(mood),
                                                contentDescription = null,
                                                tint = ForestInk,
                                                modifier = Modifier.size(18.dp),
                                            )
                                        }
                                        Text(
                                            text = mood.label,
                                            style = MaterialTheme.typography.titleSmall,
                                            color = if (isSelected) ForestInk else MaterialTheme.colorScheme.onSurface,
                                        )
                                    }
                                    if (isSelected) {
                                        Icon(
                                            imageVector = Icons.Outlined.Check,
                                            contentDescription = "Selected",
                                            tint = ForestInk,
                                            modifier = Modifier.size(18.dp),
                                        )
                                    }
                                }
                            }
                        }
                        if (pair.size == 1) {
                            Spacer(Modifier.weight(1f))
                        }
                    }
                }
            }

            // Explanation banner when selected
            if (selectedMood != null) {
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = selectedMood.softContainer.copy(alpha = 0.7f),
                    border = BorderStroke(1.dp, selectedMood.accent.copy(alpha = 0.6f)),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp),
                    ) {
                        Text(
                            text = "User-selected: '${selectedMood.label}' (not a diagnosis)",
                            style = MaterialTheme.typography.labelLarge,
                            color = ForestInk,
                        )
                        Text(
                            text = selectedMood.explanation,
                            style = MaterialTheme.typography.bodySmall,
                            color = ForestInk,
                        )
                    }
                }
            }

            // Optional intensity slider
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                val intensityWord = when {
                    intensity < 0.34f -> "Gentle"
                    intensity < 0.67f -> "Noticeable"
                    else -> "Heavy"
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    Text(
                        text = "How strong does it feel? (optional)",
                        style = MaterialTheme.typography.labelLarge,
                    )
                    Text(
                        text = intensityWord,
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
                Slider(
                    value = intensity,
                    onValueChange = onChangeIntensity,
                    modifier = Modifier.testTag("mood_intensity_slider"),
                )
            }

            // Optional next-step choice
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = "Would you like something to read, someone to listen, or a quiet moment?",
                    style = MaterialTheme.typography.labelLarge,
                )
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    SupportChoice.entries.forEach { choice ->
                        val selected = supportChoice == choice
                        FilterChip(
                            selected = selected,
                            onClick = { onSelectSupportChoice(if (selected) null else choice) },
                            label = { Text(choice.label) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                                selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer,
                            ),
                            modifier = Modifier.testTag("support_choice_${choice.name.lowercase()}"),
                        )
                    }
                }
            }

            // Actions
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                OutlinedButton(
                    onClick = onSkip,
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .weight(1f)
                        .testTag("mood_skip_button"),
                ) {
                    Text("Skip for now")
                }
                Button(
                    onClick = onContinue,
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .weight(1.3f)
                        .testTag("mood_continue_button"),
                ) {
                    Text(
                        when (supportChoice) {
                            SupportChoice.TALK -> "Open Community"
                            SupportChoice.PAUSE -> "Open Garden"
                            else -> "Update Good Feed"
                        }
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                if (selectedMood != null) {
                    TextButton(onClick = { onSelectMood(null) }) {
                        Text("Clear selection")
                    }
                } else {
                    Spacer(Modifier.height(1.dp))
                }
                TextButton(
                    onClick = {
                        onDismiss()
                        onOpenCrisis()
                    },
                    modifier = Modifier.testTag("mood_crisis_link"),
                ) {
                    Icon(
                        imageVector = Icons.Outlined.BrightnessAuto,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp),
                    )
                    Spacer(Modifier.size(6.dp))
                    Text("Need urgent support?")
                }
            }
        }
    }
}
