package com.example.ui.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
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
import com.example.ui.theme.DivineGold
import com.example.ui.theme.Saffron
import com.example.viewmodel.GitaViewModel
import kotlinx.coroutines.delay

@Composable
fun ListeningScreen(
    viewModel: GitaViewModel,
    onNavigateToRead: () -> Unit
) {
    val chapters by viewModel.chapters.collectAsState()
    val shloka by viewModel.selectedShloka.collectAsState()
    val selectedChapter by viewModel.selectedChapter.collectAsState()
    val appLanguage by viewModel.appLanguage.collectAsState()

    val isPlaying by viewModel.isPlaying.collectAsState()
    val textProgress by viewModel.textProgress.collectAsState()
    val playbackSpeed by viewModel.playbackSpeed.collectAsState()

    val scrollState = rememberScrollState()

    // Sleep Timer states
    var sleepTimerMinutes by remember { mutableStateOf(0) }
    var secondsRemaining by remember { mutableStateOf(0) }
    var showTimerDialog by remember { mutableStateOf(false) }

    // Rotating Chakra (Sudarshan Chakra) Animation when playing
    val infiniteTransition = rememberInfiniteTransition(label = "Chakra Rotation")
    val angle by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(8000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "Rotation Angle"
    )

    // Trigger local countdown for sleep timer
    LaunchedEffect(sleepTimerMinutes, secondsRemaining) {
        if (sleepTimerMinutes > 0 || secondsRemaining > 0) {
            if (secondsRemaining <= 0) {
                if (sleepTimerMinutes > 0) {
                    sleepTimerMinutes -= 1
                    secondsRemaining = 60
                }
            }
            while (secondsRemaining > 0 && isPlaying) {
                delay(1000)
                secondsRemaining -= 1
            }
            if (sleepTimerMinutes == 0 && secondsRemaining == 0) {
                // Shut down playback
                viewModel.stopAudio()
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .padding(16.dp)
    ) {
        Spacer(modifier = Modifier.height(28.dp))

        Text(
            text = if (appLanguage == com.example.ui.components.AppLanguage.HINDI) "श्रवण साधना (Listening Mode)" else "Sacred Listening Mode",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = DivineGold,
            modifier = Modifier.padding(bottom = 16.dp, top = 12.dp)
        )

        // Player Console Screen
        GoldGlassCard(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 20.dp)
        ) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = if (appLanguage == com.example.ui.components.AppLanguage.HINDI) "श्रीमद भागवत गीता निरन्तर पाठ" else "Continuous Shrimad Bhagavad Gita Recitation",
                    fontSize = 11.sp,
                    color = Saffron,
                    fontWeight = FontWeight.Bold
                )

                // Chakra Animation Area
                Box(
                    modifier = Modifier
                        .padding(vertical = 24.dp)
                        .size(160.dp),
                    contentAlignment = Alignment.Center
                ) {
                    // Outer aura glow
                    Box(
                        modifier = Modifier
                            .size(150.dp)
                            .background(
                                Brush.radialGradient(
                                    colors = listOf(
                                        Saffron.copy(alpha = if (isPlaying) 0.3f else 0.08f),
                                        Color.Transparent
                                    )
                                )
                            )
                    )

                    // The Sudarshan Chakra representation
                    Icon(
                        imageVector = Icons.Default.AutoAwesome,
                        contentDescription = "Sudarshan Chakra",
                        tint = if (isPlaying) DivineGold else Color.White.copy(alpha = 0.45f),
                        modifier = Modifier
                            .size(120.dp)
                            .rotate(if (isPlaying) angle else 0f)
                    )

                    Icon(
                        imageVector = Icons.Default.Audiotrack,
                        contentDescription = "Music",
                        tint = Saffron,
                        modifier = Modifier.size(36.dp)
                    )
                }

                Text(
                    text = selectedChapter?.let { Localization.getLocalizedChapterName(it.number, it.sanskritName, it.hindiName, appLanguage) } ?: (if (appLanguage == com.example.ui.components.AppLanguage.HINDI) "अध्याय चुनें" else "Choose Chapter"),
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )

                shloka?.let { activeShloka ->
                    Text(
                        text = "${Localization.get("chapter_prefix", appLanguage)} ${activeShloka.chapterNumber} • ${Localization.get("shloka_prefix", appLanguage)} ${activeShloka.shlokaNumber}",
                        fontSize = 13.sp,
                        color = DivineGold,
                        modifier = Modifier.padding(top = 4.dp)
                    )

                    if (isPlaying && textProgress.isNotEmpty()) {
                        Text(
                            text = "🔴 $textProgress",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = Saffron,
                            modifier = Modifier.padding(top = 8.dp)
                        )
                    }
                }

                GoldDivider(modifier = Modifier.padding(vertical = 16.dp))

                // Playback speed and Sleep Timer status rows
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Speeds
                    Row(
                        modifier = Modifier.clickable {
                            val nextSpeed = when (playbackSpeed) {
                                0.75f -> 1.0f
                                1.0f -> 1.25f
                                1.25f -> 1.5f
                                else -> 0.75f
                            }
                            viewModel.setSpeed(nextSpeed)
                        },
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(imageVector = Icons.Default.Speed, contentDescription = "Speed", tint = DivineGold, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("${playbackSpeed}x", fontSize = 13.sp, color = DivineGold, fontWeight = FontWeight.Bold)
                    }

                    // Sleep timer triggers
                    Row(
                        modifier = Modifier.clickable { showTimerDialog = true },
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(imageVector = Icons.Default.Timer, contentDescription = "Timer", tint = DivineGold, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        val timerDesc = if (sleepTimerMinutes > 0 || secondsRemaining > 0) {
                            val prefix = if (appLanguage == com.example.ui.components.AppLanguage.HINDI) "शेष" else "Left"
                            String.format("$prefix: %02d:%02d", sleepTimerMinutes, secondsRemaining)
                        } else {
                            if (appLanguage == com.example.ui.components.AppLanguage.HINDI) "निद्रा टाइमर" else "Sleep Timer"
                        }
                        Text(timerDesc, fontSize = 13.sp, color = DivineGold, fontWeight = FontWeight.Bold)
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Control panel block
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(
                        onClick = { viewModel.prevShloka() },
                        enabled = shloka != null && viewModel.currentShlokaIndex.value > 1,
                        colors = IconButtonDefaults.iconButtonColors(contentColor = DivineGold)
                    ) {
                        Icon(imageVector = Icons.Default.SkipPrevious, contentDescription = "Previous Shloka", modifier = Modifier.size(36.dp))
                    }

                    Box(
                        modifier = Modifier
                            .size(64.dp)
                            .background(Saffron, CircleShape)
                            .clickable {
                                if (isPlaying) viewModel.pauseAudio() else viewModel.playAudio()
                            },
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = if (isPlaying) Icons.Default.Pause else Icons.Default.PlayArrow,
                            contentDescription = "Play/Pause",
                            tint = Color.White,
                            modifier = Modifier.size(36.dp)
                        )
                    }

                    IconButton(
                        onClick = { viewModel.nextShloka() },
                        enabled = shloka != null && selectedChapter != null && viewModel.currentShlokaIndex.value < selectedChapter!!.totalShlokas,
                        colors = IconButtonDefaults.iconButtonColors(contentColor = DivineGold)
                    ) {
                        Icon(imageVector = Icons.Default.SkipNext, contentDescription = "Next Shloka", modifier = Modifier.size(36.dp))
                    }
                }
            }
        }

        // Chapters Selection list for continuing chant playlist
        Text(
            text = if (appLanguage == com.example.ui.components.AppLanguage.HINDI) "पाठ हेतु अध्याय चुनें" else "Select Chapter for Chanting",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = DivineGold,
            modifier = Modifier.padding(bottom = 12.dp, start = 4.dp)
        )

        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .height(300.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(chapters) { chap ->
                val isSelected = selectedChapter?.number == chap.number
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .shadow(4.dp, RoundedCornerShape(12.dp))
                        .background(
                            if (isSelected) Saffron.copy(alpha = 0.25f) else Color(0x18FFFFFF),
                            shape = RoundedCornerShape(12.dp)
                        )
                        .clickable { viewModel.selectChapter(chap) }
                        .padding(horizontal = 16.dp, vertical = 12.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(
                                text = "${Localization.get("chapter_prefix", appLanguage)} ${chap.number}: ${chap.sanskritName}",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (isSelected) DivineGold else Color.White
                            )
                            Text(
                                text = Localization.getLocalizedChapterName(chap.number, chap.sanskritName, chap.hindiName, appLanguage),
                                fontSize = 12.sp,
                                color = Color.White.copy(alpha = 0.6f)
                            )
                        }

                        if (isSelected) {
                            Icon(
                                imageVector = Icons.Default.VolumeUp,
                                contentDescription = "Selected",
                                tint = Saffron
                            )
                        } else {
                            Icon(
                                imageVector = Icons.Default.PlayCircle,
                                contentDescription = "Load",
                                tint = Color.White.copy(alpha = 0.4f)
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(80.dp))
    }

    // Sleep Timer selection Dialog
    if (showTimerDialog) {
        val timerOptions = listOf(5, 10, 15, 30, 0)
        val timerTitle = if (appLanguage == com.example.ui.components.AppLanguage.HINDI) "निद्रा टाइमर सैट करें" else "Set Sleep Timer"
        val turnOffStr = if (appLanguage == com.example.ui.components.AppLanguage.HINDI) "बंद करें (Turn off)" else "Turn Off Timer"
        val suffixOpt = if (appLanguage == com.example.ui.components.AppLanguage.HINDI) "मिनट के बाद रुकें" else "minutes"
        val cancelStr = if (appLanguage == com.example.ui.components.AppLanguage.HINDI) "रद्द करें" else "Cancel"
        
        AlertDialog(
            onDismissRequest = { showTimerDialog = false },
            title = { Text(timerTitle, fontWeight = FontWeight.Bold, color = DivineGold) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    timerOptions.forEach { opt ->
                        val text = if (opt == 0) turnOffStr else "$opt $suffixOpt"
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(Color(0x10FFFFFF), RoundedCornerShape(8.dp))
                                .clickable {
                                    sleepTimerMinutes = opt
                                    secondsRemaining = 0
                                    showTimerDialog = false
                                }
                                .padding(12.dp)
                        ) {
                            Text(text, fontSize = 14.sp, color = Color.White)
                        }
                    }
                }
            },
            confirmButton = {},
            dismissButton = {
                TextButton(onClick = { showTimerDialog = false }) {
                    Text(cancelStr)
                }
            },
            containerColor = Color(0xFF141843)
        )
    }
}
