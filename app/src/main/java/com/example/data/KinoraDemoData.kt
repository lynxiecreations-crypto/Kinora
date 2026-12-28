package com.example.data

import com.example.model.ChatMessage
import com.example.model.CommunityRoom
import com.example.model.FeedCategory
import com.example.model.FeedItem
import com.example.model.GardenMilestone
import com.example.model.GoodDeed
import com.example.model.LanternIntention
import com.example.model.PaperLantern
import com.example.model.RewardCategory
import com.example.model.RewardItem
import com.example.ui.theme.BotanicalGreen
import com.example.ui.theme.BotanicalGreenSoft
import com.example.ui.theme.Coral
import com.example.ui.theme.CoralSoft
import com.example.ui.theme.Lilac
import com.example.ui.theme.LilacSoft
import com.example.ui.theme.Marigold
import com.example.ui.theme.MarigoldSoft
import com.example.ui.theme.SkyBlue
import com.example.ui.theme.SkyBlueSoft

object KinoraDemoData {

    val initialFeedItems: List<FeedItem> = listOf(
        FeedItem(
            id = "f1",
            category = FeedCategory.ENCOURAGEMENT,
            title = "Quiet courage counts",
            body = "Some days, making it through the day is already a meaningful step. You do not owe anyone a dramatic comeback story.",
            readTimeLabel = "1 min read",
            baseAppreciations = 42,
        ),
        FeedItem(
            id = "f2",
            category = FeedCategory.CALM,
            title = "Let the next five minutes be simple",
            body = "Unclench your jaw, drop your shoulders by an inch, and look at something further away than your screen. Nothing urgent needs to be solved inside a single breath.",
            readTimeLabel = "1 min read",
            baseAppreciations = 64,
            hasImage = true,
            imageKey = "calm_cup",
        ),
        FeedItem(
            id = "f3",
            category = FeedCategory.FRIENDSHIP,
            title = "Room for an honest answer",
            body = "Send someone a message that asks how they're doing — and give them room to answer honestly, even if the answer is simply 'a little tired today.'",
            readTimeLabel = "1 min read",
            baseAppreciations = 51,
            hasImage = true,
            imageKey = "community_circle",
        ),
        FeedItem(
            id = "f4",
            category = FeedCategory.GROWTH,
            title = "You don't need to decide now",
            body = "Clarity rarely arrives while you are rushing. Give unfinished questions a gentle shelf until morning — half of them shrink once you've rested.",
            readTimeLabel = "2 min read",
            baseAppreciations = 38,
        ),
        FeedItem(
            id = "f5",
            category = FeedCategory.EVERYDAY_GOOD,
            title = "The bus driver who waited",
            body = "Watched a driver pause ten extra seconds at the corner when he spotted someone carrying groceries through the rain. Nobody clapped, yet everyone rode home a little softer.",
            readTimeLabel = "1 min read",
            baseAppreciations = 89,
        ),
        FeedItem(
            id = "f6",
            category = FeedCategory.CALM,
            title = "Before replying in heat",
            body = "Try naming what you want to protect before naming who disappointed you. A short pause often saves hours of regret.",
            readTimeLabel = "2 min read",
            baseAppreciations = 47,
        ),
        FeedItem(
            id = "f7",
            category = FeedCategory.ENCOURAGEMENT,
            title = "Ordinary companionship",
            body = "You don't have to explain everything to be heard. Sitting quietly near someone who isn't trying to fix you is its own kind of relief.",
            readTimeLabel = "1 min read",
            baseAppreciations = 59,
        ),
        FeedItem(
            id = "f8",
            category = FeedCategory.EVERYDAY_GOOD,
            title = "Small note on a library book",
            body = "Opened a borrowed paperback today and found a soft sticky note from the last reader: 'Chapter 7 gets gentler. Keep going.'",
            readTimeLabel = "1 min read",
            baseAppreciations = 73,
        ),
        FeedItem(
            id = "f9",
            category = FeedCategory.GROWTH,
            title = "Celebrating a half-finished step",
            body = "Opening the document, replying to one email, or washing two mugs counts as movement. Momentum loves forgiving beginnings.",
            readTimeLabel = "1 min read",
            baseAppreciations = 44,
        ),
        FeedItem(
            id = "f10",
            category = FeedCategory.FRIENDSHIP,
            title = "Listening without the fix-it toolkit",
            body = "A good conversation starter: 'Would you like someone to listen, or would you prefer help thinking through it?'",
            readTimeLabel = "1 min read",
            baseAppreciations = 62,
        ),
    )

