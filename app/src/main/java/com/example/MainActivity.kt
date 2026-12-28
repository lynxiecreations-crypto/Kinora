package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Eco
import androidx.compose.material.icons.filled.Forum
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.VolunteerActivism
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.Eco
import androidx.compose.material.icons.outlined.Forum
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.VolunteerActivism
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.model.KinoraDestination
import com.example.ui.components.CrisisSupportDialog
import com.example.ui.components.KinoraLogoMark
import com.example.ui.components.ReportDialog
import com.example.ui.components.SignInDemoDialog
import com.example.ui.components.isSystemReducedMotion
import com.example.ui.screens.AboutScreen
import com.example.ui.screens.CommunityScreen
import com.example.ui.screens.DeedsRewardsScreen
import com.example.ui.screens.GardenScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.LandingScreen
import com.example.ui.screens.LanternsScreen
import com.example.ui.screens.MoodSpaceSheet
import com.example.ui.theme.BotanicalGreenSoft
import com.example.ui.theme.ForestInk
import com.example.ui.theme.KinoraTheme
import com.example.viewmodel.KinoraViewModel

private data class NavTab(
    val destination: KinoraDestination,
    val label: String,
    val icon: ImageVector,
    val selectedIcon: ImageVector,
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            KinoraTheme {
                KinoraApp()
            }
        }
    }
}

