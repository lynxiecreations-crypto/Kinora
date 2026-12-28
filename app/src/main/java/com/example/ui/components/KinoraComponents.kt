package com.example.ui.components

import android.provider.Settings
import androidx.annotation.DrawableRes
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
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.Flag
import androidx.compose.material.icons.outlined.HealthAndSafety
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.PersonOutline
import androidx.compose.material.icons.outlined.Spa
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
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
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.R
import com.example.ui.theme.BotanicalGreen
import com.example.ui.theme.BotanicalGreenSoft
import com.example.ui.theme.BotanicalGreenWhisper
import com.example.ui.theme.Coral
import com.example.ui.theme.CoralWhisper
import com.example.ui.theme.ForestInk
import com.example.ui.theme.ForestNight
import com.example.ui.theme.ForestNightSurface
import com.example.ui.theme.FrauncesFontFamily
import com.example.ui.theme.Ivory
import com.example.ui.theme.Lilac
import com.example.ui.theme.Marigold
import com.example.ui.theme.MarigoldWhisper
import com.example.ui.theme.MeadowGreen
import com.example.ui.theme.SkyBlue
import com.example.ui.theme.SkyBlueWhisper
import kotlin.math.sin

@Composable
fun Modifier.kinoraSunlitBackdrop(): Modifier {
    val isDark = isSystemInDarkTheme()
    return this.drawBehind {
        if (isDark) {
            drawRect(
                brush = Brush.verticalGradient(listOf(ForestNight, ForestNightSurface))
            )
        } else {
            drawRect(color = Ivory)
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(BotanicalGreenWhisper.copy(alpha = 0.95f), Color.Transparent),
                    center = Offset(size.width * 0.88f, size.height * 0.08f),
                    radius = size.maxDimension * 0.55f,
                ),
                center = Offset(size.width * 0.88f, size.height * 0.08f),
                radius = size.maxDimension * 0.55f,
            )
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(MarigoldWhisper.copy(alpha = 0.85f), Color.Transparent),
                    center = Offset(size.width * 0.12f, size.height * 0.34f),
                    radius = size.maxDimension * 0.46f,
                ),
                center = Offset(size.width * 0.12f, size.height * 0.34f),
                radius = size.maxDimension * 0.46f,
            )
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(CoralWhisper.copy(alpha = 0.72f), Color.Transparent),
                    center = Offset(size.width * 0.85f, size.height * 0.86f),
                    radius = size.maxDimension * 0.50f,
                ),
                center = Offset(size.width * 0.85f, size.height * 0.86f),
                radius = size.maxDimension * 0.50f,
            )
        }
    }
}

@Composable
fun isSystemReducedMotion(): Boolean {
    val context = LocalContext.current
    return remember(context) {
        val scale = try {
            Settings.Global.getFloat(
                context.contentResolver,
                Settings.Global.ANIMATOR_DURATION_SCALE,
                1f,
            )
        } catch (_: Exception) {
            1f
        }
        scale == 0f
    }
}

/**
 * Custom four-petal KINORA brand emblem representing kindness,
 * emotional growth, connection, and hope around a crisp open center.
 */
@Composable
fun KinoraLogoMark(
    modifier: Modifier = Modifier,
    size: Dp = 28.dp,
    monochromeColor: Color? = null,
) {
    val description = stringResource(R.string.logo_content_description)
    Canvas(
        modifier = modifier
            .size(size)
            .semantics { contentDescription = description }
    ) {
        val w = this.size.width
        val h = this.size.height
        val cx = w / 2f
        val cy = h / 2f
        val petalLen = w * 0.42f
        val petalHalfW = w * 0.21f
        val centerGap = w * 0.055f

        val colors = listOf(
            monochromeColor ?: BotanicalGreen,
            monochromeColor ?: Marigold,
            monochromeColor ?: Coral,
            monochromeColor ?: Lilac,
        )
        val angles = listOf(-45f, 45f, 135f, 225f)

        angles.forEachIndexed { idx, angle ->
            rotate(degrees = angle, pivot = Offset(cx, cy)) {
                val path = Path().apply {
                    moveTo(cx, cy - centerGap)
                    cubicTo(
                        cx - petalHalfW, cy - centerGap - petalLen * 0.25f,
                        cx - petalHalfW * 1.1f, cy - centerGap - petalLen * 0.85f,
                        cx, cy - centerGap - petalLen,
                    )
                    cubicTo(
                        cx + petalHalfW * 1.1f, cy - centerGap - petalLen * 0.85f,
                        cx + petalHalfW, cy - centerGap - petalLen * 0.25f,
                        cx, cy - centerGap,
                    )
                    close()
                }
                drawPath(path = path, color = colors[idx])
            }
        }
    }
}