    val communityRooms: List<CommunityRoom> = listOf(
        CommunityRoom(
            id = "vent_safely",
            title = "A place to vent safely",
            subtitle = "Set down a heavy thought without being lectured or rushed.",
            activePeersLabel = "Demo room · simulated peers",
            accent = Coral,
            softContainer = CoralSoft,
            starterPrompt = "Would you like me to listen, or help think through it?",
            sampleReply = "Thank you for sharing that honestly. It makes sense that today felt heavy — you don't have to tidy it up here.",
        ),
        CommunityRoom(
            id = "friendship",
            title = "Friendship and connection",
            subtitle = "Low-pressure check-ins, shared routines, and warm company.",
            activePeersLabel = "Demo room · simulated peers",
            accent = Lilac,
            softContainer = LilacSoft,
            starterPrompt = "What's one small thing that kept you company today?",
            sampleReply = "That sounds genuinely comforting. It's nice to hear how ordinary things can anchor a long week.",
        ),
        CommunityRoom(
            id = "moving_forward",
            title = "Moving forward",
            subtitle = "Untangle next steps gently with peers who respect your pace.",
            activePeersLabel = "Demo room · simulated peers",
            accent = SkyBlue,
            softContainer = SkyBlueSoft,
            starterPrompt = "What feels like the smallest manageable step from here?",
            sampleReply = "Starting small is completely valid. You can take just one piece today and leave the rest for later.",
        ),
        CommunityRoom(
            id = "small_wins",
            title = "Small wins",
            subtitle = "Celebrate quiet milestones — drinking water, sending a text, resting.",
            activePeersLabel = "Demo room · simulated peers",
            accent = Marigold,
            softContainer = MarigoldSoft,
            starterPrompt = "What quiet win deserves a little nod today?",
            sampleReply = "Cheering softly for that! Little moments like this build real warmth over time.",
        ),
        CommunityRoom(
            id = "someone_to_listen",
            title = "Someone to listen",
            subtitle = "Calm one-to-one peer space. Listeners follow gentle boundaries.",
            activePeersLabel = "Demo room · simulated peers",
            accent = BotanicalGreen,
            softContainer = BotanicalGreenSoft,
            starterPrompt = "I'm here with no rush. Take whatever space feels comfortable.",
            sampleReply = "I hear you. No need to find the perfect words — I'm glad you gave yourself a moment to say it out loud.",
        ),
    )

    val initialRoomMessages: Map<String, List<ChatMessage>> = mapOf(
        "vent_safely" to listOf(
            ChatMessage(
                id = "m1",
                senderName = "Cedar Finch (Demo)",
                isFromUser = false,
                body = "Welcome in. This is a simulated preview conversation — no messages leave your device.",
                timestampLabel = "Now",
            ),
            ChatMessage(
                id = "m2",
                senderName = "Cedar Finch (Demo)",
                isFromUser = false,
                body = "Would you like someone to listen, or would you prefer help thinking through it?",
                timestampLabel = "Now",
            ),
        ),
        "friendship" to listOf(
            ChatMessage(
                id = "m3",
                senderName = "Moss Pebble (Demo)",
                isFromUser = false,
                body = "Hey there. Just made tea and opened a quiet window. What's a tiny thing that softened your day?",
                timestampLabel = "Now",
            ),
        ),
        "moving_forward" to listOf(
            ChatMessage(
                id = "m4",
                senderName = "Harbor Mist (Demo)",
                isFromUser = false,
                body = "You don't have to figure out the whole path right now. Share what's on your mind at your own pace.",
                timestampLabel = "Now",
            ),
        ),
        "small_wins" to listOf(
            ChatMessage(
                id = "m5",
                senderName = "Sunlit Fern (Demo)",
                isFromUser = false,
                body = "Today's win: I put my phone down twenty minutes earlier and actually stretched. What's yours?",
                timestampLabel = "Now",
            ),
        ),
        "someone_to_listen" to listOf(
            ChatMessage(
                id = "m6",
                senderName = "Quiet Brook (Demo)",
                isFromUser = false,
                body = "Hi, I'm listening. Remember: community members are peers, not trained professionals. Take your time.",
                timestampLabel = "Now",
            ),
        ),
    )

