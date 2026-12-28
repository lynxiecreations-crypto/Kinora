package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.outlined.AccessibilityNew
import androidx.compose.material.icons.outlined.CheckCircleOutline
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.data.KinoraDemoData
import com.example.model.KinoraUiState
import com.example.ui.components.DemoModeBanner
import com.example.ui.components.KinoraBrandLockup
import com.example.ui.components.SafetyNoticeCard
import com.example.ui.components.kinoraSunlitBackdrop
import com.example.ui.theme.BotanicalGreenSoft
import com.example.ui.theme.ForestInk

@Composable
fun AboutScreen(
    uiState: KinoraUiState,
    onBack: () -> Unit,
    onToggleReducedMotion: () -> Unit,
    onOpenCrisis: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .kinoraSunlitBackdrop(),
        contentAlignment = Alignment.TopCenter,
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 760.dp),
            contentPadding = PaddingValues(horizontal = 20.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("about_back_button")) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Outlined.ArrowBack,
                            contentDescription = "Back",
                        )
                    }
                    Text(
                        text = "Philosophy & Safety",
                        style = MaterialTheme.typography.headlineMedium,
                    )
                }
            }

            item {
                Surface(
                    shape = RoundedCornerShape(26.dp),
                    color = BotanicalGreenSoft,
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        KinoraBrandLockup(textColor = ForestInk)
                        Text(
                            text = "KINORA interrupts negative content loops by making supportive, constructive interactions easier to discover.",
                            style = MaterialTheme.typography.bodyLarge,
                            color = ForestInk,
                        )
                        Text(
                            text = "We never pretend positivity cures mental-health conditions or that difficult feelings must be erased. Validation, choice, and healthy boundaries come first.",
                            style = MaterialTheme.typography.bodySmall,
                            color = ForestInk.copy(alpha = 0.85f),
                        )
                    }
                }
            }

            item { DemoModeBanner() }

            // Reduced motion accessibility control
            item {
                Surface(
                    shape = RoundedCornerShape(22.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Row(
                        modifier = Modifier.padding(18.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(14.dp),
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.AccessibilityNew,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                        )
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Reduced motion",
                                style = MaterialTheme.typography.titleMedium,
                            )
                            Text(
                                text = "Pauses hero tilt, drifting petals, and garden ambient animation.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                        Switch(
                            checked = uiState.reducedMotion,
                            onCheckedChange = { onToggleReducedMotion() },
                            modifier = Modifier.testTag("reduced_motion_switch"),
                        )
                    }
                }
            }

            item {
                Text(
                    text = "Six product principles",
                    style = MaterialTheme.typography.headlineSmall,
                )
            }

            items(KinoraDemoData.brandPrinciples) { (title, body) ->
                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalAlignment = Alignment.Top,
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.CheckCircleOutline,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                        )
                        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text(title, style = MaterialTheme.typography.titleSmall)
                            Text(
                                body,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                    }
                }
            }

            item {
                SafetyNoticeCard(onOpenCrisisResources = onOpenCrisis)
            }

            item {
                Spacer(Modifier.height(12.dp))
                Text(
                    text = "Simulated showcase boundary: Live messaging, partner vouchers, human moderation, and encrypted backend storage are intentionally mocked locally for this concept preview.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
    }
}
