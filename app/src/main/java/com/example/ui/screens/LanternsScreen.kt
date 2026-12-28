package com.example.ui.screens

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.LocalFlorist
import androidx.compose.material.icons.outlined.NightsStay
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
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
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import com.example.model.KinoraUiState
import com.example.model.LanternIntention
import com.example.model.PaperLantern
import com.example.ui.components.DemoModeBanner
import com.example.ui.components.kinoraSunlitBackdrop
import com.example.ui.theme.BotanicalGreenSoft
import com.example.ui.theme.ForestInk
import com.example.ui.theme.Marigold
import com.example.ui.theme.MarigoldSoft
import kotlin.math.cos
import kotlin.math.hypot
import kotlin.math.sin

@Composable
fun LanternsScreen(
    uiState: KinoraUiState,
    onBack: () -> Unit,
    onSelectLantern: (String?) -> Unit,
    onReleaseLantern: (LanternIntention, String) -> Unit,
    onToggleKeepsake: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    var activeTab by remember { mutableIntStateOf(0) } // 0 = Sky View, 1 = Keepsake Jar
    var showComposer by remember { mutableStateOf(false) }

    val selectedLantern = uiState.lanterns.firstOrNull { it.id == uiState.selectedLanternId }
    val keepsakeLanterns = remember(uiState.lanterns, uiState.keepsakeLanternIds) {
        uiState.lanterns.filter { it.id in uiState.keepsakeLanternIds }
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
                .widthIn(max = 780.dp),
            contentPadding = PaddingValues(horizontal = 20.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            // Header
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                    ) {
                        IconButton(
                            onClick = onBack,
                            modifier = Modifier.testTag("lanterns_back_button"),
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Outlined.ArrowBack,
                                contentDescription = "Back",
                            )
                        }
                        Column {
                            Text(
                                text = "Paper Lanterns",
                                style = MaterialTheme.typography.headlineLarge,
                            )
                            Text(
                                text = "Release a quiet wish or catch a warm note.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                    }
                }
            }

            item {
                DemoModeBanner(
                    compactText = "Private local sanctuary — released lanterns stay on your device."
                )
            }

            // Tab chips + release CTA
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        FilterChip(
                            selected = activeTab == 0,
                            onClick = { activeTab = 0 },
                            leadingIcon = {
                                Icon(Icons.Outlined.NightsStay, contentDescription = null, modifier = Modifier.size(17.dp))
                            },
                            label = { Text("Sky (${uiState.lanterns.size})") },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = MarigoldSoft,
                                selectedLabelColor = ForestInk,
                            ),
                            modifier = Modifier.testTag("lantern_tab_sky"),
                        )
                        FilterChip(
                            selected = activeTab == 1,
                            onClick = { activeTab = 1 },
                            leadingIcon = {
                                Icon(Icons.Outlined.BookmarkBorder, contentDescription = null, modifier = Modifier.size(17.dp))
                            },
                            label = { Text("Jar (${keepsakeLanterns.size})") },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = BotanicalGreenSoft,
                                selectedLabelColor = ForestInk,
                            ),
                            modifier = Modifier.testTag("lantern_tab_jar"),
                        )
                    }
                    Button(
                        onClick = { showComposer = true },
                        shape = CircleShape,
                        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp),
                        modifier = Modifier.testTag("release_lantern_button"),
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.AutoAwesome,
                            contentDescription = null,
                            modifier = Modifier.size(17.dp),
                        )
                        Spacer(Modifier.width(6.dp))
                        Text("Release")
                    }
                }
            }

            if (activeTab == 0) {
                item {
                    Surface(
                        shape = RoundedCornerShape(28.dp),
                        border = BorderStroke(1.dp, Color.White.copy(alpha = 0.6f)),
                        tonalElevation = 2.dp,
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        LanternSkyCanvas(
                            lanterns = uiState.lanterns,
                            selectedId = uiState.selectedLanternId,
                            reducedMotion = uiState.reducedMotion,
                            onSelectLantern = onSelectLantern,
                            modifier = Modifier
                                .fillMaxWidth()
                                .aspectRatio(4f / 3.4f)
                                .semantics {
                                    contentDescription = "Pastel twilight sky with floating paper lanterns. Tap any glowing lantern to read its gentle note."
                                }
                                .testTag("lantern_sky_canvas"),
                        )
                    }
                }

                // Selected lantern reveal card
                if (selectedLantern != null) {
                    item {
                        LanternNoteCard(
                            lantern = selectedLantern,
                            isSaved = selectedLantern.id in uiState.keepsakeLanternIds,
                            onToggleKeepsake = { onToggleKeepsake(selectedLantern.id) },
                            highlighted = true,
                        )
                    }
                } else {
                    item {
                        Surface(
                            shape = RoundedCornerShape(20.dp),
                            color = MaterialTheme.colorScheme.surface,
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                            modifier = Modifier.fillMaxWidth(),
                        ) {
                            Row(
                                modifier = Modifier.padding(16.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(12.dp),
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.LocalFlorist,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary,
                                )
                                Text(
                                    text = "Tap any floating lantern in the sky above to open its note — or release one of your own.",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                            }
                        }
                    }
                }

                // Accessible list alternative below sky
                item {
                    Text(
                        text = "All floating notes",
                        style = MaterialTheme.typography.titleMedium,
                        modifier = Modifier.padding(top = 4.dp),
                    )
                }
                items(uiState.lanterns, key = { it.id }) { lantern ->
                    LanternNoteCard(
                        lantern = lantern,
                        isSaved = lantern.id in uiState.keepsakeLanternIds,
                        onToggleKeepsake = { onToggleKeepsake(lantern.id) },
                        highlighted = lantern.id == uiState.selectedLanternId,
                        onClick = { onSelectLantern(lantern.id) },
                    )
                }
            } else {
                // Keepsake Jar view
                if (keepsakeLanterns.isEmpty()) {
                    item {
                        Surface(
                            shape = RoundedCornerShape(24.dp),
                            color = MaterialTheme.colorScheme.surface,
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                            modifier = Modifier.fillMaxWidth(),
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(28.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(10.dp),
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.BookmarkBorder,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(32.dp),
                                )
                                Text(
                                    text = "Your Keepsake Jar is quiet right now.",
                                    style = MaterialTheme.typography.titleMedium,
                                )
                                Text(
                                    text = "Tap the bookmark icon on any floating lantern to tuck words that comforted you here.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                                OutlinedButton(
                                    onClick = { activeTab = 0 },
                                    shape = CircleShape,
                                ) {
                                    Text("Explore the sky")
                                }
                            }
                        }
                    }
                } else {
                    items(keepsakeLanterns, key = { it.id }) { lantern ->
                        LanternNoteCard(
                            lantern = lantern,
                            isSaved = true,
                            onToggleKeepsake = { onToggleKeepsake(lantern.id) },
                            highlighted = false,
                        )
                    }
                }
            }
        }
    }

    if (showComposer) {
        ReleaseLanternDialog(
            onDismiss = { showComposer = false },
            onRelease = { intention, note ->
                onReleaseLantern(intention, note)
                activeTab = 0
                showComposer = false
            },
        )
    }
}

