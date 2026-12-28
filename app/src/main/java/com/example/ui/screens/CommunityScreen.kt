package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.automirrored.outlined.ArrowForward
import androidx.compose.material.icons.automirrored.outlined.ExitToApp
import androidx.compose.material.icons.automirrored.outlined.Send
import androidx.compose.material.icons.outlined.Block
import androidx.compose.material.icons.outlined.Flag
import androidx.compose.material.icons.outlined.Forum
import androidx.compose.material.icons.outlined.NotificationsOff
import androidx.compose.material.icons.outlined.NotificationsNone
import androidx.compose.material.icons.outlined.MoreVert
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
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
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.model.ChatMessage
import com.example.model.ChatMode
import com.example.model.CommunityRoom
import com.example.model.KinoraUiState
import com.example.ui.components.DemoModeBanner
import com.example.ui.components.KinoraRasterImage
import com.example.ui.components.SafetyNoticeCard
import com.example.ui.components.kinoraSunlitBackdrop
import com.example.ui.theme.BotanicalGreenSoft
import com.example.ui.theme.ForestInk

@Composable
fun CommunityScreen(
    uiState: KinoraUiState,
    onOpenRoom: (String) -> Unit,
    onCloseRoom: () -> Unit,
    onSetChatMode: (ChatMode) -> Unit,
    onSendMessage: (String, String) -> Unit,
    onToggleReaction: (String, String, String) -> Unit,
    onToggleMuteRoom: (String) -> Unit,
    onBlockAlias: (String) -> Unit,
    onReport: (String) -> Unit,
    onOpenCrisis: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val activeRoom = uiState.rooms.firstOrNull { it.id == uiState.activeRoomId }

    BackHandler(enabled = activeRoom != null) {
        onCloseRoom()
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .kinoraSunlitBackdrop(),
        contentAlignment = Alignment.TopCenter,
    ) {
        if (activeRoom == null) {
            CommunityDiscoveryList(
                rooms = uiState.rooms,
                mutedRoomIds = uiState.mutedRoomIds,
                alias = uiState.demoProfileAlias,
                onOpenRoom = onOpenRoom,
                onOpenCrisis = onOpenCrisis,
                modifier = Modifier.widthIn(max = 760.dp),
            )
        } else {
            val messages = uiState.roomMessages[activeRoom.id].orEmpty()
                .filterNot { it.senderName in uiState.blockedAliases }
            SimulatedChatView(
                room = activeRoom,
                messages = messages,
                chatMode = uiState.chatMode,
                isMuted = activeRoom.id in uiState.mutedRoomIds,
                onBack = onCloseRoom,
                onSetChatMode = onSetChatMode,
                onSend = { onSendMessage(activeRoom.id, it) },
                onReact = { msgId, reaction -> onToggleReaction(activeRoom.id, msgId, reaction) },
                onToggleMute = { onToggleMuteRoom(activeRoom.id) },
                onBlockPeer = { onBlockAlias("Simulated Peer (Demo)") },
                onReportRoom = { onReport(activeRoom.title) },
                onOpenCrisis = onOpenCrisis,
                modifier = Modifier.widthIn(max = 760.dp),
            )
        }
    }
}

