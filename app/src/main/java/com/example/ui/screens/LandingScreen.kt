package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowForward
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.CardGiftcard
import androidx.compose.material.icons.outlined.Eco
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.Forum
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.Mood
import androidx.compose.material.icons.outlined.PersonOutline
import androidx.compose.material.icons.outlined.Spa
import androidx.compose.material.icons.outlined.VolunteerActivism
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.model.KinoraDestination
import com.example.model.KinoraUiState
import com.example.ui.components.DemoModeBanner
import com.example.ui.components.FloatingPetalsCanvas
import com.example.ui.components.KinoraBrandLockup
import com.example.ui.components.KinoraRasterImage
import com.example.ui.components.kinoraSunlitBackdrop
import com.example.ui.theme.BotanicalGreen
import com.example.ui.theme.BotanicalGreenSoft
import com.example.ui.theme.BotanicalGreenWhisper
import com.example.ui.theme.Coral
import com.example.ui.theme.CoralSoft
import com.example.ui.theme.ForestInk
import com.example.ui.theme.Ivory
import com.example.ui.theme.IvoryWarm
import com.example.ui.theme.Lilac
import com.example.ui.theme.LilacSoft
import com.example.ui.theme.Marigold
import com.example.ui.theme.MarigoldSoft
import com.example.ui.theme.MarigoldWhisper
import com.example.ui.theme.MeadowGreen
import com.example.ui.theme.SkyBlue
import com.example.ui.theme.SkyBlueSoft
import kotlinx.coroutines.launch