@Composable
fun KinoraBrandLockup(
    modifier: Modifier = Modifier,
    logoSize: Dp = 28.dp,
    textColor: Color = MaterialTheme.colorScheme.onBackground,
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        KinoraLogoMark(size = logoSize)
        Text(
            text = "KINORA",
            fontFamily = FrauncesFontFamily,
            fontWeight = FontWeight.SemiBold,
            fontSize = 19.sp,
            letterSpacing = 1.6.sp,
            color = textColor,
        )
    }
}

@Composable
fun KinoraRasterImage(
    @DrawableRes drawableRes: Int,
    contentDescription: String,
    modifier: Modifier = Modifier,
    contentScale: ContentScale = ContentScale.Crop,
) {
    val previewPainter = if (LocalInspectionMode.current) {
        painterResource(drawableRes)
    } else {
        null
    }
    AsyncImage(
        model = drawableRes,
        contentDescription = contentDescription,
        placeholder = previewPainter,
        error = previewPainter,
        contentScale = contentScale,
        modifier = modifier,
    )
}

@Composable
fun DemoModeBanner(
    modifier: Modifier = Modifier,
    compactText: String = stringResource(R.string.demo_mode_banner),
) {
    val isDark = isSystemInDarkTheme()
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        color = if (isDark) MaterialTheme.colorScheme.surfaceVariant else SkyBlueWhisper,
        border = BorderStroke(
            1.dp,
            if (isDark) MaterialTheme.colorScheme.outline else SkyBlue.copy(alpha = 0.45f),
        ),
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Icon(
                imageVector = Icons.Outlined.Spa,
                contentDescription = null,
                tint = if (isDark) BotanicalGreen else MeadowGreen,
                modifier = Modifier.size(17.dp),
            )
            Text(
                text = compactText,
                style = MaterialTheme.typography.bodySmall,
                color = if (isDark) MaterialTheme.colorScheme.onSurfaceVariant else ForestInk.copy(alpha = 0.88f),
            )
        }
    }
}

@Composable
fun SafetyNoticeCard(
    onOpenCrisisResources: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val isDark = isSystemInDarkTheme()
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        color = if (isDark) MaterialTheme.colorScheme.surfaceVariant else BotanicalGreenWhisper,
        border = BorderStroke(
            1.dp,
            if (isDark) MaterialTheme.colorScheme.outline else BotanicalGreen.copy(alpha = 0.45f),
        ),
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Icon(
                    imageVector = Icons.Outlined.HealthAndSafety,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(20.dp),
                )
                Text(
                    text = "Peer space, not professional care",
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface,
                )
            }
            Text(
                text = stringResource(R.string.safety_peer_notice),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            TextButton(
                onClick = onOpenCrisisResources,
                modifier = Modifier.testTag("open_crisis_resources_button"),
            ) {
                Icon(
                    imageVector = Icons.Outlined.FavoriteBorder,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp),
                )
                Spacer(Modifier.width(6.dp))
                Text("View crisis & support guidance")
            }
        }
    }
}

/**
 * Lightweight ambient drifting petals that pause automatically when reduced motion is active.
 */
@Composable
fun FloatingPetalsCanvas(
    reducedMotion: Boolean,
    modifier: Modifier = Modifier,
    petalCount: Int = 7,
) {
    if (reducedMotion) return
    val infinite = rememberInfiniteTransition(label = "petals")
    val phase by infinite.animateFloat(
        initialValue = 0f,
        targetValue = (Math.PI * 2.0).toFloat(),
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 16000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart,
        ),
        label = "petal_phase",
    )
    val palette = remember { listOf(Coral, Marigold, Lilac, SkyBlue, BotanicalGreen) }

    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        if (w <= 0f || h <= 0f) return@Canvas
        for (i in 0 until petalCount) {
            val seed = i * 1.37f
            val baseX = ((i + 0.5f) / petalCount) * w
            val swayX = sin(phase + seed) * (w * 0.035f)
            val driftY = ((phase / (Math.PI.toFloat() * 2f) + i * 0.19f) % 1f) * h
            val cx = baseX + swayX
            val cy = driftY
            val petalSize = 10f + (i % 3) * 4f
            rotate(degrees = (phase * 36f + i * 50f), pivot = Offset(cx, cy)) {
                val p = Path().apply {
                    moveTo(cx, cy - petalSize)
                    cubicTo(cx + petalSize * 0.8f, cy - petalSize * 0.4f, cx + petalSize * 0.7f, cy + petalSize * 0.6f, cx, cy + petalSize)
                    cubicTo(cx - petalSize * 0.7f, cy + petalSize * 0.6f, cx - petalSize * 0.8f, cy - petalSize * 0.4f, cx, cy - petalSize)
                    close()
                }
                drawPath(path = p, color = palette[i % palette.size].copy(alpha = 0.48f))
            }
        }
    }
}

