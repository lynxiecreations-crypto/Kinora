package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.CardGiftcard
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.Eco
import androidx.compose.material.icons.outlined.ExpandLess
import androidx.compose.material.icons.outlined.ExpandMore
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.VerifiedUser
import androidx.compose.material.icons.outlined.VolunteerActivism
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.model.GoodDeed
import com.example.model.KinoraDestination
import com.example.model.KinoraUiState
import com.example.model.RewardCategory
import com.example.model.RewardItem
import com.example.ui.components.DemoModeBanner
import com.example.ui.components.kinoraSunlitBackdrop
import com.example.ui.theme.BotanicalGreen
import com.example.ui.theme.BotanicalGreenSoft
import com.example.ui.theme.ForestInk
import com.example.ui.theme.Marigold
import com.example.ui.theme.MarigoldSoft
import com.example.ui.theme.MarigoldWhisper
import com.example.ui.theme.MeadowGreen
import com.example.ui.theme.SuccessPine

@Composable
fun DeedsRewardsScreen(
    uiState: KinoraUiState,
    onCompleteDeed: (String) -> Unit,
    onSelectRewardCategory: (RewardCategory) -> Unit,
    onRedeemReward: (RewardItem) -> Unit,
    onNavigate: (KinoraDestination) -> Unit,
    modifier: Modifier = Modifier,
) {
    var selectedTab by remember { mutableIntStateOf(0) } // 0 = Good Deeds, 1 = Rewards
    var showRules by remember { mutableStateOf(false) }
    var pendingRedeem by remember { mutableStateOf<RewardItem?>(null) }

    val filteredRewards = remember(uiState.rewards, uiState.selectedRewardCategory) {
        if (uiState.selectedRewardCategory == RewardCategory.ALL) {
            uiState.rewards
        } else {
            uiState.rewards.filter { it.category == uiState.selectedRewardCategory }
        }
    }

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
            contentPadding = PaddingValues(horizontal = 20.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            item {
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = "Good Deeds & Rewards",
                        style = MaterialTheme.typography.displaySmall,
                    )
                    Text(
                        text = "Small acts. Big impact. Points stay illustrative in demo mode.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }

            item { DemoModeBanner() }

            // GP Balance Hero Card
            item {
                val capProgress = (uiState.dailyPointsEarned.toFloat() / uiState.dailyPointsCap.toFloat()).coerceIn(0f, 1f)
                Surface(
                    shape = RoundedCornerShape(28.dp),
                    color = MarigoldSoft,
                    border = BorderStroke(1.dp, Marigold.copy(alpha = 0.55f)),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Column(
                        modifier = Modifier
                            .background(
                                androidx.compose.ui.graphics.Brush.linearGradient(
                                    listOf(MarigoldWhisper, MarigoldSoft)
                                )
                            )
                            .padding(22.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Column {
                                Text(
                                    text = "Good Points Balance (Demo)",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = ForestInk.copy(alpha = 0.8f),
                                )
                                Text(
                                    text = "${uiState.goodPointsBalance} GP",
                                    style = MaterialTheme.typography.displayMedium,
                                    color = ForestInk,
                                )
                            }
                            OutlinedButton(
                                onClick = { onNavigate(KinoraDestination.GARDEN) },
                                border = BorderStroke(1.dp, ForestInk.copy(alpha = 0.25f)),
                                shape = CircleShape,
                                modifier = Modifier.testTag("deeds_open_garden_button"),
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.Eco,
                                    contentDescription = null,
                                    tint = MeadowGreen,
                                    modifier = Modifier.size(18.dp),
                                )
                                Spacer(Modifier.width(6.dp))
                                Text("Garden", color = ForestInk)
                            }
                        }

                        LinearProgressIndicator(
                            progress = { capProgress },
                            color = MeadowGreen,
                            trackColor = ForestInk.copy(alpha = 0.12f),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(10.dp)
                                .clip(CircleShape),
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                        ) {
                            Text(
                                text = "Today: ${uiState.dailyPointsEarned} / ${uiState.dailyPointsCap} GP daily cap",
                                style = MaterialTheme.typography.labelSmall,
                                color = ForestInk.copy(alpha = 0.85f),
                            )
                            Text(
                                text = "${uiState.deeds.count { it.isCompleted }}/${uiState.deeds.size} deeds",
                                style = MaterialTheme.typography.labelSmall,
                                color = ForestInk.copy(alpha = 0.85f),
                            )
                        }
                    }
                }
            }

            // Reward integrity rules accordion
            item {
                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(20.dp))
                        .clickable { showRules = !showRules },
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.VerifiedUser,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(20.dp),
                                )
                                Text(
                                    text = "Reward integrity rules",
                                    style = MaterialTheme.typography.titleSmall,
                                )
                            }
                            Icon(
                                imageVector = if (showRules) Icons.Outlined.ExpandLess else Icons.Outlined.ExpandMore,
                                contentDescription = if (showRules) "Collapse rules" else "Expand rules",
                            )
                        }
                        if (showRules) {
                            Spacer(Modifier.height(8.dp))
                            Text(
                                text = "• Values shown (+5, +10, +15 GP) are illustrative prototype values.\n" +
                                    "• Points are never awarded solely for 5-star ratings or pressuring someone to keep chatting.\n" +
                                    "• Daily caps and review checks help prevent gaming.\n" +
                                    "• Points never determine a person's worth or status.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                    }
                }
            }

            // Section Toggle Chips
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    FilterChip(
                        selected = selectedTab == 0,
                        onClick = { selectedTab = 0 },
                        leadingIcon = {
                            Icon(Icons.Outlined.VolunteerActivism, contentDescription = null, modifier = Modifier.size(18.dp))
                        },
                        label = { Text("Good Deeds") },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = BotanicalGreenSoft,
                            selectedLabelColor = ForestInk,
                        ),
                        modifier = Modifier.testTag("tab_good_deeds"),
                    )
                    FilterChip(
                        selected = selectedTab == 1,
                        onClick = { selectedTab = 1 },
                        leadingIcon = {
                            Icon(Icons.Outlined.CardGiftcard, contentDescription = null, modifier = Modifier.size(18.dp))
                        },
                        label = { Text("Rewards") },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = MarigoldSoft,
                            selectedLabelColor = ForestInk,
                        ),
                        modifier = Modifier.testTag("tab_rewards"),
                    )
                }
            }

            if (selectedTab == 0) {
                items(uiState.deeds, key = { it.id }) { deed ->
                    GoodDeedCard(
                        deed = deed,
                        onComplete = { onCompleteDeed(deed.id) },
                    )
                }
            } else {
                item {
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(RewardCategory.entries) { category ->
                            val active = uiState.selectedRewardCategory == category
                            FilterChip(
                                selected = active,
                                onClick = { onSelectRewardCategory(category) },
                                label = { Text(category.label) },
                                modifier = Modifier.testTag("reward_filter_${category.name.lowercase()}"),
                            )
                        }
                    }
                }
                items(filteredRewards, key = { it.id }) { reward ->
                    RewardCard(
                        reward = reward,
                        canAfford = uiState.goodPointsBalance >= reward.costPoints,
                        onRedeemClick = { pendingRedeem = reward },
                    )
                }
            }
        }
    }

    pendingRedeem?.let { reward ->
        AlertDialog(
            onDismissRequest = { pendingRedeem = null },
            icon = {
                Icon(
                    imageVector = Icons.Outlined.Info,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                )
            },
            title = { Text("Simulated redemption") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = "Redeem '${reward.title}' for ${reward.costPoints} demo GP?",
                        style = MaterialTheme.typography.bodyLarge,
                    )
                    Text(
                        text = "No real voucher or partner code will be issued. This confirmation previews the flow using simulated points.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        onRedeemReward(reward)
                        pendingRedeem = null
                    },
                    modifier = Modifier.testTag("confirm_redeem_button"),
                ) {
                    Text("Confirm demo redeem")
                }
            },
            dismissButton = {
                TextButton(onClick = { pendingRedeem = null }) {
                    Text("Cancel")
                }
            },
        )
    }
}

