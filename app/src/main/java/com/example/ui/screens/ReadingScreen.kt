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
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.EditNote
import androidx.compose.material.icons.outlined.Share
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.Chapter
import com.example.data.Shloka
import com.example.ui.components.GlassCard
import com.example.ui.components.GoldDivider
import com.example.ui.components.GoldGlassCard
import com.example.ui.components.Localization
import com.example.ui.theme.*
import com.example.viewmodel.GitaViewModel

@Composable
fun ReadingScreen(
    viewModel: GitaViewModel,
    onNavigateBack: () -> Unit
) {
    val chapter by viewModel.selectedChapter.collectAsState()
    val shloka by viewModel.selectedShloka.collectAsState()
    val currentIndex by viewModel.currentShlokaIndex.collectAsState()
    val loading by viewModel.shlokaLoading.collectAsState()
    val isBookmarked by viewModel.isBookmarked.collectAsState()
    val appLanguage by viewModel.appLanguage.collectAsState()

    val isPlaying by viewModel.isPlaying.collectAsState()
    val playbackSpeed by viewModel.playbackSpeed.collectAsState()
    val textProgress by viewModel.textProgress.collectAsState()

    var showNotesDialog by remember { mutableStateOf(false) }
    var noteText by remember { mutableStateOf("") }
    var showShlokaListDialog by remember { mutableStateOf(false) }

    val bookmarks by viewModel.bookmarks.collectAsState()

    // Sync note text when opening shloka
    LaunchedEffect(shloka, bookmarks) {
        val currentBookmark = bookmarks.find { 
            it.chapterNumber == shloka?.chapterNumber && it.shlokaNumber == shloka?.shlokaNumber 
        }
        noteText = currentBookmark?.notes ?: ""
    }

    val scrollState = rememberScrollState()
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .padding(16.dp)
    ) {
        Spacer(modifier = Modifier.height(28.dp))

        // Back and Title
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp, top = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = onNavigateBack,
                colors = IconButtonDefaults.iconButtonColors(contentColor = DivineGold)
            ) {
                Icon(imageVector = Icons.Default.ArrowBack, contentDescription = "Back")
            }

            Spacer(modifier = Modifier.width(8.dp))

            Column {
                Text(
                    text = chapter?.let { Localization.getLocalizedChapterName(it.number, it.sanskritName, it.hindiName, appLanguage) } ?: Localization.get("app_title", appLanguage),
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = DivineGold
                )
                Text(
                    text = "${Localization.get("chapter_prefix", appLanguage)} ${chapter?.number ?: 0} • ${String.format(Localization.get("shlokas_count", appLanguage), chapter?.totalShlokas ?: 0)}",
                    fontSize = 12.sp,
                    color = Color.White.copy(alpha = 0.7f)
                )
            }
        }

        // Shloka navigation selectors
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = { viewModel.prevShloka() },
                enabled = currentIndex > 1,
                colors = IconButtonDefaults.iconButtonColors(
                    contentColor = DivineGold,
                    disabledContentColor = Color.White.copy(alpha = 0.2f)
                )
            ) {
                Icon(imageVector = Icons.Default.ArrowBackIosNew, contentDescription = "Previous")
            }

            GlassCard(
                modifier = Modifier
                    .widthIn(min = 150.dp)
                    .clickable { showShlokaListDialog = true },
                cornerRadius = 12.dp
            ) {
                Text(
                    text = "${Localization.get("shloka_prefix", appLanguage)} $currentIndex / ${chapter?.totalShlokas ?: 0} ▾",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    color = DivineGold,
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 10.dp, horizontal = 12.dp)
                )
            }

            IconButton(
                onClick = { viewModel.nextShloka() },
                enabled = currentIndex < (chapter?.totalShlokas ?: 500),
                colors = IconButtonDefaults.iconButtonColors(
                    contentColor = DivineGold,
                    disabledContentColor = Color.White.copy(alpha = 0.2f)
                )
            ) {
                Icon(imageVector = Icons.Default.ArrowForwardIos, contentDescription = "Next")
            }
        }

        if (loading) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(300.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    CircularProgressIndicator(color = DivineGold)
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = Localization.get("loading_text", appLanguage),
                        fontSize = 14.sp,
                        color = Color.White,
                        textAlign = TextAlign.Center
                    )
                }
            }
        } else {
            shloka?.let { currentShloka ->
                // Shloka Text Card
                GoldGlassCard(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 16.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "॥ ${Localization.get("shloka_prefix", appLanguage)} $currentIndex ॥",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold,
                            color = DivineGold
                        )

                        // Quick tool buttons
                        Row {
                            IconButton(onClick = { viewModel.toggleBookmark() }) {
                                Icon(
                                    imageVector = if (isBookmarked) Icons.Default.Bookmark else Icons.Outlined.BookmarkBorder,
                                    contentDescription = "Bookmark",
                                    tint = if (isBookmarked) Saffron else Color.White
                                )
                            }
                            IconButton(onClick = { showNotesDialog = true }) {
                                Icon(
                                    imageVector = Icons.Outlined.EditNote,
                                    contentDescription = "Edit Notes",
                                    tint = if (noteText.isNotEmpty()) DivineGold else Color.White
                                )
                            }
                            IconButton(onClick = {
                                // Simple share text
                                val shareMainTitle = Localization.get("app_title", appLanguage)
                                val chPre = Localization.get("chapter_prefix", appLanguage)
                                val shPre = Localization.get("shloka_prefix", appLanguage)
                                val transPre = Localization.get("hindi_translation_title", appLanguage)
                                val sendIntent = android.content.Intent().apply {
                                    action = android.content.Intent.ACTION_SEND
                                    putExtra(
                                        android.content.Intent.EXTRA_TEXT,
                                        "$shareMainTitle - $chPre ${currentShloka.chapterNumber}, $shPre ${currentShloka.shlokaNumber}\n\n${currentShloka.sanskritText}\n\n$transPre: ${currentShloka.hindiTranslation}\n\nApp: $shareMainTitle"
                                    )
                                    type = "text/plain"
                                }
                                val shareIntent = android.content.Intent.createChooser(sendIntent, null)
                                context.startActivity(shareIntent)
                             }) {
                                Icon(imageVector = Icons.Outlined.Share, contentDescription = "Share", tint = Color.White)
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = currentShloka.sanskritText,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White,
                        lineHeight = 32.sp,
                        textAlign = TextAlign.Center,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 12.dp)
                    )

                    GoldDivider(modifier = Modifier.padding(vertical = 12.dp))

                    // Text spoken highlight progress bar
                    if (isPlaying && textProgress.isNotEmpty()) {
                        Card(
                            colors = CardDefaults.cardColors(containerColor = Saffron.copy(alpha = 0.2f)),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(bottom = 8.dp)
                        ) {
                            val audioRecitingLabel = if (appLanguage == com.example.ui.components.AppLanguage.HINDI) "बोल रहा है" else "Chanting"
                            Text(
                                text = "🔔 $audioRecitingLabel: $textProgress",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = Saffron,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                            )
                        }
                    }

                    // Audio controls bar
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 6.dp),
                        horizontalArrangement = Arrangement.SpaceEvenly,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Button(
                            onClick = {
                                if (isPlaying) viewModel.pauseAudio() else viewModel.playAudio()
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = Saffron)
                        ) {
                            Icon(
                                imageVector = if (isPlaying) Icons.Default.Pause else Icons.Default.PlayArrow,
                                contentDescription = "Play/Pause"
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(if (isPlaying) Localization.get("audio_pause", appLanguage) else Localization.get("audio_play", appLanguage), fontSize = 13.sp)
                        }

                        Button(
                            onClick = { viewModel.stopAudio() },
                            colors = ButtonDefaults.buttonColors(containerColor = Color.White.copy(alpha = 0.15f)),
                            enabled = isPlaying
                        ) {
                            Icon(imageVector = Icons.Default.Stop, contentDescription = "Stop")
                        }

                        // Playback Speed Toggle
                        TextButton(onClick = {
                            val nextSpeed = when (playbackSpeed) {
                                0.75f -> 1.0f
                                1.0f -> 1.25f
                                1.25f -> 1.5f
                                else -> 0.75f
                            }
                            viewModel.setSpeed(nextSpeed)
                        }) {
                            Text(
                                text = "${playbackSpeed}x ⚙️",
                                fontSize = 13.sp,
                                color = DivineGold,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }

                // Translation Card
                GlassCard(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 16.dp)
                ) {
                    Text(
                        text = Localization.get("hindi_translation_title", appLanguage),
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        color = Saffron,
                        modifier = Modifier.padding(bottom = 6.dp)
                    )

                    val translationText = if (appLanguage == com.example.ui.components.AppLanguage.ENGLISH && currentShloka.englishTranslation.isNotEmpty()) {
                        currentShloka.englishTranslation
                    } else {
                        currentShloka.hindiTranslation
                    }

                    Text(
                        text = translationText,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color.White,
                        lineHeight = 22.sp
                    )
                }

                // Meaning Card
                GlassCard(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 16.dp)
                ) {
                    Text(
                        text = Localization.get("meaning_title", appLanguage),
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        color = DivineGold,
                        modifier = Modifier.padding(bottom = 6.dp)
                    )

                    val meaningText = if (appLanguage == com.example.ui.components.AppLanguage.ENGLISH && currentShloka.englishMeaning.isNotEmpty()) {
                        currentShloka.englishMeaning
                    } else {
                        currentShloka.meaning
                    }

                    Text(
                        text = meaningText,
                        fontSize = 14.sp,
                        color = Color.White.copy(alpha = 0.9f),
                        lineHeight = 22.sp
                    )
                }

                // Life Lesson Card (व्यावहारिक जीवन संदेश)
                GoldGlassCard(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 40.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.Lightbulb,
                            contentDescription = "Life Lesson",
                            tint = DivineGold,
                            modifier = Modifier.size(24.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = Localization.get("life_lesson_title", appLanguage),
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold,
                            color = DivineGold
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    val lifeLessonText = if (appLanguage == com.example.ui.components.AppLanguage.ENGLISH && currentShloka.englishLifeLesson.isNotEmpty()) {
                        currentShloka.englishLifeLesson
                    } else {
                        currentShloka.lifeLesson
                    }

                    Text(
                        text = lifeLessonText,
                        fontSize = 14.sp,
                        color = Color.White,
                        lineHeight = 22.sp,
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(80.dp))
    }

    // Notes Dialog
    if (showNotesDialog && shloka != null) {
        val activeShloka = shloka!!
        val notesTitleText = if (appLanguage == com.example.ui.components.AppLanguage.HINDI) "अध्याय ${activeShloka.chapterNumber} श्लोक ${activeShloka.shlokaNumber} पर प्रविष्टि" else "Note on Chapter ${activeShloka.chapterNumber} Shloka ${activeShloka.shlokaNumber}"
        val fieldLabelStr = if (appLanguage == com.example.ui.components.AppLanguage.HINDI) "अपनी आध्यात्मिक टिप्पणी दर्ज करें" else "Enter your spiritual notes"
        val saveTextStr = if (appLanguage == com.example.ui.components.AppLanguage.HINDI) "सहेजें (Save)" else "Save"
        val cancelTextStr = if (appLanguage == com.example.ui.components.AppLanguage.HINDI) "रद्द करें" else "Cancel"
        
        AlertDialog(
            onDismissRequest = { showNotesDialog = false },
            title = {
                    Text(
                        notesTitleText,
                        fontWeight = FontWeight.Bold,
                        color = DivineGold
                    )
            },
            text = {
                OutlinedTextField(
                    value = noteText,
                    onValueChange = { noteText = it },
                    label = { Text(fieldLabelStr) },
                    modifier = Modifier.fillMaxWidth(),
                    minLines = 3,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = DivineGold,
                        unfocusedBorderColor = Color.Gray,
                        focusedLabelColor = DivineGold
                    )
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        viewModel.updateBookmarkNotes(activeShloka.chapterNumber, activeShloka.shlokaNumber, noteText)
                        showNotesDialog = false
                    }
                ) {
                    Text(saveTextStr, color = Saffron, fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { showNotesDialog = false }) {
                    Text(cancelTextStr)
                }
            },
            containerColor = DeepSurfaceBlue
        )
    }

    if (showShlokaListDialog && chapter != null) {
        val activeChapter = chapter!!
        val dialogTitleText = if (appLanguage == com.example.ui.components.AppLanguage.HINDI) "श्लोक चुनें (Select Shloka)" else "Select Shloka"
        val closeTextStr = if (appLanguage == com.example.ui.components.AppLanguage.HINDI) "बंद करें" else "Close"
        
        AlertDialog(
            onDismissRequest = { showShlokaListDialog = false },
            title = {
                Text(
                    dialogTitleText,
                    fontWeight = FontWeight.Bold,
                    color = DivineGold
                )
            },
            text = {
                Box(modifier = Modifier.fillMaxWidth().height(320.dp)) {
                    androidx.compose.foundation.lazy.grid.LazyVerticalGrid(
                        columns = androidx.compose.foundation.lazy.grid.GridCells.Fixed(5),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(activeChapter.totalShlokas) { index ->
                            val shlokaNo = index + 1
                            val isSelected = shlokaNo == currentIndex
                            Box(
                                modifier = Modifier
                                    .size(44.dp)
                                    .clip(RoundedCornerShape(8.dp))
                                    .background(
                                        if (isSelected) Saffron else Color(0x22FFFFFF)
                                    )
                                    .clickable {
                                        viewModel.loadShlokaByNumber(activeChapter.number, shlokaNo)
                                        showShlokaListDialog = false
                                    },
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = shlokaNo.toString(),
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = if (isSelected) Color.White else DivineGold
                                )
                            }
                        }
                    }
                }
            },
            confirmButton = {},
            dismissButton = {
                TextButton(onClick = { showShlokaListDialog = false }) {
                    Text(closeTextStr)
                }
            },
            containerColor = DeepSurfaceBlue
        )
    }
}
