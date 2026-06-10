package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.Chapter
import com.example.ui.components.GlassCard
import com.example.ui.components.GoldDivider
import com.example.ui.components.GoldGlassCard
import com.example.ui.components.Localization
import com.example.ui.theme.DivineGold
import com.example.ui.theme.Saffron
import com.example.viewmodel.GitaViewModel

@Composable
fun HomeScreen(
    viewModel: GitaViewModel,
    onNavigateToChapter: (Chapter) -> Unit,
    onNavigateToChat: () -> Unit,
    onNavigateToShloka: (Int, Int) -> Unit
) {
    val dailyShloka by viewModel.dailyShloka.collectAsState()
    val chapters by viewModel.chapters.collectAsState()
    val history by viewModel.history.collectAsState()
    val appLanguage by viewModel.appLanguage.collectAsState()
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .padding(16.dp)
    ) {
        Spacer(modifier = Modifier.height(28.dp))

        // Divine Krishna Banner / Welcome
        GoldGlassCard(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            cornerRadius = 24.dp
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Divine Symbol representation
                Box(
                    modifier = Modifier
                        .size(64.dp)
                        .background(
                            Brush.linearGradient(listOf(Saffron, DivineGold)),
                            shape = CircleShape
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.AutoAwesome,
                        contentDescription = "Spiritual Symbol",
                        tint = Color.White,
                        modifier = Modifier.size(36.dp)
                    )
                }

                Spacer(modifier = Modifier.width(16.dp))

                Column {
                    Text(
                        text = Localization.get("app_title", appLanguage),
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = DivineGold,
                        letterSpacing = 1.sp
                    )
                    Text(
                        text = Localization.get("app_subtitle", appLanguage),
                        fontSize = 14.sp,
                        color = Color.White.copy(alpha = 0.8f)
                    )
                }
            }

            GoldDivider(modifier = Modifier.padding(vertical = 12.dp))

            Text(
                text = "नैनं छिन्दन्ति शस्त्राणि नैनं दहति पावकः।\nन चैनं क्लेदयन्त्यापो न शोषयति मारुतः॥",
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = Saffron,
                textAlign = TextAlign.Center,
                lineHeight = 22.sp,
                modifier = Modifier.fillMaxWidth()
            )
        }

        // Ask Krishna Card (Krishna AI Guide Chatbot link)
        GlassCard(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp)
                .clickable { onNavigateToChat() },
            cornerRadius = 20.dp
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .background(Color(0x33FFB366), shape = CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Forum,
                        contentDescription = "Chat",
                        tint = Saffron,
                        modifier = Modifier.size(28.dp)
                    )
                }

                Spacer(modifier = Modifier.width(16.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = Localization.get("krishna_ai_title", appLanguage),
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = DivineGold
                    )
                    Text(
                        text = Localization.get("krishna_ai_subtitle", appLanguage),
                        fontSize = 12.sp,
                        color = Color.White.copy(alpha = 0.7f),
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                Icon(
                    imageVector = Icons.Default.ArrowForwardIos,
                    contentDescription = "Go",
                    tint = DivineGold,
                    modifier = Modifier.size(16.dp)
                )
            }
        }

        // Quote of the day
        dailyShloka?.let { shloka ->
            Text(
                text = Localization.get("today_quote_title", appLanguage),
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = DivineGold,
                modifier = Modifier.padding(bottom = 8.dp, start = 4.dp)
            )

            GoldGlassCard(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp)
                    .clickable { onNavigateToShloka(shloka.chapterNumber, shloka.shlokaNumber) }
            ) {
                Text(
                    text = "${Localization.get("chapter_prefix", appLanguage)} ${shloka.chapterNumber} • ${Localization.get("shloka_prefix", appLanguage)} ${shloka.shlokaNumber}",
                    fontSize = 12.sp,
                    color = Saffron,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(bottom = 6.dp)
                )

                Text(
                     text = shloka.sanskritText,
                     fontSize = 14.sp,
                     fontWeight = FontWeight.Medium,
                     color = Color.White,
                     textAlign = TextAlign.Center,
                     lineHeight = 22.sp,
                     modifier = Modifier
                         .fillMaxWidth()
                         .padding(vertical = 4.dp)
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = shloka.hindiTranslation,
                    fontSize = 13.sp,
                    color = Color.White.copy(alpha = 0.85f),
                    overflow = TextOverflow.Ellipsis,
                    maxLines = 3,
                    lineHeight = 18.sp
                )

                Spacer(modifier = Modifier.height(10.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = Localization.get("read_wisdom", appLanguage),
                        fontSize = 12.sp,
                        color = DivineGold,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Icon(
                        imageVector = Icons.Default.MenuBook,
                        contentDescription = "Read Shloka",
                        tint = DivineGold,
                        modifier = Modifier.size(16.dp)
                    )
                }
            }
        }

        // Continue Reading history
        if (history.isNotEmpty()) {
            Text(
                text = Localization.get("continue_reading", appLanguage),
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = DivineGold,
                modifier = Modifier.padding(bottom = 8.dp, start = 4.dp)
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                history.take(3).forEach { hist ->
                    GlassCard(
                        modifier = Modifier
                            .weight(1f)
                            .clickable { onNavigateToShloka(hist.chapterNumber, hist.shlokaNumber) },
                        cornerRadius = 12.dp
                    ) {
                        Text(
                            text = "${Localization.get("chapter_prefix", appLanguage)} ${hist.chapterNumber}",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            color = Saffron
                        )
                        Text(
                            text = "${Localization.get("shloka_prefix", appLanguage)} ${hist.shlokaNumber}",
                            fontSize = 11.sp,
                            color = Color.White.copy(alpha = 0.7f),
                            modifier = Modifier.padding(top = 2.dp)
                        )
                    }
                }
            }
        }

        // Chapter quick access
        Text(
            text = Localization.get("quick_chapter_access", appLanguage),
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = DivineGold,
            modifier = Modifier.padding(bottom = 8.dp, start = 4.dp)
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            chapters.take(2).forEach { chapter ->
                GlassCard(
                    modifier = Modifier
                        .weight(1f)
                        .clickable { onNavigateToChapter(chapter) },
                    cornerRadius = 16.dp
                ) {
                    Text(
                        text = "${Localization.get("chapter_prefix", appLanguage)} ${chapter.number}",
                        fontSize = 12.sp,
                        color = Saffron,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = Localization.getLocalizedChapterName(chapter.number, chapter.sanskritName, chapter.hindiName, appLanguage),
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = String.format(Localization.get("shlokas_count", appLanguage), chapter.totalShlokas),
                        fontSize = 11.sp,
                        color = Color.White.copy(alpha = 0.6f)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(60.dp))
    }
}
