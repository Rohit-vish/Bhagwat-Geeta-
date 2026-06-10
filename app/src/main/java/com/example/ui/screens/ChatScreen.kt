package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.DeleteSweep
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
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
import kotlinx.coroutines.launch

@Composable
fun ChatScreen(
    viewModel: GitaViewModel
) {
    val messages by viewModel.chatMessages.collectAsState()
    val loading by viewModel.chatLoading.collectAsState()

    var textInput by remember { mutableStateOf("") }
    val listState = rememberLazyListState()
    val coroutineScope = rememberCoroutineScope()

    val suggestions = listOf(
        "तनाव और चिंता से मुक्ति कैसे पाएं?",
        "निष्काम कर्म योग का वास्तविक अर्थ क्या है?",
        "चंचल मन को वश में कैसे किया जाए?",
        "जीवन की कठिन चुनौतियों में धैर्य कैसे रखें?"
    )

    // Scroll to bottom when message arrives
    LaunchedEffect(messages.size, loading) {
        if (messages.isNotEmpty()) {
            listState.animateScrollToItem(messages.size - 1)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Spacer(modifier = Modifier.height(28.dp))

        // Chat Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 8.dp, top = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = "कृष्ण एआई मार्गदर्शक",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = DivineGold
                )
                Text(
                    text = "भगवद्गीता के ज्ञान से अपनी शंकाओं का समाधान करें",
                    fontSize = 11.sp,
                    color = Color.White.copy(alpha = 0.7f)
                )
            }

            IconButton(
                onClick = { viewModel.clearChat() },
                colors = IconButtonDefaults.iconButtonColors(contentColor = Saffron)
            ) {
                Icon(
                    imageVector = Icons.Default.DeleteSweep,
                    contentDescription = "Clear Chat",
                    modifier = Modifier.size(24.dp)
                )
            }
        }

        GoldDivider(modifier = Modifier.padding(bottom = 12.dp))

        // Chats field
        Box(modifier = Modifier.weight(1f)) {
            LazyColumn(
                state = listState,
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                contentPadding = PaddingValues(bottom = 80.dp)
            ) {
                items(messages) { message ->
                    val isKrishna = message.first == "model"
                    
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = if (isKrishna) Arrangement.Start else Arrangement.End
                    ) {
                        if (isKrishna) {
                            // Krishna image / divinity symbol bubble
                            Box(
                                modifier = Modifier
                                    .padding(end = 8.dp)
                                    .size(36.dp)
                                    .background(Saffron, CircleShape),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.AutoAwesome,
                                    contentDescription = "Krishna AI",
                                    tint = DivineGold,
                                    modifier = Modifier.size(20.dp)
                                )
                            }

                            GoldGlassCard(
                                modifier = Modifier.widthIn(max = 280.dp),
                                cornerRadius = 16.dp
                            ) {
                                Text(
                                    text = "श्रीकृष्ण उवाच:",
                                    fontSize = 11.sp,
                                    color = DivineGold,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(bottom = 4.dp)
                                )
                                Text(
                                    text = message.second,
                                    fontSize = 14.sp,
                                    color = Color.White,
                                    lineHeight = 21.sp
                                )
                            }
                        } else {
                            GlassCard(
                                modifier = Modifier.widthIn(max = 280.dp),
                                cornerRadius = 16.dp
                            ) {
                                Text(
                                    text = "मेरा प्रश्न:",
                                    fontSize = 11.sp,
                                    color = Saffron,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(bottom = 4.dp)
                                )
                                Text(
                                    text = message.second,
                                    fontSize = 14.sp,
                                    color = Color.White
                                )
                            }
                        }
                    }
                }

                if (loading) {
                    item {
                        Row(
                            horizontalArrangement = Arrangement.Start,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .padding(end = 8.dp)
                                    .size(36.dp)
                                    .background(Saffron, CircleShape),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.AutoAwesome,
                                    contentDescription = "Krishna AI",
                                    tint = DivineGold,
                                    modifier = Modifier.size(20.dp)
                                )
                            }

                            GlassCard(cornerRadius = 16.dp) {
                                Text(
                                    text = "श्रीकृष्ण विचार कर रहे हैं...",
                                    fontSize = 13.sp,
                                    color = DivineGold,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }
            }
        }

        // Suggestions carousel
        if (messages.size <= 1) {
            Column(modifier = Modifier.padding(bottom = 12.dp)) {
                Text(
                    text = "ये पूछकर देखें (Suggestions):",
                    fontSize = 12.sp,
                    color = DivineGold,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(bottom = 6.dp)
                )

                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    items(suggestions) { sugg ->
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(Color(0x1AFFFFFF), RoundedCornerShape(10.dp))
                                .clickable {
                                    textInput = sugg
                                }
                                .padding(horizontal = 12.dp, vertical = 8.dp)
                        ) {
                            Text(
                                text = "✨ $sugg",
                                fontSize = 13.sp,
                                color = Color.White
                            )
                        }
                    }
                }
            }
        }

        // Action controls
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedTextField(
                value = textInput,
                onValueChange = { textInput = it },
                placeholder = { Text("भगवान श्रीकृष्ण से मार्गदर्शन प्राप्त करें...", color = Color.White.copy(alpha = 0.5f)) },
                modifier = Modifier.weight(1f),
                shape = RoundedCornerShape(24.dp),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color(0x1EFFFFFF),
                    unfocusedContainerColor = Color(0x10FFFFFF),
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White,
                    focusedIndicatorColor = DivineGold,
                    unfocusedIndicatorColor = Color.Gray
                ),
                maxLines = 3
            )

            Spacer(modifier = Modifier.width(8.dp))

            FloatingActionButton(
                onClick = {
                    if (textInput.trim().isNotEmpty()) {
                        viewModel.sendChatMessage(textInput)
                        textInput = ""
                    }
                },
                containerColor = Saffron,
                contentColor = Color.White,
                shape = CircleShape
            ) {
                Icon(imageVector = Icons.Default.Send, contentDescription = "Send", modifier = Modifier.size(20.dp))
            }
        }

        Spacer(modifier = Modifier.height(60.dp))
    }
}