@Composable
private fun CommunityDiscoveryList(
    rooms: List<CommunityRoom>,
    mutedRoomIds: Set<String>,
    alias: String,
    onOpenRoom: (String) -> Unit,
    onOpenCrisis: () -> Unit,
    modifier: Modifier = Modifier,
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        item {
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(
                    text = "Anonymous Community",
                    style = MaterialTheme.typography.displaySmall,
                )
                Text(
                    text = "Your demo alias: $alias · No profile photo, no follower counts.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }

        item {
            DemoModeBanner(
                compactText = "Simulated peer rooms — messages stay on your device and are never sent."
            )
        }

        item {
            KinoraRasterImage(
                drawableRes = R.drawable.img_community_circle,
                contentDescription = stringResource(R.string.community_circle_image_description),
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(16f / 9f)
                    .clip(RoundedCornerShape(24.dp)),
            )
        }

        items(rooms, key = { it.id }) { room ->
            val muted = room.id in mutedRoomIds
            Surface(
                shape = RoundedCornerShape(24.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(24.dp))
                    .clickable { onOpenRoom(room.id) }
                    .testTag("community_room_${room.id}"),
            ) {
                Row(
                    modifier = Modifier.padding(18.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(14.dp),
                ) {
                    Box(
                        modifier = Modifier
                            .size(50.dp)
                            .clip(RoundedCornerShape(16.dp))
                            .background(room.softContainer),
                        contentAlignment = Alignment.Center,
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Forum,
                            contentDescription = null,
                            tint = ForestInk,
                            modifier = Modifier.size(24.dp),
                        )
                    }
                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(4.dp),
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            Text(
                                text = room.title,
                                style = MaterialTheme.typography.titleMedium,
                            )
                            if (muted) {
                                Icon(
                                    imageVector = Icons.Outlined.NotificationsOff,
                                    contentDescription = "Muted",
                                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.size(16.dp),
                                )
                            }
                        }
                        Text(
                            text = room.subtitle,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                        Text(
                            text = room.activePeersLabel,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.primary,
                        )
                    }
                    Icon(
                        imageVector = Icons.AutoMirrored.Outlined.ArrowForward,
                        contentDescription = "Enter ${room.title}",
                        tint = MaterialTheme.colorScheme.primary,
                    )
                }
            }
        }

        item {
            SafetyNoticeCard(onOpenCrisisResources = onOpenCrisis)
        }
    }
}

@Composable
private fun SimulatedChatView(
    room: CommunityRoom,
    messages: List<ChatMessage>,
    chatMode: ChatMode,
    isMuted: Boolean,
    onBack: () -> Unit,
    onSetChatMode: (ChatMode) -> Unit,
    onSend: (String) -> Unit,
    onReact: (String, String) -> Unit,
    onToggleMute: () -> Unit,
    onBlockPeer: () -> Unit,
    onReportRoom: () -> Unit,
    onOpenCrisis: () -> Unit,
    modifier: Modifier = Modifier,
) {
    var draft by remember { mutableStateOf("") }
    var menuExpanded by remember { mutableStateOf(false) }

    Column(modifier = modifier.fillMaxSize()) {
        // Room header
        Surface(
            color = MaterialTheme.colorScheme.surface,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
            modifier = Modifier.fillMaxWidth(),
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                IconButton(
                    onClick = onBack,
                    modifier = Modifier.testTag("chat_back_button"),
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Outlined.ArrowBack,
                        contentDescription = "Back to rooms",
                    )
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = room.title,
                        style = MaterialTheme.typography.titleMedium,
                    )
                    Text(
                        text = "Demo conversation — no messages are sent",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.primary,
                    )
                }
                Box {
                    IconButton(onClick = { menuExpanded = true }) {
                        Icon(
                            imageVector = Icons.Outlined.MoreVert,
                            contentDescription = "Room safety options",
                        )
                    }
                    DropdownMenu(
                        expanded = menuExpanded,
                        onDismissRequest = { menuExpanded = false },
                    ) {
                        DropdownMenuItem(
                            text = { Text(if (isMuted) "Unmute room" else "Mute room") },
                            leadingIcon = {
                                Icon(
                                    if (isMuted) Icons.Outlined.NotificationsNone else Icons.Outlined.NotificationsOff,
                                    contentDescription = null,
                                )
                            },
                            onClick = {
                                menuExpanded = false
                                onToggleMute()
                            },
                        )
                        DropdownMenuItem(
                            text = { Text("Block demo peer") },
                            leadingIcon = { Icon(Icons.Outlined.Block, contentDescription = null) },
                            onClick = {
                                menuExpanded = false
                                onBlockPeer()
                            },
                        )
                        DropdownMenuItem(
                            text = { Text("Report room (demo)") },
                            leadingIcon = { Icon(Icons.Outlined.Flag, contentDescription = null) },
                            onClick = {
                                menuExpanded = false
                                onReportRoom()
                            },
                        )
                        DropdownMenuItem(
                            text = { Text("Leave room") },
                            leadingIcon = {
                                Icon(Icons.AutoMirrored.Outlined.ExitToApp, contentDescription = null)
                            },
                            onClick = {
                                menuExpanded = false
                                onBack()
                            },
                        )
                    }
                }
            }
        }

        // Mode toggle
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 10.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            ChatMode.entries.forEach { mode ->
                FilterChip(
                    selected = chatMode == mode,
                    onClick = { onSetChatMode(mode) },
                    label = { Text(mode.label) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = BotanicalGreenSoft,
                        selectedLabelColor = ForestInk,
                    ),
                    modifier = Modifier.testTag("chat_mode_${mode.name.lowercase()}"),
                )
            }
        }

        // Messages
        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            items(messages, key = { it.id }) { msg ->
                ChatBubble(
                    message = msg,
                    onReact = { reaction -> onReact(msg.id, reaction) },
                )
            }
            item {
                Spacer(Modifier.height(4.dp))
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = room.softContainer.copy(alpha = 0.7f),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(16.dp))
                        .clickable { draft = room.starterPrompt },
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text(
                            text = "Tap to use a gentle starter:",
                            style = MaterialTheme.typography.labelSmall,
                            color = ForestInk.copy(alpha = 0.75f),
                        )
                        Text(
                            text = "\"${room.starterPrompt}\"",
                            style = MaterialTheme.typography.bodySmall,
                            color = ForestInk,
                        )
                    }
                }
            }
            item {
                SafetyNoticeCard(onOpenCrisisResources = onOpenCrisis)
            }
        }

        // Composer
        Surface(
            color = MaterialTheme.colorScheme.surface,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
            modifier = Modifier.fillMaxWidth(),
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                OutlinedTextField(
                    value = draft,
                    onValueChange = { draft = it },
                    placeholder = { Text("Write a demo note (stays local)…") },
                    shape = RoundedCornerShape(18.dp),
                    maxLines = 3,
                    modifier = Modifier
                        .weight(1f)
                        .testTag("chat_message_input"),
                )
                IconButton(
                    onClick = {
                        if (draft.isNotBlank()) {
                            onSend(draft)
                            draft = ""
                        }
                    },
                    modifier = Modifier
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.primary)
                        .testTag("chat_send_button"),
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Outlined.Send,
                        contentDescription = "Send simulated message",
                        tint = MaterialTheme.colorScheme.onPrimary,
                    )
                }
            }
        }
    }
}