@Composable
fun ReportDialog(
    targetLabel: String,
    onDismiss: () -> Unit,
    onSubmit: (String) -> Unit,
) {
    val reasons = listOf(
        "Harassment or unkind pressure",
        "Unsafe or harmful advice",
        "Sharing personal contact details",
        "Spam or manipulation",
    )
    var selected by remember { mutableStateOf(reasons.first()) }

    AlertDialog(
        onDismissRequest = onDismiss,
        icon = {
            Icon(
                imageVector = Icons.Outlined.Flag,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.error,
            )
        },
        title = { Text("Report in demo mode") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = "Reporting '$targetLabel'. This is a simulated moderation flow — no external report is sent.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                Spacer(Modifier.height(4.dp))
                reasons.forEach { reason ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .clickable { selected = reason }
                            .padding(vertical = 4.dp, horizontal = 4.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        RadioButton(selected = selected == reason, onClick = { selected = reason })
                        Spacer(Modifier.width(6.dp))
                        Text(text = reason, style = MaterialTheme.typography.bodyMedium)
                    }
                }
            }
        },
        confirmButton = {
            Button(
                onClick = { onSubmit(selected) },
                modifier = Modifier.testTag("submit_report_button"),
            ) {
                Text("Log demo report")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel")
            }
        },
    )
}

@Composable
fun CrisisSupportDialog(onDismiss: () -> Unit) {
    AlertDialog(
        onDismissRequest = onDismiss,
        icon = {
            Icon(
                imageVector = Icons.Outlined.HealthAndSafety,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
            )
        },
        title = { Text("Support & emergency help") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text(
                    text = "If you feel unsafe or in immediate danger, please contact your local emergency services or reach out to someone you trust right away.",
                    style = MaterialTheme.typography.bodyMedium,
                )
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = BotanicalGreenSoft,
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp),
                    ) {
                        Text(
                            text = "Examples of free, confidential support",
                            style = MaterialTheme.typography.labelLarge,
                            color = ForestInk,
                        )
                        Text(
                            text = "• US & Canada: Call or text 988\n• UK: Call 111 or Samaritans at 116 123\n• Everywhere else: findahelpline.com",
                            style = MaterialTheme.typography.bodySmall,
                            color = ForestInk,
                        )
                    }
                }
                Text(
                    text = "KINORA is a peer-kindness showcase and does not replace trained clinical care.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        },
        confirmButton = {
            Button(onClick = onDismiss, modifier = Modifier.testTag("close_crisis_dialog_button")) {
                Text("Close")
            }
        },
    )
}

@Composable
fun SignInDemoDialog(
    isSignedIn: Boolean,
    currentAlias: String,
    onDismiss: () -> Unit,
    onConfirmAlias: (String) -> Unit,
    onSignOut: () -> Unit,
) {
    var aliasInput by remember(currentAlias) { mutableStateOf(currentAlias) }

    AlertDialog(
        onDismissRequest = onDismiss,
        icon = {
            Icon(
                imageVector = Icons.Outlined.PersonOutline,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
            )
        },
        title = { Text(if (isSignedIn) "Demo session active" else "Anonymous demo session") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text(
                    text = "No email, password, or phone number required. Choose a temporary display alias for this local preview.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                OutlinedTextField(
                    value = aliasInput,
                    onValueChange = { aliasInput = it.take(24) },
                    label = { Text("Anonymous alias") },
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("demo_alias_input"),
                )
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf("Willow Leaf", "Amber Wren", "Cloud Cedar").forEach { suggestion ->
                        Surface(
                            shape = CircleShape,
                            color = MaterialTheme.colorScheme.surfaceVariant,
                            modifier = Modifier
                                .clip(CircleShape)
                                .clickable { aliasInput = suggestion }
                        ) {
                            Text(
                                text = suggestion,
                                style = MaterialTheme.typography.labelSmall,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                            )
                        }
                    }
                }
            }
        },
        confirmButton = {
            Button(
                onClick = { onConfirmAlias(aliasInput) },
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary),
                modifier = Modifier.testTag("confirm_demo_signin_button"),
            ) {
                Text(if (isSignedIn) "Update alias" else "Enter demo")
            }
        },
        dismissButton = {
            if (isSignedIn) {
                OutlinedButton(onClick = onSignOut) {
                    Text("Sign out")
                }
            } else {
                TextButton(onClick = onDismiss) {
                    Text("Cancel")
                }
            }
        },
    )
}
