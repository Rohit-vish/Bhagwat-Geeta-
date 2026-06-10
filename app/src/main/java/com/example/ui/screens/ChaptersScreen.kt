package com.example.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.Chapter
import com.example.ui.components.GlassCard
import com.example.ui.components.Localization
import com.example.ui.theme.DivineGold
import com.example.ui.theme.Saffron
import com.example.viewmodel.GitaViewModel

@Composable
fun ChaptersScreen(
    viewModel: GitaViewModel,
    onNavigateToChapter: (Chapter) -> Unit
) {
    val chapters by viewModel.chapters.collectAsState()
    val appLanguage by viewModel.appLanguage.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
    ) {
        Spacer(modifier = Modifier.height(28.dp))

        Text(
            text = Localization.get("all_chapters_title", appLanguage),
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = DivineGold,
            modifier = Modifier.padding(bottom = 16.dp, top = 12.dp)
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            contentPadding = PaddingValues(bottom = 80.dp)
        ) {
            items(chapters) { chapter ->
                GlassCard(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onNavigateToChapter(chapter) },
                    cornerRadius = 18.dp
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "${Localization.get("chapter_prefix", appLanguage)} ${chapter.number}",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            color = Saffron
                        )

                        Text(
                            text = String.format(Localization.get("shlokas_count", appLanguage), chapter.totalShlokas),
                            fontSize = 12.sp,
                            color = Saffron,
                            fontWeight = FontWeight.Medium
                        )
                    }

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = chapter.sanskritName,
                        fontSize = 19.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )

                    Text(
                        text = "(${Localization.getLocalizedChapterName(chapter.number, chapter.sanskritName, chapter.hindiName, appLanguage)})",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Medium,
                        color = DivineGold,
                        modifier = Modifier.padding(bottom = 8.dp)
                    )

                    Text(
                        text = Localization.getLocalizedChapterDescription(chapter.number, chapter.description, appLanguage),
                        fontSize = 13.sp,
                        color = Color.White.copy(alpha = 0.8f),
                        lineHeight = 20.sp
                    )
                }
            }
        }
    }
}
