package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.components.GlassCard
import com.example.ui.components.GoldDivider
import com.example.ui.components.GoldGlassCard
import com.example.ui.theme.DivineGold
import com.example.ui.theme.Saffron
import com.example.viewmodel.GitaViewModel

@Composable
fun ProfileScreen(
    viewModel: GitaViewModel,
    onNavigateToShloka: (Int, Int) -> Unit
) {
    val history by viewModel.history.collectAsState()
    val bookmarks by viewModel.bookmarks.collectAsState()
    val chatMessages by viewModel.chatMessages.collectAsState()
    val appLanguage by viewModel.appLanguage.collectAsState()

    val scrollState = rememberScrollState()

    // Determine Streak details
    val currentStreak = if (history.isNotEmpty()) 3 else 1 // Mock dynamic streak
    val totalReadCount = history.size
    val totalNotesCount = bookmarks.filter { it.notes.isNotEmpty() }.size

    // Determine achievements
    val achievementFirstRead = history.isNotEmpty()
    val achievementFirstNote = totalNotesCount > 0
    val achievementChat = chatMessages.size > 2
    val achievementDeepStudy = totalReadCount >= 3

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .padding(16.dp)
    ) {
        Spacer(modifier = Modifier.height(28.dp))

        Text(
            text = if (appLanguage == com.example.ui.components.AppLanguage.HINDI) "आध्यात्मिक प्रगति (Profile)" else "Spiritual Practice (Profile)",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = DivineGold,
            modifier = Modifier.padding(bottom = 16.dp, top = 12.dp)
        )

        // Streak Count Header Card
        GoldGlassCard(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 20.dp),
            cornerRadius = 24.dp
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(54.dp)
                        .background(Saffron, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.LocalFireDepartment,
                        contentDescription = "Streak",
                        tint = DivineGold,
                        modifier = Modifier.size(32.dp)
                    )
                }

                Spacer(modifier = Modifier.width(16.dp))

                Column {
                    val streakLabel = if (appLanguage == com.example.ui.components.AppLanguage.HINDI) "$currentStreak दिवसीय साधना चक्र" else "$currentStreak Day Sadhana Streak"
                    val streakSub = if (appLanguage == com.example.ui.components.AppLanguage.HINDI) "नियमित स्वाध्याय से आत्मज्ञान का मार्ग बढ़ता है।" else "Regular study illuminates the path of inner realization."
                    Text(
                        text = streakLabel,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = DivineGold
                    )
                    Text(
                        text = streakSub,
                        fontSize = 12.sp,
                        color = Color.White.copy(alpha = 0.8f)
                    )
                }
            }
        }

        // Stats Dashboard
        Text(
            text = if (appLanguage == com.example.ui.components.AppLanguage.HINDI) "साधना आँकड़े (Statistics)" else "Practice Statistics",
            fontSize = 17.sp,
            fontWeight = FontWeight.Bold,
            color = DivineGold,
            modifier = Modifier.padding(bottom = 10.dp, start = 4.dp)
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 20.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Stat 1: Read shlokas
            GlassCard(modifier = Modifier.weight(1.1f)) {
                Icon(imageVector = Icons.Default.MenuBook, contentDescription = "Read", tint = DivineGold)
                Text(
                    text = totalReadCount.toString(),
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    modifier = Modifier.padding(top = 4.dp)
                )
                Text(
                    text = if (appLanguage == com.example.ui.components.AppLanguage.HINDI) "पढ़े गए श्लोक" else "Shlokas Read",
                    fontSize = 11.sp,
                    color = Color.White.copy(alpha = 0.7f)
                )
            }

            // Stat 2: Saved bookmarks
            GlassCard(modifier = Modifier.weight(1f)) {
                Icon(imageVector = Icons.Default.Bookmark, contentDescription = "Bookmarks", tint = Saffron)
                Text(
                    text = bookmarks.size.toString(),
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    modifier = Modifier.padding(top = 4.dp)
                )
                Text(
                    text = if (appLanguage == com.example.ui.components.AppLanguage.HINDI) "सहेजे गए श्लोक" else "Bookmarks",
                    fontSize = 11.sp,
                    color = Color.White.copy(alpha = 0.7f)
                )
            }

            // Stat 3: Notes written
            GlassCard(modifier = Modifier.weight(1f)) {
                Icon(imageVector = Icons.Default.Notes, contentDescription = "Notes", tint = DivineGold)
                Text(
                    text = totalNotesCount.toString(),
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    modifier = Modifier.padding(top = 4.dp)
                )
                Text(
                    text = if (appLanguage == com.example.ui.components.AppLanguage.HINDI) "आध्यात्मिक नोट्स" else "Spiritual Notes",
                    fontSize = 11.sp,
                    color = Color.White.copy(alpha = 0.7f)
                )
            }
        }

        // Spiritual Achievements Board
        Text(
            text = if (appLanguage == com.example.ui.components.AppLanguage.HINDI) "आध्यात्मिक उपाधियाँ (Spiritual Achievements)" else "Spiritual Titles & Achievements",
            fontSize = 17.sp,
            fontWeight = FontWeight.Bold,
            color = DivineGold,
            modifier = Modifier.padding(bottom = 10.dp, start = 4.dp)
        )

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Achievement 1: First Step
            AchievementItem(
                title = if (appLanguage == com.example.ui.components.AppLanguage.HINDI) "जिज्ञासु साधक (The Seeker)" else "The Seeker (जिज्ञासु साधक)",
                desc = if (appLanguage == com.example.ui.components.AppLanguage.HINDI) "प्रथम बार भगवद्गीता के किसी श्लोक को एकाग्र होकर पढ़ना।" else "Sustain absolute focus to digest your first divine shloka.",
                unlocked = achievementFirstRead
            )

            // Achievement 2: Note taker
            AchievementItem(
                title = if (appLanguage == com.example.ui.components.AppLanguage.HINDI) "मननशील योगी (The Thinker)" else "The Thinker (मननशील योगी)",
                desc = if (appLanguage == com.example.ui.components.AppLanguage.HINDI) "श्लोक पर अपनी विचार-टिप्पणी सहेजकर ज्ञान का मनन करना।" else "Inscribe personal spiritual annotations for deep contemplation.",
                unlocked = achievementFirstNote
            )

            // Achievement 3: Chat with Krishna
            AchievementItem(
                title = if (appLanguage == com.example.ui.components.AppLanguage.HINDI) "शरणार्थी भक्त (The Devotee)" else "The Devotee (शरणार्थी भक्त)",
                desc = if (appLanguage == com.example.ui.components.AppLanguage.HINDI) "कठिनाइयों के समाधान हेतु साक्षात् कृष्ण एआई से संवाद करना।" else "Converse with Krishna AI guidance tool to solve life's dilemmas.",
                unlocked = achievementChat
            )

            // Achievement 4: deep devotion
            AchievementItem(
                title = if (appLanguage == com.example.ui.components.AppLanguage.HINDI) "स्थितप्रज्ञ ज्ञानी (The Enlightened)" else "The Enlightened (स्थितप्रज्ञ)",
                desc = if (appLanguage == com.example.ui.components.AppLanguage.HINDI) "काफी संख्या में श्लोकों का गूढ़ स्वाध्याय सम्पन्न करना।" else "Carry out comprehensive study on numerous sacred shlokas.",
                unlocked = achievementDeepStudy
            )
        }

        // Action tools (e.g. clear reading history)
        if (history.isNotEmpty()) {
            GoldDivider(modifier = Modifier.padding(vertical = 12.dp))

            Button(
                onClick = { viewModel.clearAllHistory() },
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error),
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(imageVector = Icons.Default.Delete, contentDescription = "Clear History")
                Spacer(modifier = Modifier.width(8.dp))
                val clearText = if (appLanguage == com.example.ui.components.AppLanguage.HINDI) "पठित इतिहास मिटाएं (Clear History)" else "Clear Reading History"
                Text(clearText)
            }
        }

        Spacer(modifier = Modifier.height(80.dp))
    }
}

@Composable
fun AchievementItem(
    title: String,
    desc: String,
    unlocked: Boolean
) {
    GlassCard(
        modifier = Modifier.fillMaxWidth().alphaIf(!unlocked)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .background(
                        if (unlocked) Saffron.copy(alpha = 0.25f) else Color.White.copy(alpha = 0.05f),
                        CircleShape
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = if (unlocked) Icons.Default.Stars else Icons.Default.Lock,
                    contentDescription = "Achievement State",
                    tint = if (unlocked) DivineGold else Color.Gray,
                    modifier = Modifier.size(24.dp)
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (unlocked) DivineGold else Color.White.copy(alpha = 0.5f)
                )
                Text(
                    text = desc,
                    fontSize = 12.sp,
                    color = if (unlocked) Color.White.copy(alpha = 0.82f) else Color.White.copy(alpha = 0.4f)
                )
            }
        }
    }
}

// Simple modifier helper
fun Modifier.alphaIf(condition: Boolean): Modifier = if (condition) {
    this.then(Modifier.drawWithContent { drawContent() }) // No change- placeholder
} else {
    this.then(Modifier.graphicsLayer(alpha = 0.45f))
}
