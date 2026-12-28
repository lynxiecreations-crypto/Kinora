package com.example.model

import androidx.compose.ui.graphics.Color
import com.example.ui.theme.BotanicalGreen
import com.example.ui.theme.BotanicalGreenSoft
import com.example.ui.theme.Coral
import com.example.ui.theme.CoralSoft
import com.example.ui.theme.IvoryWarm
import com.example.ui.theme.Lilac
import com.example.ui.theme.LilacSoft
import com.example.ui.theme.Marigold
import com.example.ui.theme.MarigoldSoft
import com.example.ui.theme.SkyBlue
import com.example.ui.theme.SkyBlueSoft

enum class KinoraDestination(val label: String, val routeId: String) {
    LANDING("Showcase", "landing"),
    HOME("Home", "experience"),
    COMMUNITY("Community", "community"),
    DEEDS("Deeds", "good_deeds"),
    GARDEN("Garden", "garden"),
    LANTERNS("Lanterns", "lanterns"),
    ABOUT("About", "about"),
}

enum class MoodOption(
    val label: String,
    val accent: Color,
    val softContainer: Color,
    val explanation: String,
    val recommendedCategories: Set<FeedCategory>,
) {
    SAD(
        label = "Sad",
        accent = SkyBlue,
        softContainer = SkyBlueSoft,
        explanation = "Gentle encouragement, belonging, and quiet company.",
        recommendedCategories = setOf(FeedCategory.ENCOURAGEMENT, FeedCategory.FRIENDSHIP),
    ),
    ANGRY(
        label = "Angry",
        accent = Coral,
        softContainer = CoralSoft,
        explanation = "Room to pause, respectful communication, and fresh perspective.",
        recommendedCategories = setOf(FeedCategory.CALM, FeedCategory.GROWTH),
    ),
    CONFUSED(
        label = "Confused",
        accent = Lilac,
        softContainer = LilacSoft,
        explanation = "Reflective prompts — you don't have to decide everything today.",
        recommendedCategories = setOf(FeedCategory.GROWTH, FeedCategory.CALM),
    ),
    STRESSED(
        label = "Stressed",
        accent = SkyBlue,
        softContainer = SkyBlueSoft,
        explanation = "Calming pauses, small next steps, and light everyday warmth.",
        recommendedCategories = setOf(FeedCategory.CALM, FeedCategory.EVERYDAY_GOOD),
    ),
    LONELY(
        label = "Lonely",
        accent = Lilac,
        softContainer = LilacSoft,
        explanation = "Stories of belonging, shared warmth, and open rooms to listen.",
        recommendedCategories = setOf(FeedCategory.FRIENDSHIP, FeedCategory.ENCOURAGEMENT),
    ),
    HAPPY(
        label = "Happy",
        accent = Marigold,
        softContainer = MarigoldSoft,
        explanation = "Ways to celebrate progress and pass a little light onward.",
        recommendedCategories = setOf(FeedCategory.EVERYDAY_GOOD, FeedCategory.FRIENDSHIP),
    ),
    HOPEFUL(
        label = "Hopeful",
        accent = BotanicalGreen,
        softContainer = BotanicalGreenSoft,
        explanation = "Moments of growth and small acts that keep momentum gentle.",
        recommendedCategories = setOf(FeedCategory.GROWTH, FeedCategory.ENCOURAGEMENT),
    ),
    NOT_SURE(
        label = "Not sure",
        accent = BotanicalGreen,
        softContainer = IvoryWarm,
        explanation = "A balanced, unhurried mix while you settle in.",
        recommendedCategories = FeedCategory.entries.toSet(),
    ),
}

enum class SupportChoice(val label: String) {
    READ("Read something"),
    TALK("Talk to someone"),
    PAUSE("Take a pause"),
    NOT_SURE("Not sure"),
}

enum class FeedCategory(val label: String, val accent: Color, val softContainer: Color) {
    ENCOURAGEMENT("Encouragement", Coral, CoralSoft),
    FRIENDSHIP("Friendship", Lilac, LilacSoft),
    GROWTH("Growth", BotanicalGreen, BotanicalGreenSoft),
    CALM("Calm", SkyBlue, SkyBlueSoft),
    EVERYDAY_GOOD("Everyday Good", Marigold, MarigoldSoft),
}

data class FeedItem(
    val id: String,
    val category: FeedCategory,
    val title: String,
    val body: String,
    val authorLabel: String = "A KINORA member",
    val readTimeLabel: String = "1 min read",
    val baseAppreciations: Int,
    val hasImage: Boolean = false,
    val imageKey: String? = null,
    val isAppreciated: Boolean = false,
    val isSaved: Boolean = false,
    val markedHelpful: Boolean = false,
)

enum class ChatMode(val label: String, val description: String) {
    SHARING("Sharing", "You're sharing something on your mind."),
    LISTENER("Listener", "You're here to hold space without forcing advice."),
}