@Composable
private fun LanternSkyCanvas(
    lanterns: List<PaperLantern>,
    selectedId: String?,
    reducedMotion: Boolean,
    onSelectLantern: (String?) -> Unit,
    modifier: Modifier = Modifier,
) {
    var canvasSize by remember { mutableStateOf(IntSize.Zero) }
    val infinite = rememberInfiniteTransition(label = "lantern_sky")
    val phase by if (!reducedMotion) {
        infinite.animateFloat(
            initialValue = 0f,
            targetValue = (Math.PI * 2.0).toFloat(),
            animationSpec = infiniteRepeatable(
                animation = tween(durationMillis = 15000, easing = LinearEasing),
                repeatMode = RepeatMode.Restart,
            ),
            label = "lantern_phase",
        )
    } else {
        remember { mutableStateOf(0f) }
    }

    fun lanternCenter(l: PaperLantern, w: Float, h: Float, p: Float): Offset {
        val swayX = if (!reducedMotion) sin(p * l.floatSpeed + l.xFraction * 7f) * 14f else 0f
        val bobY = if (!reducedMotion) cos(p * l.floatSpeed + l.yFraction * 5f) * 10f else 0f
        return Offset(l.xFraction * w + swayX, l.yFraction * h + bobY)
    }

    val stars = remember {
        listOf(
            0.12f to 0.12f, 0.28f to 0.08f, 0.48f to 0.15f,
            0.62f to 0.10f, 0.90f to 0.30f, 0.15f to 0.40f,
            0.56f to 0.34f, 0.36f to 0.26f, 0.76f to 0.40f,
        )
    }

    Canvas(
        modifier = modifier
            .onSizeChanged { canvasSize = it }
            .pointerInput(lanterns, phase, canvasSize) {
                detectTapGestures { tap ->
                    val w = canvasSize.width.toFloat()
                    val h = canvasSize.height.toFloat()
                    val hit = lanterns.firstOrNull { l ->
                        val c = lanternCenter(l, w, h, phase)
                        hypot(tap.x - c.x, tap.y - c.y) <= 56f
                    }
                    onSelectLantern(hit?.id)
                }
            }
    ) {
        val w = size.width
        val h = size.height

        // Dreamy twilight-to-dawn pastel sky gradient
        drawRect(
            brush = Brush.verticalGradient(
                colorStops = arrayOf(
                    0.0f to Color(0xFF425474),
                    0.38f to Color(0xFF7B7BA8),
                    0.72f to Color(0xFFE3B2A8),
                    1.0f to Color(0xFFFDF1DC),
                )
            )
        )

        // Soft glowing moon crescent glow
        val moonCenter = Offset(w * 0.84f, h * 0.16f)
        drawCircle(
            brush = Brush.radialGradient(
                listOf(Color(0xFFFFF5D4).copy(alpha = 0.55f), Color.Transparent),
                center = moonCenter,
                radius = w * 0.22f,
            ),
            center = moonCenter,
            radius = w * 0.22f,
        )
        drawCircle(
            color = Color(0xFFFFF8E2),
            radius = w * 0.042f,
            center = moonCenter,
        )

        // Gentle twinkling stars
        stars.forEachIndexed { idx, (sx, sy) ->
            val twinkle = if (!reducedMotion) {
                0.45f + 0.45f * sin(phase * 2f + idx * 1.4f).coerceIn(0f, 1f)
            } else 0.7f
            drawCircle(
                color = Color.White.copy(alpha = twinkle),
                radius = if (idx % 3 == 0) 3.5f else 2.2f,
                center = Offset(sx * w, sy * h),
            )
        }

        // Distant calm pastel rolling hills at bottom horizon
        val backHill = Path().apply {
            moveTo(0f, h)
            lineTo(0f, h * 0.84f)
            cubicTo(w * 0.28f, h * 0.76f, w * 0.65f, h * 0.90f, w, h * 0.81f)
            lineTo(w, h)
            close()
        }
        drawPath(path = backHill, color = Color(0xFF4A6660).copy(alpha = 0.55f))

        val frontHill = Path().apply {
            moveTo(0f, h)
            lineTo(0f, h * 0.90f)
            cubicTo(w * 0.35f, h * 0.84f, w * 0.68f, h * 0.96f, w, h * 0.87f)
            lineTo(w, h)
            close()
        }
        drawPath(path = frontHill, color = Color(0xFF2E4942).copy(alpha = 0.85f))

        // Floating glowing paper lanterns
        lanterns.forEach { l ->
            val c = lanternCenter(l, w, h, phase)
            val isSelected = l.id == selectedId
            val lw = if (l.isMine || isSelected) 48f else 38f
            val lh = if (l.isMine || isSelected) 56f else 46f

            // Outer warm halo
            drawCircle(
                brush = Brush.radialGradient(
                    listOf(l.intention.accent.copy(alpha = if (isSelected) 0.72f else 0.45f), Color.Transparent),
                    center = c,
                    radius = lw * 1.9f,
                ),
                center = c,
                radius = lw * 1.9f,
            )

            // Selection ring
            if (isSelected) {
                drawCircle(
                    color = Color.White.copy(alpha = 0.78f),
                    radius = lw * 0.92f,
                    center = c,
                    style = androidx.compose.ui.graphics.drawscope.Stroke(width = 3f),
                )
            }

            // Delicate hanging string / tassel
            drawLine(
                color = Color(0xFFFFEAB5).copy(alpha = 0.75f),
                start = Offset(c.x, c.y + lh * 0.48f),
                end = Offset(c.x, c.y + lh * 0.78f),
                strokeWidth = 2.5f,
                cap = StrokeCap.Round,
            )
            drawCircle(
                color = l.intention.accent,
                radius = 4f,
                center = Offset(c.x, c.y + lh * 0.80f),
            )

            // Rounded paper body
            drawRoundRect(
                brush = Brush.verticalGradient(
                    listOf(
                        l.intention.accent.copy(alpha = 0.92f),
                        Color(0xFFFFF4D2),
                    ),
                    startY = c.y - lh / 2f,
                    endY = c.y + lh / 2f,
                ),
                topLeft = Offset(c.x - lw / 2f, c.y - lh / 2f),
                size = Size(lw, lh),
                cornerRadius = CornerRadius(lw * 0.42f, lw * 0.42f),
            )

            // Tiny warm top & bottom paper rims
            drawLine(
                color = Color(0xFF47362A).copy(alpha = 0.45f),
                start = Offset(c.x - lw * 0.24f, c.y - lh * 0.48f),
                end = Offset(c.x + lw * 0.24f, c.y - lh * 0.48f),
                strokeWidth = 3f,
                cap = StrokeCap.Round,
            )
            drawLine(
                color = Color(0xFF47362A).copy(alpha = 0.45f),
                start = Offset(c.x - lw * 0.22f, c.y + lh * 0.48f),
                end = Offset(c.x + lw * 0.22f, c.y + lh * 0.48f),
                strokeWidth = 3f,
                cap = StrokeCap.Round,
            )

            // Glowing inner candle core
            drawCircle(
                color = Marigold.copy(alpha = 0.95f),
                radius = lw * 0.16f,
                center = Offset(c.x, c.y + lh * 0.14f),
            )
            drawCircle(
                color = Color.White,
                radius = lw * 0.08f,
                center = Offset(c.x, c.y + lh * 0.12f),
            )
        }
    }
}

