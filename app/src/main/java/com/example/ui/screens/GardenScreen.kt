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
import androidx.compose.foundation.gestures.detectDragGestures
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.CenterFocusStrong
import androidx.compose.material.icons.outlined.Eco
import androidx.compose.material.icons.outlined.GridView
import androidx.compose.material.icons.outlined.Spa
import androidx.compose.material.icons.outlined.ViewInAr
import androidx.compose.material.icons.outlined.VolunteerActivism
import androidx.compose.material.icons.outlined.ZoomIn
import androidx.compose.material.icons.outlined.ZoomOut
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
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
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import com.example.model.GardenLighting
import com.example.model.GardenMilestone
import com.example.model.GardenMode
import com.example.model.KinoraDestination
import com.example.model.KinoraUiState
import com.example.ui.components.kinoraSunlitBackdrop
import com.example.ui.theme.BotanicalGreen
import com.example.ui.theme.BotanicalGreenSoft
import com.example.ui.theme.Coral
import com.example.ui.theme.ForestInk
import com.example.ui.theme.Ivory
import com.example.ui.theme.Lilac
import com.example.ui.theme.Marigold
import com.example.ui.theme.SkyBlue
import kotlin.math.cos
import kotlin.math.hypot
import kotlin.math.sin

private data class ProjectedMilestone(
    val milestone: GardenMilestone,
    val screenX: Float,
    val screenY: Float,
    val depthZ: Float,
)

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun GardenScreen(
    uiState: KinoraUiState,
    onSetLighting: (GardenLighting) -> Unit,
    onSetMode: (GardenMode) -> Unit,
    onToggle2DFallback: () -> Unit,
    onOrbit: (Float) -> Unit,
    onZoom: (Float) -> Unit,
    onResetCamera: () -> Unit,
    onSelectMilestone: (String?) -> Unit,
    onNavigate: (KinoraDestination) -> Unit,
    modifier: Modifier = Modifier,
) {
    val visibleMilestones = remember(uiState.gardenMilestones, uiState.gardenMode) {
        if (uiState.gardenMode == GardenMode.MY_GARDEN) {
            uiState.gardenMilestones.filterNot { it.isCommunityOnly }
        } else {
            uiState.gardenMilestones
        }
    }
    val personalUnlocked = uiState.gardenMilestones.count { it.unlocked && !it.isCommunityOnly }
    val personalTotal = uiState.gardenMilestones.count { !it.isCommunityOnly }
    val selectedMilestone = visibleMilestones.firstOrNull { it.id == uiState.selectedMilestoneId }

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
            contentPadding = PaddingValues(horizontal = 20.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            item {
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = "Kindness Garden",
                        style = MaterialTheme.typography.displaySmall,
                    )
                    Text(
                        text = "Every small act adds something to your garden — never a public score.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }

            // Mode & 2D fallback toggles
            item {
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    GardenMode.entries.forEach { mode ->
                        FilterChip(
                            selected = uiState.gardenMode == mode,
                            onClick = { onSetMode(mode) },
                            label = { Text(mode.label) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = BotanicalGreenSoft,
                                selectedLabelColor = ForestInk,
                            ),
                            modifier = Modifier.testTag("garden_mode_${mode.name.lowercase()}"),
                        )
                    }
                    FilterChip(
                        selected = uiState.use2DGardenFallback,
                        onClick = onToggle2DFallback,
                        leadingIcon = {
                            Icon(
                                imageVector = if (uiState.use2DGardenFallback) Icons.Outlined.ViewInAr else Icons.Outlined.GridView,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp),
                            )
                        },
                        label = { Text(if (uiState.use2DGardenFallback) "Switch to 3D View" else "2D Fallback") },
                        modifier = Modifier.testTag("garden_toggle_2d_button"),
                    )
                    FilterChip(
                        selected = false,
                        onClick = { onNavigate(KinoraDestination.LANTERNS) },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Outlined.Spa,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp),
                            )
                        },
                        label = { Text("Paper Lanterns") },
                        modifier = Modifier.testTag("garden_open_lanterns_chip"),
                    )
                }
            }

            if (!uiState.use2DGardenFallback) {
                // Interactive 3D-feel Canvas island
                item {
                    Surface(
                        shape = RoundedCornerShape(28.dp),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                        tonalElevation = 2.dp,
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Column {
                            InteractiveGardenCanvas(
                                milestones = visibleMilestones,
                                selectedId = uiState.selectedMilestoneId,
                                lighting = uiState.gardenLighting,
                                yaw = uiState.gardenYaw,
                                zoom = uiState.gardenZoom,
                                reducedMotion = uiState.reducedMotion,
                                onOrbit = onOrbit,
                                onSelectMilestone = onSelectMilestone,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .aspectRatio(4f / 3f)
                                    .semantics {
                                        contentDescription = "Interactive Kindness Garden island. Drag left or right to orbit, tap flowers to inspect milestones."
                                    }
                                    .testTag("garden_interactive_canvas"),
                            )
                            // Camera & Lighting control bar
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(MaterialTheme.colorScheme.surface)
                                    .padding(horizontal = 10.dp, vertical = 6.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Row(horizontalArrangement = Arrangement.spacedBy(2.dp)) {
                                    IconButton(
                                        onClick = { onZoom(-0.14f) },
                                        modifier = Modifier.testTag("garden_zoom_out_button"),
                                    ) {
                                        Icon(Icons.Outlined.ZoomOut, contentDescription = "Zoom out garden")
                                    }
                                    IconButton(
                                        onClick = { onZoom(0.14f) },
                                        modifier = Modifier.testTag("garden_zoom_in_button"),
                                    ) {
                                        Icon(Icons.Outlined.ZoomIn, contentDescription = "Zoom in garden")
                                    }
                                    IconButton(
                                        onClick = onResetCamera,
                                        modifier = Modifier.testTag("garden_reset_camera_button"),
                                    ) {
                                        Icon(Icons.Outlined.CenterFocusStrong, contentDescription = "Reset garden camera")
                                    }
                                }
                                Text(
                                    text = "Drag to orbit · Tap blooms",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                            }
                        }
                    }
                }

                // Lighting selector
                item {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Text("Atmosphere:", style = MaterialTheme.typography.labelMedium)
                        GardenLighting.entries.forEach { lighting ->
                            FilterChip(
                                selected = uiState.gardenLighting == lighting,
                                onClick = { onSetLighting(lighting) },
                                label = { Text(lighting.label) },
                                modifier = Modifier.testTag("garden_lighting_${lighting.name.lowercase()}"),
                            )
                        }
                    }
                }
            } else {
                // Accessible 2D Garden fallback grid
                item {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text(
                            text = "Accessible 2D Garden View",
                            style = MaterialTheme.typography.titleMedium,
                        )
                        visibleMilestones.forEach { milestone ->
                            GardenMilestoneRow(
                                milestone = milestone,
                                selected = milestone.id == uiState.selectedMilestoneId,
                                onClick = { onSelectMilestone(milestone.id) },
                            )
                        }
                    }
                }
            }

            // Selected Milestone Detail card
            selectedMilestone?.let { milestone ->
                item {
                    Surface(
                        shape = RoundedCornerShape(22.dp),
                        color = milestone.color.copy(alpha = 0.2f),
                        border = BorderStroke(1.5.dp, milestone.color),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("garden_selected_milestone_card"),
                    ) {
                        Row(
                            modifier = Modifier.padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(14.dp),
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(44.dp)
                                    .clip(CircleShape)
                                    .background(milestone.color),
                                contentAlignment = Alignment.Center,
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.Spa,
                                    contentDescription = null,
                                    tint = ForestInk,
                                )
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = if (milestone.unlocked) "${milestone.title} · Blooming" else "${milestone.title} · Seed",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = ForestInk,
                                )
                                Text(
                                    text = milestone.deedNote,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = ForestInk.copy(alpha = 0.85f),
                                )
                            }
                        }
                    }
                }
            }

            // Growth Progress Panel
            item {
                val ratio = if (personalTotal > 0) personalUnlocked.toFloat() / personalTotal else 0f
                Surface(
                    shape = RoundedCornerShape(24.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.Eco,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                            )
                            Column {
                                Text(
                                    text = "Your kindness is growing.",
                                    style = MaterialTheme.typography.titleMedium,
                                )
                                Text(
                                    text = "$personalUnlocked of $personalTotal personal plants blooming (demo)",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                            }
                        }
                        LinearProgressIndicator(
                            progress = { ratio },
                            color = BotanicalGreen,
                            trackColor = BotanicalGreenSoft,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(8.dp)
                                .clip(CircleShape),
                        )
                        Button(
                            onClick = { onNavigate(KinoraDestination.DEEDS) },
                            shape = RoundedCornerShape(16.dp),
                            modifier = Modifier.testTag("garden_complete_more_deeds_button"),
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.VolunteerActivism,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp),
                            )
                            Spacer(Modifier.width(8.dp))
                            Text("Complete a Good Deed to bloom more")
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun InteractiveGardenCanvas(
    milestones: List<GardenMilestone>,
    selectedId: String?,
    lighting: GardenLighting,
    yaw: Float,
    zoom: Float,
    reducedMotion: Boolean,
    onOrbit: (Float) -> Unit,
    onSelectMilestone: (String?) -> Unit,
    modifier: Modifier = Modifier,
) {
    var canvasSize by remember { mutableStateOf(IntSize.Zero) }
    val infinite = rememberInfiniteTransition(label = "garden_ambient")
    val driftPhase by if (!reducedMotion) {
        infinite.animateFloat(
            initialValue = 0f,
            targetValue = (Math.PI * 2.0).toFloat(),
            animationSpec = infiniteRepeatable(
                animation = tween(14000, easing = LinearEasing),
                repeatMode = RepeatMode.Restart,
            ),
            label = "garden_drift",
        )
    } else {
        remember { mutableStateOf(0f) }
    }

    val skyTop: Color
    val skyBottom: Color
    val sunColor: Color
    when (lighting) {
        GardenLighting.DAYLIGHT -> {
            skyTop = Color(0xFFD6EBF6)
            skyBottom = Ivory
            sunColor = Marigold
        }
        GardenLighting.SUNRISE -> {
            skyTop = Color(0xFFFAD8C8)
            skyBottom = Color(0xFFFFF4DC)
            sunColor = Coral
        }
        GardenLighting.SUNSET -> {
            skyTop = Color(0xFFCBC1EA)
            skyBottom = Color(0xFFFCE0D4)
            sunColor = Marigold
        }
    }

    fun projectList(w: Float, h: Float): List<ProjectedMilestone> {
        val cx = w * 0.5f
        val cy = h * 0.56f
        val radiusX = w * 0.34f * zoom
        val radiusZ = h * 0.145f * zoom
        val cosY = cos(yaw)
        val sinY = sin(yaw)
        return milestones.map { m ->
            val rx = m.xOffset * cosY - m.zOffset * sinY
            val rz = m.xOffset * sinY + m.zOffset * cosY
            ProjectedMilestone(
                milestone = m,
                screenX = cx + rx * radiusX,
                screenY = cy + rz * radiusZ,
                depthZ = rz,
            )
        }.sortedBy { it.depthZ }
    }

    Canvas(
        modifier = modifier
            .onSizeChanged { canvasSize = it }
            .pointerInput(Unit) {
                detectDragGestures { _, dragAmount ->
                    onOrbit(dragAmount.x * 0.008f)
                }
            }
            .pointerInput(milestones, yaw, zoom, canvasSize) {
                detectTapGestures { offset ->
                    val projected = projectList(canvasSize.width.toFloat(), canvasSize.height.toFloat())
                    val hit = projected.asReversed().firstOrNull { p ->
                        val headY = p.screenY - (if (p.milestone.unlocked) 52f else 18f) * p.milestone.heightScale * zoom
                        hypot(offset.x - p.screenX, offset.y - headY) <= 52f * zoom ||
                            hypot(offset.x - p.screenX, offset.y - p.screenY) <= 38f * zoom
                    }
                    onSelectMilestone(hit?.milestone?.id)
                }
            }
    ) {
        val w = size.width
        val h = size.height
        val cx = w * 0.5f
        val cy = h * 0.56f

        // Sky gradient
        drawRect(brush = Brush.verticalGradient(listOf(skyTop, skyBottom)))

        // Glowing sun disc
        val sunCenter = Offset(w * 0.78f, h * 0.22f)
        drawCircle(
            brush = Brush.radialGradient(
                listOf(sunColor.copy(alpha = 0.55f), Color.Transparent),
                center = sunCenter,
                radius = w * 0.26f,
            ),
            center = sunCenter,
            radius = w * 0.26f,
        )
        drawCircle(color = sunColor.copy(alpha = 0.9f), radius = w * 0.055f, center = sunCenter)

        // Soft fluffy sculpted clouds
        val cloudShift = if (!reducedMotion) sin(driftPhase) * 16f else 0f
        val c1x = w * 0.19f + cloudShift
        val c1y = h * 0.21f
        drawCircle(color = Color.White.copy(alpha = 0.85f), radius = w * 0.048f, center = Offset(c1x - w * 0.04f, c1y + 4f))
        drawCircle(color = Color.White.copy(alpha = 0.90f), radius = w * 0.062f, center = Offset(c1x, c1y - 8f))
        drawCircle(color = Color.White.copy(alpha = 0.85f), radius = w * 0.046f, center = Offset(c1x + w * 0.045f, c1y + 4f))
        drawRoundRect(
            color = Color.White.copy(alpha = 0.85f),
            topLeft = Offset(c1x - w * 0.075f, c1y - 2f),
            size = Size(w * 0.15f, h * 0.055f),
            cornerRadius = CornerRadius(40f, 40f),
        )

        val c2x = w * 0.61f - cloudShift * 0.7f
        val c2y = h * 0.14f
        drawCircle(color = Color.White.copy(alpha = 0.75f), radius = w * 0.036f, center = Offset(c2x - w * 0.03f, c2y + 3f))
        drawCircle(color = Color.White.copy(alpha = 0.80f), radius = w * 0.045f, center = Offset(c2x, c2y - 6f))
        drawCircle(color = Color.White.copy(alpha = 0.75f), radius = w * 0.034f, center = Offset(c2x + w * 0.034f, c2y + 3f))
        drawRoundRect(
            color = Color.White.copy(alpha = 0.75f),
            topLeft = Offset(c2x - w * 0.055f, c2y - 1f),
            size = Size(w * 0.11f, h * 0.042f),
            cornerRadius = CornerRadius(32f, 32f),
        )

        // Island dimensions
        val islandW = w * 0.78f * zoom
        val islandH = h * 0.28f * zoom
        val floatBob = if (!reducedMotion) sin(driftPhase * 2f) * 6f else 0f

        // Floating shadow below island
        drawOval(
            color = ForestInk.copy(alpha = 0.10f),
            topLeft = Offset(cx - islandW * 0.34f, cy + islandH * 0.82f),
            size = Size(islandW * 0.68f, islandH * 0.22f),
        )

        // Earthy underside sculptural cone
        val underside = Path().apply {
            moveTo(cx - islandW * 0.46f, cy + floatBob + islandH * 0.05f)
            cubicTo(
                cx - islandW * 0.32f, cy + floatBob + islandH * 0.82f,
                cx - islandW * 0.10f, cy + floatBob + islandH * 0.94f,
                cx, cy + floatBob + islandH * 0.90f,
            )
            cubicTo(
                cx + islandW * 0.14f, cy + floatBob + islandH * 0.94f,
                cx + islandW * 0.34f, cy + floatBob + islandH * 0.78f,
                cx + islandW * 0.46f, cy + floatBob + islandH * 0.05f,
            )
            close()
        }
        drawPath(
            path = underside,
            brush = Brush.verticalGradient(
                listOf(Color(0xFFCBBBA4), Color(0xFFA69682)),
                startY = cy + floatBob,
                endY = cy + floatBob + islandH,
            ),
        )

        // Soft sage lower rim
        drawOval(
            color = Color(0xFF72B590),
            topLeft = Offset(cx - islandW * 0.5f, cy + floatBob - islandH * 0.38f),
            size = Size(islandW, islandH * 0.95f),
        )

        // Main rolling botanical green top terrace
        drawOval(
            brush = Brush.radialGradient(
                listOf(Color(0xFFB5E0C5), BotanicalGreen),
                center = Offset(cx - islandW * 0.08f, cy + floatBob - islandH * 0.18f),
                radius = islandW * 0.6f,
            ),
            topLeft = Offset(cx - islandW * 0.5f, cy + floatBob - islandH * 0.48f),
            size = Size(islandW, islandH * 0.92f),
        )

        // Inner sunlit clearing ellipse
        drawOval(
            color = Ivory.copy(alpha = 0.34f),
            topLeft = Offset(cx - islandW * 0.28f, cy + floatBob - islandH * 0.28f),
            size = Size(islandW * 0.56f, islandH * 0.46f),
        )

        // Warm little stepping-stone pebbles for extra garden charm
        val pebbles = listOf(
            Triple(-0.22f, 0.08f, 13f),
            Triple(0.18f, 0.14f, 10f),
            Triple(-0.08f, 0.22f, 11f),
            Triple(0.28f, -0.06f, 8f),
        )
        pebbles.forEach { (pxOff, pyOff, pr) ->
            drawOval(
                color = Color(0xFFF3ECE0).copy(alpha = 0.85f),
                topLeft = Offset(cx + islandW * pxOff - pr * zoom, cy + floatBob + islandH * pyOff - pr * 0.45f * zoom),
                size = Size(pr * 2f * zoom, pr * 0.9f * zoom),
            )
        }

        // Tiny golden pollen specks twinkling gently in the warm breeze
        val sparkOffset = if (!reducedMotion) sin(driftPhase * 3f) * 8f else 0f
        listOf(
            Offset(cx - islandW * 0.36f, cy - islandH * 0.85f + sparkOffset),
            Offset(cx + islandW * 0.32f, cy - islandH * 1.05f - sparkOffset),
            Offset(cx + islandW * 0.08f, cy - islandH * 1.25f + sparkOffset * 0.6f),
            Offset(cx - islandW * 0.18f, cy - islandH * 0.68f - sparkOffset * 0.5f),
        ).forEachIndexed { idx, pt ->
            drawCircle(
                color = (if (idx % 2 == 0) Marigold else Color.White).copy(alpha = 0.72f),
                radius = (4f + (idx % 2) * 2f) * zoom,
                center = pt,
            )
        }

        // Depth-sorted plants & milestones
        val projected = projectList(w, h)
        projected.forEach { p ->
            val m = p.milestone
            val bx = p.screenX
            val by = p.screenY + floatBob
            val isSelected = m.id == selectedId

            // Ground shadow
            drawOval(
                color = ForestInk.copy(alpha = 0.14f),
                topLeft = Offset(bx - 16f * zoom, by - 4f * zoom),
                size = Size(32f * zoom, 10f * zoom),
            )

            if (isSelected) {
                drawCircle(
                    color = Color.White.copy(alpha = 0.8f),
                    radius = 24f * zoom,
                    center = Offset(bx, by - (if (m.unlocked) 50f else 14f) * m.heightScale * zoom),
                )
            }

            if (m.unlocked) {
                val stemHeight = 52f * m.heightScale * zoom
                val sway = if (!reducedMotion) sin(driftPhase * 2f + m.xOffset * 3f) * 4f else 0f
                val headCenter = Offset(bx + sway, by - stemHeight)

                // Stem
                drawLine(
                    color = ForestInk.copy(alpha = 0.72f),
                    start = Offset(bx, by),
                    end = headCenter,
                    strokeWidth = 6f * zoom,
                )

                // Two little rounded leaves
                drawOval(
                    color = Color(0xFF5FA57F),
                    topLeft = Offset(bx - 16f * zoom, by - stemHeight * 0.52f),
                    size = Size(16f * zoom, 9f * zoom),
                )
                drawOval(
                    color = Color(0xFF5FA57F),
                    topLeft = Offset(bx + 2f * zoom, by - stemHeight * 0.36f),
                    size = Size(16f * zoom, 9f * zoom),
                )

                // Sculpted petals
                val petalRadius = (if (m.id == "gm_center") 24f else 18f) * m.heightScale * zoom
                val step = 360f / m.petalCount
                for (i in 0 until m.petalCount) {
                    rotate(degrees = i * step + 15f, pivot = headCenter) {
                        val pPath = Path().apply {
                            moveTo(headCenter.x, headCenter.y - 2f)
                            cubicTo(
                                headCenter.x - petalRadius * 0.55f, headCenter.y - petalRadius * 0.35f,
                                headCenter.x - petalRadius * 0.5f, headCenter.y - petalRadius,
                                headCenter.x, headCenter.y - petalRadius * 1.15f,
                            )
                            cubicTo(
                                headCenter.x + petalRadius * 0.5f, headCenter.y - petalRadius,
                                headCenter.x + petalRadius * 0.55f, headCenter.y - petalRadius * 0.35f,
                                headCenter.x, headCenter.y - 2f,
                            )
                            close()
                        }
                        drawPath(path = pPath, color = m.color)
                    }
                }
                // Warm ivory center opening
                drawCircle(color = Ivory, radius = 6f * m.heightScale * zoom, center = headCenter)
                drawCircle(color = Marigold, radius = 3.2f * m.heightScale * zoom, center = headCenter)
            } else {
                // Dormant clay seed waiting to bloom
                drawOval(
                    color = m.color.copy(alpha = 0.55f),
                    topLeft = Offset(bx - 10f * zoom, by - 14f * zoom),
                    size = Size(20f * zoom, 16f * zoom),
                )
                drawOval(
                    color = Color.White.copy(alpha = 0.45f),
                    topLeft = Offset(bx - 5f * zoom, by - 11f * zoom),
                    size = Size(7f * zoom, 5f * zoom),
                )
            }
        }

        // Gentle orbiting butterflies / petals when motion is enabled
        if (!reducedMotion) {
            val colors = listOf(Coral, Marigold, Lilac, SkyBlue)
            for (i in 0 until 4) {
                val angle = driftPhase + i * 1.6f
                val px = cx + cos(angle) * islandW * 0.42f
                val py = cy - islandH * 0.58f + sin(angle * 2f) * 18f
                rotate(degrees = angle * 50f, pivot = Offset(px, py)) {
                    drawOval(
                        color = colors[i % colors.size].copy(alpha = 0.8f),
                        topLeft = Offset(px - 6f, py - 4f),
                        size = Size(12f, 8f),
                    )
                }
            }
        }
    }
}

@Composable
private fun GardenMilestoneRow(
    milestone: GardenMilestone,
    selected: Boolean,
    onClick: () -> Unit,
) {
    Surface(
        shape = RoundedCornerShape(20.dp),
        color = if (selected) milestone.color.copy(alpha = 0.22f) else MaterialTheme.colorScheme.surface,
        border = BorderStroke(
            width = if (selected) 2.dp else 1.dp,
            color = if (selected) ForestInk else MaterialTheme.colorScheme.outline,
        ),
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .clickable(onClick = onClick),
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(if (milestone.unlocked) milestone.color else milestone.color.copy(alpha = 0.35f)),
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    imageVector = Icons.Outlined.Spa,
                    contentDescription = null,
                    tint = ForestInk,
                    modifier = Modifier.size(20.dp),
                )
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = milestone.title,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.SemiBold,
                )
                Text(
                    text = milestone.deedNote,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
            Text(
                text = if (milestone.unlocked) "Blooming" else "Seed",
                style = MaterialTheme.typography.labelSmall,
                color = if (milestone.unlocked) ForestInk else MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}