data class CommunityRoom(
    val id: String,
    val title: String,
    val subtitle: String,
    val activePeersLabel: String,
    val accent: Color,
    val softContainer: Color,
    val starterPrompt: String,
    val sampleReply: String,
)

data class ChatMessage(
    val id: String,
    val senderName: String,
    val isFromUser: Boolean,
    val body: String,
    val timestampLabel: String,
    val reactions: Set<String> = emptySet(),
)

data class GoodDeed(
    val id: String,
    val title: String,
    val description: String,
    val points: Int,
    val categoryLabel: String,
    val accent: Color,
    val softContainer: Color,
    val plantName: String,
    val isCompleted: Boolean = false,
)

enum class RewardCategory(val label: String) {
    ALL("All"),
    FOOD("Food"),
    LEARNING("Learning"),
    LIFESTYLE("Lifestyle"),
    DIGITAL("Digital"),
}

data class RewardItem(
    val id: String,
    val title: String,
    val partnerLabel: String,
    val category: RewardCategory,
    val costPoints: Int,
    val description: String,
    val accent: Color,
    val isRedeemed: Boolean = false,
)

enum class GardenLighting(val label: String) {
    DAYLIGHT("Daylight"),
    SUNRISE("Sunrise"),
    SUNSET("Sunset"),
}

enum class GardenMode(val label: String) {
    MY_GARDEN("My Garden"),
    COMMUNITY_GARDEN("Community"),
}

data class GardenMilestone(
    val id: String,
    val title: String,
    val deedNote: String,
    val unlocked: Boolean,
    val xOffset: Float, // relative [-1..1] on island plane
    val zOffset: Float, // relative [-1..1] on island plane
    val heightScale: Float,
    val color: Color,
    val petalCount: Int = 4,
    val isCommunityOnly: Boolean = false,
)

data class KinoraUiState(
    val currentDestination: KinoraDestination = KinoraDestination.LANDING,
    val navigationHistory: List<KinoraDestination> = emptyList(),
    val isSignedInDemo: Boolean = false,
    val demoProfileAlias: String = "Willow Leaf",
    val reducedMotion: Boolean = false,
    val selectedMood: MoodOption? = null,
    val moodIntensity: Float = 0.5f,
    val supportChoice: SupportChoice? = null,
    val showMoodSheet: Boolean = false,
    val feedItems: List<FeedItem> = emptyList(),
    val feedBatchOffset: Int = 0,
    val rooms: List<CommunityRoom> = emptyList(),
    val activeRoomId: String? = null,
    val chatMode: ChatMode = ChatMode.SHARING,
    val roomMessages: Map<String, List<ChatMessage>> = emptyMap(),
    val mutedRoomIds: Set<String> = emptySet(),
    val blockedAliases: Set<String> = emptySet(),
    val deeds: List<GoodDeed> = emptyList(),
    val rewards: List<RewardItem> = emptyList(),
    val selectedRewardCategory: RewardCategory = RewardCategory.ALL,
    val goodPointsBalance: Int = 35,
    val dailyPointsEarned: Int = 15,
    val dailyPointsCap: Int = 50,
    val gardenLighting: GardenLighting = GardenLighting.DAYLIGHT,
    val gardenMode: GardenMode = GardenMode.MY_GARDEN,
    val gardenMilestones: List<GardenMilestone> = emptyList(),
    val use2DGardenFallback: Boolean = false,
    val gardenYaw: Float = -0.35f,
    val gardenZoom: Float = 1.0f,
    val selectedMilestoneId: String? = null,
    val lanterns: List<PaperLantern> = emptyList(),
    val keepsakeLanternIds: Set<String> = emptySet(),
    val selectedLanternId: String? = null,
    val recentActivities: List<String> = emptyList(),
    val activeReportTarget: String? = null,
    val showCrisisDialog: Boolean = false,
    val showSignInDemoDialog: Boolean = false,
    val snackbarMessage: String? = null,
)

enum class LanternIntention(val label: String, val accent: Color, val softContainer: Color) {
    LET_GO("Letting go", SkyBlue, SkyBlueSoft),
    WISH_WELL("Wish someone well", Coral, CoralSoft),
    GRATITUDE("Tiny gratitude", Marigold, MarigoldSoft),
    HOPE("Hope for tomorrow", Lilac, LilacSoft),
    KIND_NOTE("Gentle note", BotanicalGreen, BotanicalGreenSoft),
}

data class PaperLantern(
    val id: String,
    val intention: LanternIntention,
    val note: String,
    val authorLabel: String,
    val xFraction: Float, // [0.12 .. 0.88]
    val yFraction: Float, // [0.16 .. 0.78]
    val floatSpeed: Float,
    val isMine: Boolean = false,
)