    val initialDeeds: List<GoodDeed> = listOf(
        GoodDeed(
            id = "d1",
            title = "Leave an encouraging note",
            description = "Write a brief, sincere note for someone who might be having a slow week.",
            points = 5,
            categoryLabel = "Encouragement",
            accent = Coral,
            softContainer = CoralSoft,
            plantName = "Coral Clover",
        ),
        GoodDeed(
            id = "d2",
            title = "Ask a listening-first question",
            description = "Practice offering choice: 'Want to vent, or want help brainstorming?'",
            points = 10,
            categoryLabel = "Connection",
            accent = Lilac,
            softContainer = LilacSoft,
            plantName = "Lilac Bell",
        ),
        GoodDeed(
            id = "d3",
            title = "Share a calming resource",
            description = "Pass along a gentle breathing cue, playlist, or comforting recipe.",
            points = 10,
            categoryLabel = "Care",
            accent = SkyBlue,
            softContainer = SkyBlueSoft,
            plantName = "Sky Forget-Me-Not",
        ),
        GoodDeed(
            id = "d4",
            title = "Celebrate someone's small win",
            description = "Notice ordinary effort — finishing a tough day or starting over calmly.",
            points = 5,
            categoryLabel = "Warmth",
            accent = Marigold,
            softContainer = MarigoldSoft,
            plantName = "Marigold Bud",
        ),
        GoodDeed(
            id = "d5",
            title = "Complete today's kindness pause",
            description = "Write down one boundary or kind habit you want to carry into tomorrow.",
            points = 15,
            categoryLabel = "Challenge",
            accent = BotanicalGreen,
            softContainer = BotanicalGreenSoft,
            plantName = "Sage Blossom",
        ),
    )

    val initialRewards: List<RewardItem> = listOf(
        RewardItem(
            id = "r1",
            title = "Warm bakery pastry voucher",
            partnerLabel = "Demo Partner · Hearth & Flour",
            category = RewardCategory.FOOD,
            costPoints = 25,
            description = "Simulated voucher preview for a coffee or freshly baked pastry at a neighborhood bakery.",
            accent = Marigold,
        ),
        RewardItem(
            id = "r2",
            title = "Audio course mini-pass",
            partnerLabel = "Demo Partner · Stillwater Learn",
            category = RewardCategory.LEARNING,
            costPoints = 40,
            description = "Simulated pass for short creative essays, journaling prompts, and calm storytelling.",
            accent = SkyBlue,
        ),
        RewardItem(
            id = "r3",
            title = "Botanical herb seed packet",
            partnerLabel = "Demo Partner · Meadow Co.",
            category = RewardCategory.LIFESTYLE,
            costPoints = 35,
            description = "Simulated reward preview for a windowsill chamomile or mint seed kit.",
            accent = BotanicalGreen,
        ),
        RewardItem(
            id = "r4",
            title = "Illustrated calm wallpaper pack",
            partnerLabel = "KINORA Studio (Demo)",
            category = RewardCategory.DIGITAL,
            costPoints = 15,
            description = "Simulated digital pack featuring seasonal pastel botanical illustrations.",
            accent = Lilac,
        ),
        RewardItem(
            id = "r5",
            title = "Loose-leaf herbal tea sample",
            partnerLabel = "Demo Partner · Quiet Kettle",
            category = RewardCategory.FOOD,
            costPoints = 30,
            description = "Simulated voucher preview for a calming chamomile-verbena tea pouch.",
            accent = Coral,
        ),
    )