@Composable
private fun LanternNoteCard(
    lantern: PaperLantern,
    isSaved: Boolean,
    onToggleKeepsake: () -> Unit,
    highlighted: Boolean,
    onClick: (() -> Unit)? = null,
) {
    Surface(
        shape = RoundedCornerShape(24.dp),
        color = if (highlighted) lantern.intention.softContainer else MaterialTheme.colorScheme.surface,
        border = BorderStroke(
            width = if (highlighted) 1.8.dp else 1.dp,
            color = if (highlighted) lantern.intention.accent else MaterialTheme.colorScheme.outline,
        ),
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(24.dp))
            .then(if (onClick != null) Modifier.clickable(onClick = onClick) else Modifier)
            .testTag("lantern_card_${lantern.id}"),
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Surface(
                    shape = CircleShape,
                    color = if (highlighted) Color.White.copy(alpha = 0.85f) else lantern.intention.softContainer,
                ) {
                    Text(
                        text = lantern.intention.label,
                        style = MaterialTheme.typography.labelMedium,
                        color = ForestInk,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp),
                    )
                }
                IconButton(
                    onClick = onToggleKeepsake,
                    modifier = Modifier.testTag("lantern_keepsake_${lantern.id}"),
                ) {
                    Icon(
                        imageVector = if (isSaved) Icons.Filled.Bookmark else Icons.Outlined.BookmarkBorder,
                        contentDescription = if (isSaved) "Remove from Keepsake Jar" else "Save to Keepsake Jar",
                        tint = if (isSaved) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
            Text(
                text = "“${lantern.note}”",
                style = MaterialTheme.typography.bodyLarge,
                color = ForestInk,
            )
            Text(
                text = lantern.authorLabel,
                style = MaterialTheme.typography.labelSmall,
                color = if (highlighted) ForestInk.copy(alpha = 0.72f) else MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ReleaseLanternDialog(
    onDismiss: () -> Unit,
    onRelease: (LanternIntention, String) -> Unit,
) {
    var selectedIntention by remember { mutableStateOf(LanternIntention.WISH_WELL) }
    var noteDraft by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        icon = {
            Icon(
                imageVector = Icons.Outlined.AutoAwesome,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
            )
        },
        title = { Text("Release a Paper Lantern") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text(
                    text = "Pick an intention and optionally write a few gentle words. Everything stays private on your device.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    LanternIntention.entries.forEach { intention ->
                        val active = selectedIntention == intention
                        FilterChip(
                            selected = active,
                            onClick = { selectedIntention = intention },
                            label = { Text(intention.label, style = MaterialTheme.typography.labelMedium) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = intention.softContainer,
                                selectedLabelColor = ForestInk,
                            ),
                            modifier = Modifier.testTag("lantern_intention_${intention.name.lowercase()}"),
                        )
                    }
                }
                OutlinedTextField(
                    value = noteDraft,
                    onValueChange = { noteDraft = it.take(180) },
                    label = { Text("Your wish or note (optional)") },
                    placeholder = { Text("Leave blank for a quiet preset wish…") },
                    shape = RoundedCornerShape(16.dp),
                    maxLines = 4,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("lantern_note_input"),
                )
            }
        },
        confirmButton = {
            Button(
                onClick = { onRelease(selectedIntention, noteDraft) },
                modifier = Modifier.testTag("confirm_release_lantern_button"),
            ) {
                Text("Float lantern")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel")
            }
        },
    )
}
