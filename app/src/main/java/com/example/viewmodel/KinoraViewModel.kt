package com.example.viewmodel

import androidx.lifecycle.ViewModel
import com.example.data.KinoraDemoData
import com.example.model.ChatMessage
import com.example.model.ChatMode
import com.example.model.FeedItem
import com.example.model.GardenLighting
import com.example.model.GardenMode
import com.example.model.KinoraDestination
import com.example.model.KinoraUiState
import com.example.model.LanternIntention
import com.example.model.MoodOption
import com.example.model.PaperLantern
import com.example.model.RewardCategory
import com.example.model.RewardItem
import com.example.model.SupportChoice
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.util.UUID

class KinoraViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(
        KinoraUiState(
            feedItems = KinoraDemoData.initialFeedItems,
            rooms = KinoraDemoData.communityRooms,
            roomMessages = KinoraDemoData.initialRoomMessages,
            deeds = KinoraDemoData.initialDeeds,
            rewards = KinoraDemoData.initialRewards,
            gardenMilestones = KinoraDemoData.initialMilestones,
            lanterns = KinoraDemoData.initialLanterns,
            recentActivities = KinoraDemoData.initialActivities,
        )
    )
    val uiState: StateFlow<KinoraUiState> = _uiState.asStateFlow()

    fun navigateTo(destination: KinoraDestination, addToHistory: Boolean = true) {
        _uiState.update { state ->
            if (state.currentDestination == destination) {
                state
            } else {
                val updatedHistory = if (addToHistory) {
                    (state.navigationHistory + state.currentDestination).takeLast(12)
                } else {
                    state.navigationHistory
                }
                state.copy(
                    currentDestination = destination,
                    navigationHistory = updatedHistory,
                    activeRoomId = if (destination == KinoraDestination.COMMUNITY) state.activeRoomId else null,
                )
            }
        }
    }

    fun navigateBack(): Boolean {
        val state = _uiState.value
        if (state.activeRoomId != null && state.currentDestination == KinoraDestination.COMMUNITY) {
            closeCommunityRoom()
            return true
        }
        val history = state.navigationHistory
        return if (history.isNotEmpty()) {
            val previous = history.last()
            _uiState.update {
                it.copy(
                    currentDestination = previous,
                    navigationHistory = history.dropLast(1),
                )
            }
            true
        } else if (state.currentDestination != KinoraDestination.LANDING) {
            _uiState.update { it.copy(currentDestination = KinoraDestination.LANDING) }
            true
        } else {
            false
        }
    }

    fun openMoodSheet() {
        _uiState.update { it.copy(showMoodSheet = true) }
    }

    fun dismissMoodSheet() {
        _uiState.update { it.copy(showMoodSheet = false) }
    }

    fun selectMood(mood: MoodOption?) {
        _uiState.update {
            it.copy(
                selectedMood = mood,
                feedBatchOffset = 0,
                snackbarMessage = mood?.let { m -> "Feed gently tuned for '${m.label}' (user-selected)." }
                    ?: "Mood filter cleared — showing a balanced mix.",
            )
        }
    }

    fun updateMoodIntensity(intensity: Float) {
        _uiState.update { it.copy(moodIntensity = intensity.coerceIn(0f, 1f)) }
    }

    fun selectSupportChoice(choice: SupportChoice?) {
        _uiState.update { it.copy(supportChoice = choice) }
    }

    fun skipMoodCheckIn() {
        _uiState.update {
            it.copy(
                showMoodSheet = false,
                snackbarMessage = "No pressure — explore KINORA at your own pace.",
            )
        }
    }

    fun applyMoodCheckInAndContinue() {
        val choice = _uiState.value.supportChoice
        _uiState.update { it.copy(showMoodSheet = false) }
        when (choice) {
            SupportChoice.TALK -> navigateTo(KinoraDestination.COMMUNITY)
            SupportChoice.PAUSE -> navigateTo(KinoraDestination.GARDEN)
            else -> navigateTo(KinoraDestination.HOME)
        }
    }

    fun visibleFeedItems(): List<FeedItem> {
        val state = _uiState.value
        val selectedMood = state.selectedMood
        val filtered = if (selectedMood == null || selectedMood == MoodOption.NOT_SURE) {
            state.feedItems
        } else {
            val matching = state.feedItems.filter { it.category in selectedMood.recommendedCategories }
            val others = state.feedItems.filter { it.category !in selectedMood.recommendedCategories }
            matching + others
        }
        val size = filtered.size
        if (size == 0) return emptyList()
        val shift = state.feedBatchOffset % size
        return filtered.drop(shift) + filtered.take(shift)
    }

    fun showDifferentFeedItems() {
        _uiState.update {
            it.copy(
                feedBatchOffset = it.feedBatchOffset + 2,
                snackbarMessage = "Showing a fresh set of calm reflections.",
            )
        }
    }

    fun resetFeed() {
        _uiState.update {
            it.copy(
                selectedMood = null,
                supportChoice = null,
                feedBatchOffset = 0,
                snackbarMessage = "Feed reset to a balanced mix.",
            )
        }
    }

    fun toggleAppreciate(itemId: String) {
        _uiState.update { state ->
            state.copy(
                feedItems = state.feedItems.map { item ->
                    if (item.id == itemId) item.copy(isAppreciated = !item.isAppreciated) else item
                }
            )
        }
    }

    fun toggleSave(itemId: String) {
        _uiState.update { state ->
            var nowSaved = false
            val updated = state.feedItems.map { item ->
                if (item.id == itemId) {
                    nowSaved = !item.isSaved
                    item.copy(isSaved = nowSaved)
                } else item
            }
            state.copy(
                feedItems = updated,
                snackbarMessage = if (nowSaved) "Saved locally for this demo session." else "Removed from saved.",
            )
        }
    }

    fun toggleThisHelped(itemId: String) {
        _uiState.update { state ->
            var marked = false
            val updated = state.feedItems.map { item ->
                if (item.id == itemId) {
                    marked = !item.markedHelpful
                    item.copy(markedHelpful = marked)
                } else item
            }
            state.copy(
                feedItems = updated,
                snackbarMessage = if (marked) "Thanks — noted privately in this demo." else null,
            )
        }
    }

    fun openCommunityRoom(roomId: String) {
        _uiState.update {
            it.copy(
                currentDestination = KinoraDestination.COMMUNITY,
                activeRoomId = roomId,
            )
        }
    }

    fun closeCommunityRoom() {
        _uiState.update { it.copy(activeRoomId = null) }
    }

    fun setChatMode(mode: ChatMode) {
        _uiState.update { it.copy(chatMode = mode) }
    }

    fun sendDemoChatMessage(roomId: String, text: String) {
        val trimmed = text.trim()
        if (trimmed.isEmpty()) return
        val state = _uiState.value
        val room = state.rooms.firstOrNull { it.id == roomId } ?: return
        val alias = state.demoProfileAlias
        val userMessage = ChatMessage(
            id = "u_${UUID.randomUUID()}",
            senderName = "$alias (You · Demo)",
            isFromUser = true,
            body = trimmed,
            timestampLabel = "Just now",
        )
        val demoReply = ChatMessage(
            id = "p_${UUID.randomUUID()}",
            senderName = "Simulated Peer (Demo)",
            isFromUser = false,
            body = room.sampleReply,
            timestampLabel = "Demo reply",
        )
        _uiState.update { current ->
            val existing = current.roomMessages[roomId].orEmpty()
            current.copy(
                roomMessages = current.roomMessages + (roomId to (existing + userMessage + demoReply)),
                snackbarMessage = "Demo only — message stayed local and was not sent.",
            )
        }
    }

    fun toggleMessageReaction(roomId: String, messageId: String, reactionLabel: String) {
        _uiState.update { state ->
            val updated = state.roomMessages[roomId].orEmpty().map { msg ->
                if (msg.id == messageId) {
                    val next = if (reactionLabel in msg.reactions) {
                        msg.reactions - reactionLabel
                    } else {
                        msg.reactions + reactionLabel
                    }
                    msg.copy(reactions = next)
                } else msg
            }
            state.copy(roomMessages = state.roomMessages + (roomId to updated))
        }
    }

    fun toggleMuteRoom(roomId: String) {
        _uiState.update { state ->
            val muted = if (roomId in state.mutedRoomIds) {
                state.mutedRoomIds - roomId
            } else {
                state.mutedRoomIds + roomId
            }
            state.copy(
                mutedRoomIds = muted,
                snackbarMessage = if (roomId in muted) "Room muted in demo session." else "Room unmuted.",
            )
        }
    }

    fun blockAlias(alias: String) {
        _uiState.update {
            it.copy(
                blockedAliases = it.blockedAliases + alias,
                snackbarMessage = "Simulated block applied to $alias.",
            )
        }
    }

    fun completeGoodDeed(deedId: String) {
        _uiState.update { state ->
            val target = state.deeds.firstOrNull { it.id == deedId } ?: return@update state
            if (target.isCompleted) return@update state
            val canEarn = (state.dailyPointsEarned + target.points) <= state.dailyPointsCap
            val awarded = if (canEarn) target.points else (state.dailyPointsCap - state.dailyPointsEarned).coerceAtLeast(0)
            val updatedDeeds = state.deeds.map {
                if (it.id == deedId) it.copy(isCompleted = true) else it
            }
            val milestoneId = "gm_$deedId"
            val updatedMilestones = state.gardenMilestones.map { m ->
                if (m.id == milestoneId) {
                    m.copy(
                        unlocked = true,
                        deedNote = "Grown from '${target.title}' (+$awarded GP demo).",
                    )
                } else m
            }
            val activity = if (awarded > 0) {
                "Completed '${target.title}' (+$awarded GP) · ${target.plantName} bloomed"
            } else {
                "Completed '${target.title}' · Daily demo GP cap reached, ${target.plantName} bloomed"
            }
            state.copy(
                deeds = updatedDeeds,
                gardenMilestones = updatedMilestones,
                goodPointsBalance = state.goodPointsBalance + awarded,
                dailyPointsEarned = state.dailyPointsEarned + awarded,
                selectedMilestoneId = milestoneId,
                recentActivities = (listOf(activity) + state.recentActivities).take(5),
                snackbarMessage = if (awarded > 0) {
                    "Demo +$awarded GP · ${target.plantName} bloomed in My Garden!"
                } else {
                    "${target.plantName} bloomed! Daily demo GP cap reached."
                },
            )
        }
    }

    fun selectRewardCategory(category: RewardCategory) {
        _uiState.update { it.copy(selectedRewardCategory = category) }
    }

    fun redeemReward(reward: RewardItem) {
        _uiState.update { state ->
            if (reward.isRedeemed) return@update state
            if (state.goodPointsBalance < reward.costPoints) {
                return@update state.copy(
                    snackbarMessage = "Need ${reward.costPoints - state.goodPointsBalance} more demo GP for this preview."
                )
            }
            state.copy(
                goodPointsBalance = state.goodPointsBalance - reward.costPoints,
                rewards = state.rewards.map {
                    if (it.id == reward.id) it.copy(isRedeemed = true) else it
                },
                recentActivities = (listOf("Simulated redemption: ${reward.title}") + state.recentActivities).take(5),
                snackbarMessage = "Simulated redemption confirmed — no real voucher issued.",
            )
        }
    }

    fun setGardenLighting(lighting: GardenLighting) {
        _uiState.update { it.copy(gardenLighting = lighting) }
    }

    fun setGardenMode(mode: GardenMode) {
        _uiState.update { it.copy(gardenMode = mode, selectedMilestoneId = null) }
    }

    fun toggleGarden2DFallback() {
        _uiState.update { it.copy(use2DGardenFallback = !it.use2DGardenFallback) }
    }

    fun orbitGarden(deltaYaw: Float) {
        _uiState.update {
            it.copy(gardenYaw = (it.gardenYaw + deltaYaw) % (2f * Math.PI.toFloat()))
        }
    }

    fun zoomGarden(deltaZoom: Float) {
        _uiState.update {
            it.copy(gardenZoom = (it.gardenZoom + deltaZoom).coerceIn(0.75f, 1.45f))
        }
    }

    fun resetGardenCamera() {
        _uiState.update { it.copy(gardenYaw = -0.35f, gardenZoom = 1.0f, selectedMilestoneId = null) }
    }

    fun selectMilestone(milestoneId: String?) {
        _uiState.update { it.copy(selectedMilestoneId = milestoneId) }
    }

    fun selectLantern(lanternId: String?) {
        _uiState.update { it.copy(selectedLanternId = lanternId) }
    }

    fun releasePaperLantern(intention: LanternIntention, noteText: String) {
        val cleaned = noteText.trim().ifEmpty {
            when (intention) {
                LanternIntention.LET_GO -> "Letting go of today's heaviness gently."
                LanternIntention.WISH_WELL -> "Wishing someone quiet peace tonight."
                LanternIntention.GRATITUDE -> "Holding space for one small good thing."
                LanternIntention.HOPE -> "Leaving room for brighter days ahead."
                LanternIntention.KIND_NOTE -> "Sending a soft, unspoken kindness."
            }
        }
        val count = _uiState.value.lanterns.size
        val newLantern = PaperLantern(
            id = "l_user_${UUID.randomUUID()}",
            intention = intention,
            note = cleaned,
            authorLabel = "${_uiState.value.demoProfileAlias} (You · local only)",
            xFraction = 0.2f + ((count * 0.23f) % 0.62f),
            yFraction = 0.26f + ((count * 0.17f) % 0.44f),
            floatSpeed = 0.95f + (count % 3) * 0.12f,
            isMine = true,
        )
        _uiState.update { state ->
            state.copy(
                lanterns = listOf(newLantern) + state.lanterns,
                selectedLanternId = newLantern.id,
                recentActivities = (listOf("Released a '${intention.label}' Paper Lantern (local)") + state.recentActivities).take(5),
                snackbarMessage = "Your lantern floated up into the sky (local preview).",
            )
        }
    }

    fun toggleKeepsakeLantern(lanternId: String) {
        _uiState.update { state ->
            val saved = lanternId in state.keepsakeLanternIds
            val next = if (saved) state.keepsakeLanternIds - lanternId else state.keepsakeLanternIds + lanternId
            state.copy(
                keepsakeLanternIds = next,
                snackbarMessage = if (saved) "Removed from Keepsake Jar." else "Tucked gently into your Keepsake Jar.",
            )
        }
    }

    fun toggleReducedMotion() {
        _uiState.update {
            val next = !it.reducedMotion
            it.copy(
                reducedMotion = next,
                snackbarMessage = if (next) "Reduced motion enabled." else "Gentle animations enabled.",
            )
        }
    }

    fun setReducedMotion(enabled: Boolean) {
        _uiState.update { it.copy(reducedMotion = enabled) }
    }

    fun openReportDialog(targetLabel: String) {
        _uiState.update { it.copy(activeReportTarget = targetLabel) }
    }

    fun submitReport(reason: String) {
        val target = _uiState.value.activeReportTarget
        _uiState.update {
            it.copy(
                activeReportTarget = null,
                snackbarMessage = "Simulated report logged for $target ($reason).",
            )
        }
    }

    fun dismissReportDialog() {
        _uiState.update { it.copy(activeReportTarget = null) }
    }

    fun openCrisisDialog() {
        _uiState.update { it.copy(showCrisisDialog = true) }
    }

    fun dismissCrisisDialog() {
        _uiState.update { it.copy(showCrisisDialog = false) }
    }

    fun openSignInDemoDialog() {
        _uiState.update { it.copy(showSignInDemoDialog = true) }
    }

    fun dismissSignInDemoDialog() {
        _uiState.update { it.copy(showSignInDemoDialog = false) }
    }

    fun confirmDemoSignIn(alias: String) {
        val cleaned = alias.trim().ifEmpty { "Willow Leaf" }
        _uiState.update {
            it.copy(
                isSignedInDemo = true,
                demoProfileAlias = cleaned,
                showSignInDemoDialog = false,
                snackbarMessage = "Demo session active as '$cleaned' (local only).",
            )
        }
    }

    fun signOutDemo() {
        _uiState.update {
            it.copy(
                isSignedInDemo = false,
                showSignInDemoDialog = false,
                snackbarMessage = "Signed out of demo preview.",
            )
        }
    }

    fun clearSnackbar() {
        _uiState.update { it.copy(snackbarMessage = null) }
    }
}