@Composable
private fun GoodDeedCard(
    deed: GoodDeed,
    onComplete: () -> Unit,
) {
    Surface(
        shape = RoundedCornerShape(24.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, if (deed.isCompleted) BotanicalGreen else MaterialTheme.colorScheme.outline),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("deed_card_${deed.id}"),
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Surface(
                    shape = CircleShape,
                    color = deed.softContainer,
                ) {
                    Text(
                        text = deed.categoryLabel,
                        style = MaterialTheme.typography.labelMedium,
                        color = ForestInk,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                    )
                }
                Text(
                    text = "+${deed.points} GP",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = SuccessPine,
                )
            }
            Text(
                text = deed.title,
                style = MaterialTheme.typography.titleMedium,
            )
            Text(
                text = deed.description,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = "Blooms: ${deed.plantName}",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.primary,
                )
                if (deed.isCompleted) {
                    Surface(
                        shape = CircleShape,
                        color = BotanicalGreenSoft,
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.CheckCircle,
                                contentDescription = null,
                                tint = SuccessPine,
                                modifier = Modifier.size(16.dp),
                            )
                            Text(
                                text = "Completed",
                                style = MaterialTheme.typography.labelMedium,
                                color = ForestInk,
                            )
                        }
                    }
                } else {
                    Button(
                        onClick = onComplete,
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary),
                        modifier = Modifier.testTag("complete_deed_${deed.id}"),
                    ) {
                        Text("Complete (demo)")
                    }
                }
            }
        }
    }
}

@Composable
private fun RewardCard(
    reward: RewardItem,
    canAfford: Boolean,
    onRedeemClick: () -> Unit,
) {
    Surface(
        shape = RoundedCornerShape(24.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("reward_card_${reward.id}"),
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Surface(
                    shape = CircleShape,
                    color = reward.accent.copy(alpha = 0.25f),
                ) {
                    Text(
                        text = reward.category.label,
                        style = MaterialTheme.typography.labelMedium,
                        color = ForestInk,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                    )
                }
                Text(
                    text = "${reward.costPoints} GP",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface,
                )
            }
            Text(text = reward.title, style = MaterialTheme.typography.titleMedium)
            Text(
                text = reward.partnerLabel,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.primary,
            )
            Text(
                text = reward.description,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End,
            ) {
                if (reward.isRedeemed) {
                    Surface(
                        shape = CircleShape,
                        color = BotanicalGreenSoft,
                    ) {
                        Text(
                            text = "Simulated redemption logged ✓",
                            style = MaterialTheme.typography.labelMedium,
                            color = ForestInk,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp),
                        )
                    }
                } else {
                    Button(
                        onClick = onRedeemClick,
                        enabled = canAfford,
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier.testTag("redeem_reward_${reward.id}"),
                    ) {
                        Text(if (canAfford) "Redeem (demo)" else "Need more GP")
                    }
                }
            }
        }
    }
}