    val initialMilestones: List<GardenMilestone> = listOf(
        GardenMilestone(
            id = "gm_center",
            title = "First Seed of Kindness",
            deedNote = "Your garden begins simply by making room for good.",
            unlocked = true,
            xOffset = 0.0f,
            zOffset = 0.0f,
            heightScale = 1.25f,
            color = BotanicalGreen,
            petalCount = 4,
        ),
        GardenMilestone(
            id = "gm_d1",
            title = "Coral Clover",
            deedNote = "Complete 'Leave an encouraging note' (+5 GP) to bloom this flower.",
            unlocked = false,
            xOffset = -0.52f,
            zOffset = 0.25f,
            heightScale = 0.85f,
            color = Coral,
            petalCount = 4,
        ),
        GardenMilestone(
            id = "gm_d2",
            title = "Lilac Bell",
            deedNote = "Complete 'Ask a listening-first question' (+10 GP) to grow this stem.",
            unlocked = false,
            xOffset = 0.50f,
            zOffset = -0.22f,
            heightScale = 0.92f,
            color = Lilac,
            petalCount = 5,
        ),
        GardenMilestone(
            id = "gm_d3",
            title = "Sky Forget-Me-Not",
            deedNote = "Complete 'Share a calming resource' (+10 GP) to brighten this corner.",
            unlocked = false,
            xOffset = -0.35f,
            zOffset = -0.45f,
            heightScale = 0.78f,
            color = SkyBlue,
            petalCount = 5,
        ),
        GardenMilestone(
            id = "gm_d4",
            title = "Marigold Bud",
            deedNote = "Complete 'Celebrate someone's small win' (+5 GP) to open these petals.",
            unlocked = false,
            xOffset = 0.42f,
            zOffset = 0.42f,
            heightScale = 0.88f,
            color = Marigold,
            petalCount = 4,
        ),
        GardenMilestone(
            id = "gm_d5",
            title = "Sage Blossom",
            deedNote = "Complete 'Complete today's kindness pause' (+15 GP) to plant this bloom.",
            unlocked = false,
            xOffset = 0.08f,
            zOffset = -0.60f,
            heightScale = 1.0f,
            color = BotanicalGreen,
            petalCount = 6,
        ),
        // Community garden bonus blooms visible in Community mode
        GardenMilestone(
            id = "gm_comm_1",
            title = "Neighbor's Note",
            deedNote = "Shared demo bloom: 'Thank you for listening without rushing.'",
            unlocked = true,
            xOffset = -0.68f,
            zOffset = -0.10f,
            heightScale = 0.9f,
            color = Marigold,
            isCommunityOnly = true,
        ),
        GardenMilestone(
            id = "gm_comm_2",
            title = "Evening Pause",
            deedNote = "Shared demo bloom: 'A quiet breath before replying changed our night.'",
            unlocked = true,
            xOffset = 0.66f,
            zOffset = 0.12f,
            heightScale = 0.95f,
            color = Coral,
            isCommunityOnly = true,
        ),
        GardenMilestone(
            id = "gm_comm_3",
            title = "Open Porch",
            deedNote = "Shared demo bloom: 'Left a friendly word in the Small Wins room.'",
            unlocked = true,
            xOffset = -0.12f,
            zOffset = 0.64f,
            heightScale = 0.82f,
            color = SkyBlue,
            isCommunityOnly = true,
        ),
    )

    val initialActivities: List<String> = listOf(
        "Demo balance ready: 35 GP to preview rewards",
        "Planted First Seed of Kindness in My Garden",
        "Previewing local-only interactive mode",
    )

    val brandPrinciples: List<Pair<String, String>> = listOf(
        "Support, don't exploit" to "Distress is never used as an engagement signal or outrage hook.",
        "Choice before inference" to "Mood check-ins are voluntary. We never infer emotions secretly from browsing or sensors.",
        "Listen before advising" to "Supportive conversations make space to be heard without forcing motivational advice.",
        "Anonymous, not unaccountable" to "Identity stays protected while keeping reporting, moderation, and safety clear.",
        "Kindness without coercion" to "Nobody should feel pressured to give a positive rating or stay in a chat.",
        "Rewards for integrity" to "Good Points recognize constructive acts with caps and rules — never popularity contests.",
    )

    val initialLanterns: List<PaperLantern> = listOf(
        PaperLantern(
            id = "l1",
            intention = LanternIntention.WISH_WELL,
            note = "May tonight bring you soft shoulders, a full cup of tea, and a little extra patience with yourself.",
            authorLabel = "Warm lantern · Demo note",
            xFraction = 0.22f,
            yFraction = 0.30f,
            floatSpeed = 1.0f,
        ),
        PaperLantern(
            id = "l2",
            intention = LanternIntention.GRATITUDE,
            note = "Grateful for the patch of afternoon sunlight that stayed on my desk just long enough to warm my hands.",
            authorLabel = "Warm lantern · Demo note",
            xFraction = 0.68f,
            yFraction = 0.24f,
            floatSpeed = 0.85f,
        ),
        PaperLantern(
            id = "l3",
            intention = LanternIntention.LET_GO,
            note = "Setting down the urge to be completely fearless before I begin. Small, wobbly starts are welcome too.",
            authorLabel = "Warm lantern · Demo note",
            xFraction = 0.44f,
            yFraction = 0.48f,
            floatSpeed = 1.15f,
        ),
        PaperLantern(
            id = "l4",
            intention = LanternIntention.HOPE,
            note = "Something kind might still be on its way to you this week, even in a quiet, ordinary shape.",
            authorLabel = "Warm lantern · Demo note",
            xFraction = 0.78f,
            yFraction = 0.56f,
            floatSpeed = 0.92f,
        ),
        PaperLantern(
            id = "l5",
            intention = LanternIntention.KIND_NOTE,
            note = "You do not have to carry every unspoken thing inside the same afternoon. Rest is allowed to count.",
            authorLabel = "Warm lantern · Demo note",
            xFraction = 0.24f,
            yFraction = 0.68f,
            floatSpeed = 1.08f,
        ),
    )
}