@Composable
private fun ChatBubble(
    message: ChatMessage,
    onReact: (String) -> Unit,
) {
    val alignment = if (message.isFromUser) Alignment.End else Alignment.Start
    val bubbleColor = if (message.isFromUser) {
        MaterialTheme.colorScheme.primaryContainer
    } else {
        MaterialTheme.colorScheme.surface
    }
    val reactions = listOf("Heard you", "Warmth", "Thank you")

    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = alignment,
        verticalArrangement = Arrangement.spacedBy(4.dp),
    ) {
        Text(
            text = "${message.senderName} · ${message.timestampLabel}",
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Surface(
            shape = RoundedCornerShape(20.dp),
            color = bubbleColor,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
            modifier = Modifier.widthIn(max = 310.dp),
        ) {
            Text(
                text = message.body,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
            )
        }
        if (!message.isFromUser) {
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                reactions.forEach { label ->
                    val active = label in message.reactions
                    Surface(
                        shape = CircleShape,
                        color = if (active) BotanicalGreenSoft else MaterialTheme.colorScheme.surfaceVariant,
                        border = BorderStroke(
                            1.dp,
                            if (active) ForestInk.copy(alpha = 0.5f) else MaterialTheme.colorScheme.outline,
                        ),
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .clip(CircleShape)
                            .clickable { onReact(label) },
                    ) {
                        Text(
                            text = if (active) "$label ✓" else label,
                            style = MaterialTheme.typography.labelSmall,
                            color = ForestInk,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                        )
                    }
                }
            }
        }
    }
}
