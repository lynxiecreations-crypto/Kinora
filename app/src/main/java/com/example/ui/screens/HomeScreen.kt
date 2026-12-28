package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.CardGiftcard
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.Eco
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.Flag
import androidx.compose.material.icons.outlined.Forum
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.Mood
import androidx.compose.material.icons.outlined.MoreVert
import androidx.compose.material.icons.outlined.Refresh
import androidx.compose.material.icons.outlined.Share
import androidx.compose.material.icons.outlined.Spa
import androidx.compose.material.icons.outlined.VolunteerActivism
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.model.FeedItem
import com.example.model.KinoraDestination
import com.example.model.KinoraUiState
import com.example.model.MoodOption
import com.example.ui.components.DemoModeBanner
import com.example.ui.components.KinoraBrandLockup
import com.example.ui.components.KinoraRasterImage
import com.example.ui.components.kinoraSunlitBackdrop
import com.example.ui.theme.BotanicalGreenSoft
import com.example.ui.theme.Coral
import com.example.ui.theme.ForestInk
import com.example.ui.theme.MarigoldSoft
import com.example.ui.theme.SuccessPine

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun HomeScreen(
    uiState: KinoraUiState,
    feedItems: List<FeedItem>,
    onOpenMoodSpace: () -> Unit,
    onQuickSelectMood: (MoodOption?) -> Unit,
    onToggleAppreciate: (String) -> Unit,
    onToggleSave: (String) -> Unit,
    onToggleHelpful: (String) -> Unit,
    onShareNote: (String) -> Unit,
    onReport: (String) -> Unit,
    onShowDifferent: () -> Unit,
    onResetFeed: () -> Unit,
    onNavigate: (KinoraDestination) -> Unit,
    modifier: Modifier = Modifier,
) {
    val unlockedCount = uiState.gardenMilestones.count { it.unlocked && !it.isCommunityOnly }

    BoxWithConstraints(
        modifier = modifier
            .fillMaxSize()
            .kinoraSunlitBackdrop(),
    ) {
        val isWide = maxWidth >= 840.dp

        Row(modifier = Modifier.fillMaxSize()) {
            LazyColumn(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxSize(),
                contentPadding = PaddingValues(horizontal = 20.dp, vertical = 14.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
            ) {
                // Header
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        KinoraBrandLockup(logoSize = 24.dp)
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Surface(
                                shape = CircleShape,
                                color = MarigoldSoft,
                                modifier = Modifier
                                    .clip(CircleShape)
                                    .clickable { onNavigate(KinoraDestination.DEEDS) }
                                    .testTag("home_gp_chip"),
                            ) {
                                Text(
                                    text = "${uiState.goodPointsBalance} GP",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = ForestInk,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                                )
                            }
                            IconButton(
                                onClick = { onNavigate(KinoraDestination.ABOUT) },
                                modifier = Modifier.testTag("home_about_button"),
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.Info,
                                    contentDescription = "About and safety principles",
                                )
                            }
                        }
                    }
                }

                // Greeting
                item {
                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(
                            text = "Good evening.",
                            style = MaterialTheme.typography.displaySmall,
                            color = MaterialTheme.colorScheme.onBackground,
                        )
                        Text(
                            text = "You're not alone here.",
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }

                item { DemoModeBanner() }

                // Calm Mood Check-in card
                item {
                    Surface(
                        shape = RoundedCornerShape(24.dp),
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Column(
                            modifier = Modifier.padding(18.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp),
                        ) {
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
                                        imageVector = Icons.Outlined.Mood,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.primary,
                                    )
                                    Text(
                                        text = "How are you feeling today?",
                                        style = MaterialTheme.typography.titleMedium,
                                    )
                                }
                                TextButton(
                                    onClick = onOpenMoodSpace,
                                    modifier = Modifier.testTag("open_mood_space_button"),
                                ) {
                                    Text("Mood Space")
                                }
                            }

                            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                items(MoodOption.entries) { mood ->
                                    val selected = uiState.selectedMood == mood
                                    FilterChip(
                                        selected = selected,
                                        onClick = { onQuickSelectMood(if (selected) null else mood) },
                                        label = { Text(mood.label) },
                                        colors = FilterChipDefaults.filterChipColors(
                                            selectedContainerColor = mood.softContainer,
                                            selectedLabelColor = ForestInk,
                                        ),
                                        modifier = Modifier.testTag("home_mood_chip_${mood.name.lowercase()}"),
                                    )
                                }
                            }

                            if (uiState.selectedMood != null) {
                                Surface(
                                    shape = RoundedCornerShape(14.dp),
                                    color = uiState.selectedMood.softContainer.copy(alpha = 0.7f),
                                    modifier = Modifier.fillMaxWidth(),
                                ) {
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(horizontal = 12.dp, vertical = 10.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                    ) {
                                        Column(modifier = Modifier.weight(1f)) {
                                            Text(
                                                text = "Because you chose '${uiState.selectedMood.label}'",
                                                style = MaterialTheme.typography.labelLarge,
                                                color = ForestInk,
                                            )
                                            Text(
                                                text = "${uiState.selectedMood.explanation} (User-selected, not a diagnosis.)",
                                                style = MaterialTheme.typography.bodySmall,
                                                color = ForestInk.copy(alpha = 0.85f),
                                            )
                                        }
                                        TextButton(onClick = onResetFeed) {
                                            Text("Reset")
                                        }
                                    }
                                }
                            } else {
                                Text(
                                    text = "Optional — skip anytime or tap Mood Space for a quieter check-in.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                            }
                        }
                    }
                }

                // Compact summary cards when single-column
                if (!isWide) {
                    item {
                        RightRailSummaryCards(
                            pointsBalance = uiState.goodPointsBalance,
                            unlockedBlooms = unlockedCount,
                            recentActivities = uiState.recentActivities,
                            onNavigate = onNavigate,
                            compact = true,
                        )
                    }
                }

                // Feed section header
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Column {
                            Text(
                                text = "The Good Feed",
                                style = MaterialTheme.typography.headlineMedium,
                            )
                            Text(
                                text = "No outrage hooks, no public dislike counts.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                        if (uiState.selectedMood != null) {
                            TextButton(onClick = onResetFeed) {
                                Text("Reset feed")
                            }
                        }
                    }
                }

                // Feed cards (show curated batch of 6 so it never feels like infinite doomscroll)
                items(feedItems.take(6), key = { it.id }) { item ->
                    FeedCard(
                        item = item,
                        onAppreciate = { onToggleAppreciate(item.id) },
                        onSave = { onToggleSave(item.id) },
                        onHelpful = { onToggleHelpful(item.id) },
                        onShare = { onShareNote(item.title) },
                        onReport = { onReport(item.title) },
                    )
                }

                // Show something different
                item {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        OutlinedButton(
                            onClick = onShowDifferent,
                            shape = RoundedCornerShape(18.dp),
                            contentPadding = PaddingValues(horizontal = 22.dp, vertical = 12.dp),
                            modifier = Modifier.testTag("feed_show_different_button"),
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.Refresh,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp),
                            )
                            Spacer(Modifier.width(8.dp))
                            Text("Show me something different")
                        }
                        Text(
                            text = "Take a pause whenever you feel ready.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
            }

            // Right rail for wide tablet / desktop layouts
            if (isWide) {
                Column(
                    modifier = Modifier
                        .width(320.dp)
                        .padding(top = 18.dp, end = 20.dp, bottom = 20.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                ) {
                    RightRailSummaryCards(
                        pointsBalance = uiState.goodPointsBalance,
                        unlockedBlooms = unlockedCount,
                        recentActivities = uiState.recentActivities,
                        onNavigate = onNavigate,
                        compact = false,
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun FeedCard(
    item: FeedItem,
    onAppreciate: () -> Unit,
    onSave: () -> Unit,
    onHelpful: () -> Unit,
    onShare: () -> Unit,
    onReport: () -> Unit,
) {
    var menuExpanded by remember { mutableStateOf(false) }
    val count = item.baseAppreciations + if (item.isAppreciated) 1 else 0

    Surface(
        shape = RoundedCornerShape(24.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("feed_card_${item.id}"),
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Surface(
                    shape = CircleShape,
                    color = item.category.softContainer,
                ) {
                    Text(
                        text = item.category.label,
                        style = MaterialTheme.typography.labelMedium,
                        color = ForestInk,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp),
                    )
                }
                Box {
                    IconButton(onClick = { menuExpanded = true }) {
                        Icon(
                            imageVector = Icons.Outlined.MoreVert,
                            contentDescription = "More options for ${item.title}",
                        )
                    }
                    DropdownMenu(
                        expanded = menuExpanded,
                        onDismissRequest = { menuExpanded = false },
                    ) {
                        DropdownMenuItem(
                            text = { Text("Report content (demo)") },
                            leadingIcon = {
                                Icon(Icons.Outlined.Flag, contentDescription = null)
                            },
                            onClick = {
                                menuExpanded = false
                                onReport()
                            },
                        )
                    }
                }
            }

            if (item.hasImage) {
                val res = if (item.imageKey == "community_circle") {
                    R.drawable.img_community_circle
                } else {
                    R.drawable.img_feed_calm
                }
                val desc = if (item.imageKey == "community_circle") {
                    stringResource(R.string.community_circle_image_description)
                } else {
                    stringResource(R.string.feed_calm_image_description)
                }
                KinoraRasterImage(
                    drawableRes = res,
                    contentDescription = desc,
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(4f / 3f)
                        .clip(RoundedCornerShape(18.dp)),
                )
            }

            Text(
                text = item.title,
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.onSurface,
            )
            Text(
                text = item.body,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.88f),
            )
            Text(
                text = "${item.authorLabel} · ${item.readTimeLabel}",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )

            // Supportive action row
            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(4.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                TextButton(
                    onClick = onAppreciate,
                    modifier = Modifier.testTag("feed_appreciate_${item.id}"),
                ) {
                    Icon(
                        imageVector = if (item.isAppreciated) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
                        contentDescription = null,
                        tint = if (item.isAppreciated) Coral else MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(18.dp),
                    )
                    Spacer(Modifier.width(5.dp))
                    Text("$count")
                }

                TextButton(
                    onClick = onHelpful,
                    modifier = Modifier.testTag("feed_helpful_${item.id}"),
                ) {
                    Icon(
                        imageVector = Icons.Outlined.CheckCircle,
                        contentDescription = null,
                        tint = if (item.markedHelpful) SuccessPine else MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(18.dp),
                    )
                    Spacer(Modifier.width(5.dp))
                    Text(if (item.markedHelpful) "Helped ✓" else "This helped")
                }

                IconButton(
                    onClick = onSave,
                    modifier = Modifier.testTag("feed_save_${item.id}"),
                ) {
                    Icon(
                        imageVector = if (item.isSaved) Icons.Filled.Bookmark else Icons.Outlined.BookmarkBorder,
                        contentDescription = if (item.isSaved) "Remove bookmark" else "Save note",
                        tint = if (item.isSaved) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }

                IconButton(onClick = onShare) {
                    Icon(
                        imageVector = Icons.Outlined.Share,
                        contentDescription = "Share preview",
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
        }
    }
}

@Composable
private fun RightRailSummaryCards(
    pointsBalance: Int,
    unlockedBlooms: Int,
    recentActivities: List<String>,
    onNavigate: (KinoraDestination) -> Unit,
    compact: Boolean,
) {
    if (compact) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Surface(
                shape = RoundedCornerShape(20.dp),
                color = MarigoldSoft,
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(20.dp))
                    .clickable { onNavigate(KinoraDestination.DEEDS) },
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                    Icon(
                        imageVector = Icons.Outlined.CardGiftcard,
                        contentDescription = null,
                        tint = ForestInk,
                        modifier = Modifier.size(20.dp),
                    )
                    Text(
                        text = "$pointsBalance GP",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = ForestInk,
                    )
                    Text(
                        text = "Good Deeds & Rewards",
                        style = MaterialTheme.typography.bodySmall,
                        color = ForestInk.copy(alpha = 0.8f),
                    )
                }
            }
            Surface(
                shape = RoundedCornerShape(20.dp),
                color = BotanicalGreenSoft,
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(20.dp))
                    .clickable { onNavigate(KinoraDestination.GARDEN) },
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Spa,
                        contentDescription = null,
                        tint = ForestInk,
                        modifier = Modifier.size(20.dp),
                    )
                    Text(
                        text = "$unlockedBlooms blooms",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = ForestInk,
                    )
                    Text(
                        text = "Open My Garden",
                        style = MaterialTheme.typography.bodySmall,
                        color = ForestInk.copy(alpha = 0.8f),
                    )
                }
            }
        }
        Spacer(Modifier.height(2.dp))
        Surface(
            shape = RoundedCornerShape(20.dp),
            color = MaterialTheme.colorScheme.surface,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(20.dp))
                .clickable { onNavigate(KinoraDestination.COMMUNITY) },
        ) {
            Row(
                modifier = Modifier.padding(14.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Icon(
                    imageVector = Icons.Outlined.Forum,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                )
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Someone could use a kind word",
                        style = MaterialTheme.typography.titleSmall,
                    )
                    Text(
                        text = "Open simulated peer listening rooms",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
        }
        Surface(
            shape = RoundedCornerShape(20.dp),
            color = com.example.ui.theme.LilacSoft,
            border = BorderStroke(1.dp, com.example.ui.theme.Lilac.copy(alpha = 0.65f)),
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(20.dp))
                .clickable { onNavigate(KinoraDestination.LANTERNS) }
                .testTag("home_open_lanterns_card"),
        ) {
            Row(
                modifier = Modifier.padding(14.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Icon(
                    imageVector = Icons.Outlined.Spa,
                    contentDescription = null,
                    tint = ForestInk,
                )
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Paper Lanterns",
                        style = MaterialTheme.typography.titleSmall,
                        color = ForestInk,
                    )
                    Text(
                        text = "Float a private wish or catch a warm note",
                        style = MaterialTheme.typography.bodySmall,
                        color = ForestInk.copy(alpha = 0.8f),
                    )
                }
            }
        }
    } else {
        Surface(
            shape = RoundedCornerShape(24.dp),
            color = MarigoldSoft,
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(24.dp))
                .clickable { onNavigate(KinoraDestination.DEEDS) },
        ) {
            Column(
                modifier = Modifier.padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                Text("Good Points (Demo)", style = MaterialTheme.typography.labelLarge, color = ForestInk)
                Text(
                    "$pointsBalance GP",
                    style = MaterialTheme.typography.displaySmall,
                    color = ForestInk,
                )
                Text(
                    "Illustrative balance for previewing rewards.",
                    style = MaterialTheme.typography.bodySmall,
                    color = ForestInk.copy(alpha = 0.8f),
                )
            }
        }
        Surface(
            shape = RoundedCornerShape(24.dp),
            color = BotanicalGreenSoft,
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(24.dp))
                .clickable { onNavigate(KinoraDestination.GARDEN) },
        ) {
            Column(
                modifier = Modifier.padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Icon(Icons.Outlined.Eco, contentDescription = null, tint = ForestInk)
                    Text("My Garden", style = MaterialTheme.typography.titleMedium, color = ForestInk)
                }
                Text(
                    "$unlockedBlooms plants blooming",
                    style = MaterialTheme.typography.bodyMedium,
                    color = ForestInk,
                )
                Text(
                    "Tap to orbit your Kindness Garden.",
                    style = MaterialTheme.typography.bodySmall,
                    color = ForestInk.copy(alpha = 0.8f),
                )
            }
        }
        Surface(
            shape = RoundedCornerShape(24.dp),
            color = com.example.ui.theme.LilacSoft,
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(24.dp))
                .clickable { onNavigate(KinoraDestination.LANTERNS) },
        ) {
            Column(
                modifier = Modifier.padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Icon(Icons.Outlined.Spa, contentDescription = null, tint = ForestInk)
                    Text("Paper Lanterns", style = MaterialTheme.typography.titleMedium, color = ForestInk)
                }
                Text(
                    "Float a quiet wish or catch a gentle note.",
                    style = MaterialTheme.typography.bodySmall,
                    color = ForestInk.copy(alpha = 0.8f),
                )
            }
        }
        Surface(
            shape = RoundedCornerShape(24.dp),
            color = MaterialTheme.colorScheme.surface,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
            modifier = Modifier.fillMaxWidth(),
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Icon(Icons.Outlined.VolunteerActivism, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                    Text("Recent activity", style = MaterialTheme.typography.titleSmall)
                }
                recentActivities.take(3).forEach { act ->
                    Text(
                        text = "• $act",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
        }
    }
}
