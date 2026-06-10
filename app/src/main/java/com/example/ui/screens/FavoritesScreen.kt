package com.example.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BookmarkRemove
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.Bookmark
import com.example.ui.components.GlassCard
import com.example.ui.components.GoldDivider
import com.example.ui.components.Localization
import com.example.ui.theme.DivineGold
import com.example.ui.theme.Saffron
import com.example.viewmodel.GitaViewModel

@Composable
fun FavoritesScreen(
    viewModel: GitaViewModel,
    onNavigateToShloka: (Int, Int) -> Unit
) {
    val bookmarks by viewModel.bookmarks.collectAsState()
    val chapters by viewModel.chapters.collectAsState()
    val appLanguage by viewModel.appLanguage.collectAsState()

    var searchQuery by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
    ) {
        Spacer(modifier = Modifier.height(28.dp))

        Text(
            text = if (appLanguage == com.example.ui.components.AppLanguage.HINDI) "पसंदीदा श्लोक (Saved Notes)" else "Favorites & Saved Notes",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = DivineGold,
            modifier = Modifier.padding(bottom = 16.dp, top = 12.dp)
        )

        // Search in bookmarks
        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            placeholder = { Text(if (appLanguage == com.example.ui.components.AppLanguage.HINDI) "पसंदीदा श्लोकों में खोजें..." else "Search in bookmarks...", color = Color.White.copy(alpha = 0.5f)) },
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            leadingIcon = { Icon(imageVector = Icons.Default.Search, contentDescription = "Search", tint = DivineGold) },
            colors = TextFieldDefaults.colors(
                focusedContainerColor = Color(0x13FFFFFF),
                unfocusedContainerColor = Color(0x0AFFFFFF),
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White,
                focusedIndicatorColor = DivineGold
            )
        )

        val filteredBookmarks = remember(bookmarks, searchQuery, appLanguage) {
            if (searchQuery.trim().isEmpty()) bookmarks
            else {
                bookmarks.filter { 
                    it.notes.contains(searchQuery, ignoreCase = true) ||
                    "${Localization.get("chapter_prefix", appLanguage)} ${it.chapterNumber}".contains(searchQuery, ignoreCase = true) ||
                    "${Localization.get("shloka_prefix", appLanguage)} ${it.shlokaNumber}".contains(searchQuery, ignoreCase = true)
                }
            }
        }

        if (filteredBookmarks.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(
                        imageVector = Icons.Default.MenuBook,
                        contentDescription = "No bookmarks",
                        tint = Saffron.copy(alpha = 0.5f),
                        modifier = Modifier.size(64.dp)
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = if (searchQuery.isEmpty()) {
                            if (appLanguage == com.example.ui.components.AppLanguage.HINDI) "कोई पसंदीदा श्लोक सहेजा नहीं गया है।" else "No bookmarked shlokas found."
                        } else {
                            if (appLanguage == com.example.ui.components.AppLanguage.HINDI) "कोई मेल नहीं मिला।" else "No matches found."
                        },
                        fontSize = 15.sp,
                        color = Color.White.copy(alpha = 0.7f),
                        fontWeight = FontWeight.Medium
                    )
                    Text(
                        text = if (appLanguage == com.example.ui.components.AppLanguage.HINDI) "श्लोक पढ़ते समय बुकमार्क बटन दबाकर उन्हें यहाँ सहेजें।" else "While reading, tap the bookmark icon to save shlokas here.",
                        fontSize = 12.sp,
                        color = Color.White.copy(alpha = 0.5f),
                        modifier = Modifier.padding(top = 4.dp),
                        textAlign = androidx.compose.ui.text.style.TextAlign.Center
                    )
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                contentPadding = PaddingValues(bottom = 80.dp)
            ) {
                items(filteredBookmarks) { bookmark ->
                    val resolvedChapter = chapters.find { it.number == bookmark.chapterNumber }

                    GlassCard(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onNavigateToShloka(bookmark.chapterNumber, bookmark.shlokaNumber) },
                        cornerRadius = 16.dp
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                val chName = resolvedChapter?.let { Localization.getLocalizedChapterName(it.number, it.sanskritName, it.hindiName, appLanguage) } ?: ""
                                Text(
                                    text = "${Localization.get("chapter_prefix", appLanguage)} ${bookmark.chapterNumber}: $chName",
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Saffron
                                )
                                Text(
                                    text = "${Localization.get("shloka_prefix", appLanguage)} ${bookmark.shlokaNumber}",
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = DivineGold,
                                    modifier = Modifier.padding(top = 2.dp)
                                )
                            }

                            Row {
                                IconButton(onClick = { 
                                    // Remove bookmark
                                    viewModel.selectShloka(
                                        com.example.data.Shloka(
                                            chapterNumber = bookmark.chapterNumber,
                                            shlokaNumber = bookmark.shlokaNumber,
                                            sanskritText = "",
                                            hindiTranslation = "",
                                            meaning = "",
                                            lifeLesson = ""
                                        )
                                    )
                                    viewModel.toggleBookmark()
                                }) {
                                    Icon(
                                        imageVector = Icons.Default.BookmarkRemove,
                                        contentDescription = "Remove Bookmark",
                                        tint = Saffron
                                    )
                                }

                                Icon(
                                    imageVector = Icons.Default.ChevronRight,
                                    contentDescription = "Open",
                                    tint = Color.White,
                                    modifier = Modifier
                                        .align(Alignment.CenterVertically)
                                        .size(20.dp)
                                )
                            }
                        }

                        if (bookmark.notes.trim().isNotEmpty()) {
                            GoldDivider(modifier = Modifier.padding(vertical = 10.dp))
                            Text(
                                text = if (appLanguage == com.example.ui.components.AppLanguage.HINDI) "मेरी निजी टिप्पणी (Notes):" else "My Personal Notes:",
                                fontSize = 11.sp,
                                color = Saffron,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = bookmark.notes,
                                fontSize = 13.sp,
                                color = Color.White,
                                modifier = Modifier.padding(top = 4.dp),
                                lineHeight = 18.sp
                            )
                        }
                    }
                }
            }
        }
    }
}