private data class FeatureShowcaseItem(
    val title: String,
    val description: String,
    val accent: Color,
    val container: Color,
    val icon: ImageVector,
    val destination: KinoraDestination,
    val openMoodDirectly: Boolean = false,
)

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun LandingScreen(
    uiState: KinoraUiState,
    onExplore: () -> Unit,
    onNavigate: (KinoraDestination) -> Unit,
    onOpenMoodSpace: () -> Unit,
    onOpenSignInDemo: () -> Unit,
    onOpenCrisis: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val listState = rememberLazyListState()
    val scope = rememberCoroutineScope()

    var heroTiltX by remember { mutableFloatStateOf(0f) }
    var heroTiltY by remember { mutableFloatStateOf(0f) }

    val values = remember {
        listOf(
            "Feel Better" to Icons.Outlined.Mood,
            "Connect" to Icons.Outlined.Forum,
            "Do Good" to Icons.Outlined.VolunteerActivism,
            "Earn Rewards" to Icons.Outlined.CardGiftcard,
            "Grow Your Garden" to Icons.Outlined.Eco,
        )
    }

    val steps = remember {
        listOf(
            Triple("1", "Check in", "Choose how you feel — or skip entirely. Mood input is always voluntary."),
            Triple("2", "Find your space", "Explore calm stories tuned to your choice, or join a supportive peer room."),
            Triple("3", "Do a good deed", "Encourage, listen, or share something genuinely helpful."),
            Triple("4", "Watch kindness grow", "Earn eligible demo Good Points and bloom flowers in your Kindness Garden."),
        )
    }

    val features = remember {
        listOf(
            FeatureShowcaseItem(
                title = "Mood Space",
                description = "A calm, voluntary check-in that never diagnoses or pressures you.",
                accent = Coral,
                container = CoralSoft,
                icon = Icons.Outlined.Mood,
                destination = KinoraDestination.HOME,
                openMoodDirectly = true,
            ),
            FeatureShowcaseItem(
                title = "The Good Feed",
                description = "Uplifting stories, small wins, and gentle perspective with no outrage bait.",
                accent = SkyBlue,
                container = SkyBlueSoft,
                icon = Icons.Outlined.FavoriteBorder,
                destination = KinoraDestination.HOME,
            ),
            FeatureShowcaseItem(
                title = "Talk to Someone",
                description = "Anonymous demo peer rooms with listener-first prompts and clear safety rules.",
                accent = Lilac,
                container = LilacSoft,
                icon = Icons.Outlined.Forum,
                destination = KinoraDestination.COMMUNITY,
            ),
            FeatureShowcaseItem(
                title = "Good Deeds & Points",
                description = "Complete constructive acts, earn illustrative GP, and preview partner vouchers.",
                accent = Marigold,
                container = MarigoldSoft,
                icon = Icons.Outlined.CardGiftcard,
                destination = KinoraDestination.DEEDS,
            ),
            FeatureShowcaseItem(
                title = "My Kindness Garden",
                description = "An interactive botanical island where each good deed helps a flower bloom.",
                accent = BotanicalGreen,
                container = BotanicalGreenSoft,
                icon = Icons.Outlined.Spa,
                destination = KinoraDestination.GARDEN,
            ),
        )
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .kinoraSunlitBackdrop(),
        contentAlignment = Alignment.TopCenter,
    ) {
        LazyColumn(
            state = listState,
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 780.dp),
            contentPadding = PaddingValues(bottom = 36.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp),
        ) {
            // Sticky-style clean header
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp, vertical = 14.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    KinoraBrandLockup()
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        TextButton(
                            onClick = onOpenSignInDemo,
                            modifier = Modifier.testTag("landing_signin_button"),
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.PersonOutline,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp),
                            )
                            Spacer(Modifier.width(4.dp))
                            Text(if (uiState.isSignedInDemo) uiState.demoProfileAlias else "Demo sign in")
                        }
                        IconButton(
                            onClick = { onNavigate(KinoraDestination.ABOUT) },
                            modifier = Modifier.testTag("landing_about_button"),
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.Info,
                                contentDescription = "About KINORA philosophy and safety",
                            )
                        }
                    }
                }
            }

            // Hero section
            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                ) {
                    Surface(
                        shape = CircleShape,
                        color = BotanicalGreenSoft,
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.AutoAwesome,
                                contentDescription = null,
                                tint = ForestInk,
                                modifier = Modifier.size(14.dp),
                            )
                            Text(
                                text = stringResource(R.string.tagline),
                                style = MaterialTheme.typography.labelMedium,
                                color = ForestInk,
                            )
                        }
                    }

                    Text(
                        text = stringResource(R.string.campaign_line),
                        style = MaterialTheme.typography.displayLarge,
                        color = MaterialTheme.colorScheme.onBackground,
                    )

                    Text(
                        text = "Feel better. Connect with people. Do good. Let kindness lead the way.",
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )

                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        Button(
                            onClick = onExplore,
                            shape = RoundedCornerShape(18.dp),
                            contentPadding = PaddingValues(horizontal = 24.dp, vertical = 14.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = MaterialTheme.colorScheme.primary,
                                contentColor = MaterialTheme.colorScheme.onPrimary,
                            ),
                            modifier = Modifier.testTag("hero_explore_button"),
                        ) {
                            Text(
                                text = stringResource(R.string.cta_explore_kinora),
                                style = MaterialTheme.typography.labelLarge,
                            )
                            Spacer(Modifier.width(8.dp))
                            Icon(
                                imageVector = Icons.AutoMirrored.Outlined.ArrowForward,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp),
                            )
                        }

                        OutlinedButton(
                            onClick = {
                                scope.launch { listState.animateScrollToItem(index = 4) }
                            },
                            shape = RoundedCornerShape(18.dp),
                            contentPadding = PaddingValues(horizontal = 20.dp, vertical = 14.dp),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                            modifier = Modifier.testTag("hero_how_it_works_button"),
                        ) {
                            Text(stringResource(R.string.cta_see_how_it_works))
                        }
                    }

                    Spacer(Modifier.height(4.dp))

                    // Interactive 3D-feel botanical landscape card
                    Surface(
                        shape = RoundedCornerShape(28.dp),
                        color = Ivory,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                        tonalElevation = 2.dp,
                        modifier = Modifier
                            .fillMaxWidth()
                            .pointerInput(uiState.reducedMotion) {
                                if (!uiState.reducedMotion) {
                                    detectDragGestures(
                                        onDragEnd = {
                                            heroTiltX = 0f
                                            heroTiltY = 0f
                                        },
                                        onDragCancel = {
                                            heroTiltX = 0f
                                            heroTiltY = 0f
                                        },
                                        onDrag = { _, dragAmount ->
                                            heroTiltY = (heroTiltY + dragAmount.x * 0.03f).coerceIn(-6f, 6f)
                                            heroTiltX = (heroTiltX - dragAmount.y * 0.03f).coerceIn(-5f, 5f)
                                        },
                                    )
                                }
                            }
                            .graphicsLayer {
                                if (!uiState.reducedMotion) {
                                    rotationY = heroTiltY
                                    rotationX = heroTiltX
                                    cameraDistance = 12f * density
                                }
                            },
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .aspectRatio(16f / 10f)
                        ) {
                            KinoraRasterImage(
                                drawableRes = R.drawable.img_hero_landscape,
                                contentDescription = stringResource(R.string.hero_image_description),
                                modifier = Modifier.fillMaxSize(),
                            )
                            FloatingPetalsCanvas(
                                reducedMotion = uiState.reducedMotion,
                                modifier = Modifier.fillMaxSize(),
                                petalCount = 7,
                            )

                            // Floating translucent product benefit chips
                            Surface(
                                shape = RoundedCornerShape(16.dp),
                                color = Color.White.copy(alpha = 0.88f),
                                border = BorderStroke(1.dp, Color.White),
                                modifier = Modifier
                                    .align(Alignment.TopStart)
                                    .padding(12.dp),
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(8.dp)
                                            .clip(CircleShape)
                                            .background(BotanicalGreen)
                                    )
                                    Text(
                                        text = "Kindness grows here",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = ForestInk,
                                    )
                                }
                            }

                            Surface(
                                shape = RoundedCornerShape(16.dp),
                                color = Color.White.copy(alpha = 0.90f),
                                border = BorderStroke(1.dp, Color.White),
                                modifier = Modifier
                                    .align(Alignment.BottomEnd)
                                    .padding(12.dp),
                            ) {
                                Text(
                                    text = "${uiState.goodPointsBalance} GP preview · ${uiState.gardenMilestones.count { it.unlocked && !it.isCommunityOnly }} blooms",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = ForestInk,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp),
                                )
                            }
                        }
                    }

                    DemoModeBanner()
                }
            }

            // Trust / Value Strip
            item {
                val valueTints = remember {
                    listOf(CoralSoft, SkyBlueSoft, MarigoldSoft, LilacSoft, BotanicalGreenSoft)
                }
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 20.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    items(values.size) { index ->
                        val (label, icon) = values[index]
                        Surface(
                            shape = CircleShape,
                            color = valueTints[index % valueTints.size],
                            border = BorderStroke(1.dp, Color.White.copy(alpha = 0.85f)),
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 15.dp, vertical = 10.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                            ) {
                                Icon(
                                    imageVector = icon,
                                    contentDescription = null,
                                    tint = ForestInk,
                                    modifier = Modifier.size(17.dp),
                                )
                                Text(
                                    text = label,
                                    style = MaterialTheme.typography.labelLarge,
                                    color = ForestInk,
                                )
                            }
                        }
                    }
                }
            }

            // How it works (index 4 for smooth scroll target)
            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp),
                ) {
                    Text(
                        text = "How KINORA works",
                        style = MaterialTheme.typography.headlineLarge,
                        color = MaterialTheme.colorScheme.onBackground,
                    )
                    Text(
                        text = "Four gentle steps designed to interrupt harsh loops without keeping you hooked.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )

                    steps.forEachIndexed { idx, (number, title, body) ->
                        val tint = when (idx) {
                            0 -> CoralSoft
                            1 -> SkyBlueSoft
                            2 -> MarigoldSoft
                            else -> BotanicalGreenSoft
                        }
                        Surface(
                            shape = RoundedCornerShape(22.dp),
                            color = MaterialTheme.colorScheme.surface,
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                            modifier = Modifier.fillMaxWidth(),
                        ) {
                            Row(
                                modifier = Modifier.padding(16.dp),
                                horizontalArrangement = Arrangement.spacedBy(14.dp),
                                verticalAlignment = Alignment.Top,
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(38.dp)
                                        .clip(CircleShape)
                                        .background(tint),
                                    contentAlignment = Alignment.Center,
                                ) {
                                    Text(
                                        text = number,
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = ForestInk,
                                    )
                                }
                                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                    Text(
                                        text = title,
                                        style = MaterialTheme.typography.titleMedium,
                                        color = MaterialTheme.colorScheme.onSurface,
                                    )
                                    Text(
                                        text = body,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Feature Showcase cards
            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp),
                ) {
                    Text(
                        text = "Explore the interactive demo",
                        style = MaterialTheme.typography.headlineLarge,
                        color = MaterialTheme.colorScheme.onBackground,
                    )
                    features.forEach { feature ->
                        Surface(
                            shape = RoundedCornerShape(24.dp),
                            color = MaterialTheme.colorScheme.surface,
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(24.dp))
                                .clickable {
                                    if (feature.openMoodDirectly) {
                                        onNavigate(KinoraDestination.HOME)
                                        onOpenMoodSpace()
                                    } else {
                                        onNavigate(feature.destination)
                                    }
                                }
                                .testTag("feature_card_${feature.title.lowercase().replace(" ", "_")}"),
                        ) {
                            Row(
                                modifier = Modifier.padding(18.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(16.dp),
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(54.dp)
                                        .clip(RoundedCornerShape(18.dp))
                                        .background(feature.container),
                                    contentAlignment = Alignment.Center,
                                ) {
                                    Icon(
                                        imageVector = feature.icon,
                                        contentDescription = null,
                                        tint = ForestInk,
                                        modifier = Modifier.size(26.dp),
                                    )
                                }
                                Column(
                                    modifier = Modifier.weight(1f),
                                    verticalArrangement = Arrangement.spacedBy(4.dp),
                                ) {
                                    Text(
                                        text = feature.title,
                                        style = MaterialTheme.typography.titleMedium,
                                        color = MaterialTheme.colorScheme.onSurface,
                                    )
                                    Text(
                                        text = feature.description,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    )
                                }
                                Icon(
                                    imageVector = Icons.AutoMirrored.Outlined.ArrowForward,
                                    contentDescription = "Explore ${feature.title}",
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(20.dp),
                                )
                            }
                        }
                    }
                }
            }

            // Closing Blossom CTA
            item {
                Surface(
                    shape = RoundedCornerShape(30.dp),
                    color = IvoryWarm,
                    border = BorderStroke(1.dp, Color.White.copy(alpha = 0.8f)),
                    tonalElevation = 1.dp,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp),
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(
                                Brush.verticalGradient(
                                    listOf(MarigoldWhisper, BotanicalGreenWhisper, BotanicalGreenSoft.copy(alpha = 0.78f))
                                )
                            )
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(14.dp),
                    ) {
                        KinoraRasterImage(
                            drawableRes = R.drawable.img_closing_blossom,
                            contentDescription = stringResource(R.string.closing_blossom_description),
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .fillMaxWidth()
                                .aspectRatio(16f / 9f)
                                .clip(RoundedCornerShape(22.dp)),
                        )
                        Text(
                            text = "A little kindness changes everything.",
                            style = MaterialTheme.typography.headlineMedium,
                            color = ForestInk,
                            textAlign = TextAlign.Center,
                        )
                        Text(
                            text = "You don't have to explain everything to be heard.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = ForestInk.copy(alpha = 0.8f),
                            textAlign = TextAlign.Center,
                        )
                        Button(
                            onClick = onExplore,
                            shape = RoundedCornerShape(18.dp),
                            contentPadding = PaddingValues(horizontal = 28.dp, vertical = 14.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = MeadowGreen,
                                contentColor = Color.White,
                            ),
                            modifier = Modifier.testTag("closing_step_into_kinora_button"),
                        ) {
                            Text(stringResource(R.string.cta_step_into_kinora))
                        }
                    }
                }
            }

            // Footer
            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 24.dp, vertical = 8.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    KinoraBrandLockup(logoSize = 22.dp)
                    Text(
                        text = "Working brand showcase · Local simulated data only",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center,
                    )
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp),
                    ) {
                        TextButton(onClick = { onNavigate(KinoraDestination.ABOUT) }) {
                            Text("Safety & principles")
                        }
                        TextButton(onClick = onOpenCrisis) {
                            Text("Crisis support")
                        }
                        TextButton(onClick = { onNavigate(KinoraDestination.GARDEN) }) {
                            Text("Kindness Garden")
                        }
                    }
                    Text(
                        text = "© 2026 KINORA concept preview",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.75f),
                        fontSize = 11.sp,
                    )
                }
            }
        }
    }
}