@Composable
private fun KinoraApp(viewModel: KinoraViewModel = viewModel()) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }
    val systemReducedMotion = isSystemReducedMotion()
    val context = LocalContext.current

    LaunchedEffect(systemReducedMotion) {
        if (systemReducedMotion) {
            viewModel.setReducedMotion(true)
        }
    }

    LaunchedEffect(uiState.snackbarMessage) {
        val message = uiState.snackbarMessage
        if (message != null) {
            snackbarHostState.showSnackbar(message)
            viewModel.clearSnackbar()
        }
    }

    BackHandler(enabled = uiState.currentDestination != KinoraDestination.LANDING || uiState.activeRoomId != null) {
        viewModel.navigateBack()
    }

    val navTabs = remember {
        listOf(
            NavTab(KinoraDestination.HOME, "Home", Icons.Outlined.Home, Icons.Filled.Home),
            NavTab(KinoraDestination.COMMUNITY, "Community", Icons.Outlined.Forum, Icons.Filled.Forum),
            NavTab(KinoraDestination.DEEDS, "Deeds", Icons.Outlined.VolunteerActivism, Icons.Filled.VolunteerActivism),
            NavTab(KinoraDestination.GARDEN, "Garden", Icons.Outlined.Eco, Icons.Filled.Eco),
        )
    }

    val showAppChrome = uiState.currentDestination != KinoraDestination.LANDING &&
        uiState.currentDestination != KinoraDestination.ABOUT &&
        uiState.currentDestination != KinoraDestination.LANTERNS

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useRail = showAppChrome && maxWidth >= 840.dp
        val useBottomBar = showAppChrome && !useRail

        Scaffold(
            modifier = Modifier.fillMaxSize(),
            containerColor = MaterialTheme.colorScheme.background,
            contentWindowInsets = WindowInsets.safeDrawing,
            snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
            bottomBar = {
                if (useBottomBar) {
                    NavigationBar(
                        containerColor = MaterialTheme.colorScheme.surface,
                        tonalElevation = 2.dp,
                        windowInsets = WindowInsets.navigationBars,
                    ) {
                        NavigationBarItem(
                            selected = false,
                            onClick = { viewModel.navigateTo(KinoraDestination.LANDING) },
                            icon = { Icon(Icons.Outlined.AutoAwesome, contentDescription = "Showcase") },
                            label = { Text("Tour", style = MaterialTheme.typography.labelMedium) },
                            colors = NavigationBarItemDefaults.colors(
                                unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant,
                            ),
                            modifier = Modifier.testTag("nav_tab_tour"),
                        )
                        navTabs.forEach { tab ->
                            val selected = uiState.currentDestination == tab.destination
                            NavigationBarItem(
                                selected = selected,
                                onClick = { viewModel.navigateTo(tab.destination) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) tab.selectedIcon else tab.icon,
                                        contentDescription = tab.label,
                                    )
                                },
                                label = { Text(tab.label, style = MaterialTheme.typography.labelMedium) },
                                colors = NavigationBarItemDefaults.colors(
                                    selectedIconColor = MaterialTheme.colorScheme.primary,
                                    selectedTextColor = ForestInk,
                                    indicatorColor = BotanicalGreenSoft,
                                    unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                    unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                ),
                                modifier = Modifier.testTag("nav_tab_${tab.destination.routeId}"),
                            )
                        }
                    }
                }
            },
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
            ) {
                if (useRail) {
                    NavigationRail(
                        containerColor = MaterialTheme.colorScheme.surface,
                        header = {
                            KinoraLogoMark(
                                size = 28.dp,
                                modifier = Modifier.padding(vertical = 12.dp),
                            )
                        },
                        modifier = Modifier.windowInsetsPadding(WindowInsets.navigationBars),
                    ) {
                        NavigationRailItem(
                            selected = false,
                            onClick = { viewModel.navigateTo(KinoraDestination.LANDING) },
                            icon = { Icon(Icons.Outlined.AutoAwesome, contentDescription = "Showcase") },
                            label = { Text("Tour") },
                        )
                        navTabs.forEach { tab ->
                            val selected = uiState.currentDestination == tab.destination
                            NavigationRailItem(
                                selected = selected,
                                onClick = { viewModel.navigateTo(tab.destination) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) tab.selectedIcon else tab.icon,
                                        contentDescription = tab.label,
                                    )
                                },
                                label = { Text(tab.label) },
                                colors = NavigationRailItemDefaults.colors(
                                    selectedIconColor = MaterialTheme.colorScheme.primary,
                                    selectedTextColor = ForestInk,
                                    indicatorColor = BotanicalGreenSoft,
                                ),
                            )
                        }
                    }
                }

                Box(modifier = Modifier.weight(1f).fillMaxSize()) {
                    Crossfade(
                        targetState = uiState.currentDestination,
                        animationSpec = tween(durationMillis = if (uiState.reducedMotion) 0 else 220),
                        label = "kinora_screen_transition",
                    ) { destination ->
                        when (destination) {
                            KinoraDestination.LANDING -> LandingScreen(
                                uiState = uiState,
                                onExplore = { viewModel.navigateTo(KinoraDestination.HOME) },
                                onNavigate = { viewModel.navigateTo(it) },
                                onOpenMoodSpace = { viewModel.openMoodSheet() },
                                onOpenSignInDemo = { viewModel.openSignInDemoDialog() },
                                onOpenCrisis = { viewModel.openCrisisDialog() },
                            )

                            KinoraDestination.HOME -> HomeScreen(
                                uiState = uiState,
                                feedItems = viewModel.visibleFeedItems(),
                                onOpenMoodSpace = { viewModel.openMoodSheet() },
                                onQuickSelectMood = { viewModel.selectMood(it) },
                                onToggleAppreciate = { viewModel.toggleAppreciate(it) },
                                onToggleSave = { viewModel.toggleSave(it) },
                                onToggleHelpful = { viewModel.toggleThisHelped(it) },
                                onShareNote = { title ->
                                    val sendIntent = android.content.Intent(android.content.Intent.ACTION_SEND).apply {
                                        type = "text/plain"
                                        putExtra(
                                            android.content.Intent.EXTRA_TEXT,
                                            "\"$title\" — shared from KINORA (Make room for good).",
                                        )
                                    }
                                    context.startActivity(
                                        android.content.Intent.createChooser(sendIntent, "Share reflection")
                                    )
                                },
                                onReport = { viewModel.openReportDialog(it) },
                                onShowDifferent = { viewModel.showDifferentFeedItems() },
                                onResetFeed = { viewModel.resetFeed() },
                                onNavigate = { viewModel.navigateTo(it) },
                            )

                            KinoraDestination.COMMUNITY -> CommunityScreen(
                                uiState = uiState,
                                onOpenRoom = { viewModel.openCommunityRoom(it) },
                                onCloseRoom = { viewModel.closeCommunityRoom() },
                                onSetChatMode = { viewModel.setChatMode(it) },
                                onSendMessage = { roomId, msg -> viewModel.sendDemoChatMessage(roomId, msg) },
                                onToggleReaction = { roomId, msgId, label ->
                                    viewModel.toggleMessageReaction(roomId, msgId, label)
                                },
                                onToggleMuteRoom = { viewModel.toggleMuteRoom(it) },
                                onBlockAlias = { viewModel.blockAlias(it) },
                                onReport = { viewModel.openReportDialog(it) },
                                onOpenCrisis = { viewModel.openCrisisDialog() },
                            )

                            KinoraDestination.DEEDS -> DeedsRewardsScreen(
                                uiState = uiState,
                                onCompleteDeed = { viewModel.completeGoodDeed(it) },
                                onSelectRewardCategory = { viewModel.selectRewardCategory(it) },
                                onRedeemReward = { viewModel.redeemReward(it) },
                                onNavigate = { viewModel.navigateTo(it) },
                            )

                            KinoraDestination.GARDEN -> GardenScreen(
                                uiState = uiState,
                                onSetLighting = { viewModel.setGardenLighting(it) },
                                onSetMode = { viewModel.setGardenMode(it) },
                                onToggle2DFallback = { viewModel.toggleGarden2DFallback() },
                                onOrbit = { viewModel.orbitGarden(it) },
                                onZoom = { viewModel.zoomGarden(it) },
                                onResetCamera = { viewModel.resetGardenCamera() },
                                onSelectMilestone = { viewModel.selectMilestone(it) },
                                onNavigate = { viewModel.navigateTo(it) },
                            )

                            KinoraDestination.LANTERNS -> LanternsScreen(
                                uiState = uiState,
                                onBack = { viewModel.navigateBack() },
                                onSelectLantern = { viewModel.selectLantern(it) },
                                onReleaseLantern = { intention, note ->
                                    viewModel.releasePaperLantern(intention, note)
                                },
                                onToggleKeepsake = { viewModel.toggleKeepsakeLantern(it) },
                            )

                            KinoraDestination.ABOUT -> AboutScreen(
                                uiState = uiState,
                                onBack = { viewModel.navigateBack() },
                                onToggleReducedMotion = { viewModel.toggleReducedMotion() },
                                onOpenCrisis = { viewModel.openCrisisDialog() },
                            )
                        }
                    }
                }
            }
        }
    }

    if (uiState.showMoodSheet) {
        MoodSpaceSheet(
            selectedMood = uiState.selectedMood,
            intensity = uiState.moodIntensity,
            supportChoice = uiState.supportChoice,
            onSelectMood = { viewModel.selectMood(it) },
            onChangeIntensity = { viewModel.updateMoodIntensity(it) },
            onSelectSupportChoice = { viewModel.selectSupportChoice(it) },
            onSkip = { viewModel.skipMoodCheckIn() },
            onContinue = { viewModel.applyMoodCheckInAndContinue() },
            onOpenCrisis = { viewModel.openCrisisDialog() },
            onDismiss = { viewModel.dismissMoodSheet() },
        )
    }

    uiState.activeReportTarget?.let { target ->
        ReportDialog(
            targetLabel = target,
            onDismiss = { viewModel.dismissReportDialog() },
            onSubmit = { reason -> viewModel.submitReport(reason) },
        )
    }

    if (uiState.showCrisisDialog) {
        CrisisSupportDialog(onDismiss = { viewModel.dismissCrisisDialog() })
    }

    if (uiState.showSignInDemoDialog) {
        SignInDemoDialog(
            isSignedIn = uiState.isSignedInDemo,
            currentAlias = uiState.demoProfileAlias,
            onDismiss = { viewModel.dismissSignInDemoDialog() },
            onConfirmAlias = { viewModel.confirmDemoSignIn(it) },
            onSignOut = { viewModel.signOutDemo() },
        )
    }
}
