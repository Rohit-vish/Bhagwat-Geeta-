package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ui.components.DivineBackground
import com.example.ui.components.GlassCard
import com.example.ui.screens.*
import com.example.ui.theme.MyApplicationTheme
import com.example.ui.theme.Saffron
import com.example.ui.theme.DivineGold
import com.example.viewmodel.GitaViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                MainApp()
            }
        }
    }
}

enum class NavigationTab {
    HOME, CHAPTERS, LISTEN, FAVORITES, PROFILE
}

@Composable
fun MainApp() {
    val viewModel: GitaViewModel = viewModel()
    
    var currentTab by remember { mutableStateOf(NavigationTab.HOME) }
    var viewingShlokaDetails by remember { mutableStateOf(false) }

    // Observe active states
    val selectedChapter by viewModel.selectedChapter.collectAsState()
    val selectedShloka by viewModel.selectedShloka.collectAsState()
    val appLanguage by viewModel.appLanguage.collectAsState()

    DivineBackground {
        Scaffold(
            containerColor = Color.Transparent,
            modifier = Modifier.fillMaxSize(),
            topBar = {
                if (!viewingShlokaDetails) {
                    CustomTopAppBar(
                        appLanguage = appLanguage,
                        onLanguageChanged = { lang ->
                            viewModel.setAppLanguage(lang)
                        }
                    )
                }
            },
            bottomBar = {
                // Render bottom bar only when not reading a shloka
                if (!viewingShlokaDetails) {
                    CustomGlassBottomBar(
                        appLanguage = appLanguage,
                        currentTab = currentTab,
                        onTabSelected = { tab ->
                            currentTab = tab
                        }
                    )
                }
            }
        ) { innerPadding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (viewingShlokaDetails) {
                    ReadingScreen(
                        viewModel = viewModel,
                        onNavigateBack = {
                            viewingShlokaDetails = false
                        }
                    )
                } else {
                    when (currentTab) {
                        NavigationTab.HOME -> {
                            HomeScreen(
                                viewModel = viewModel,
                                onNavigateToChapter = { chapter ->
                                    viewModel.selectChapter(chapter)
                                    currentTab = NavigationTab.CHAPTERS
                                },
                                onNavigateToChat = {
                                    currentTab = NavigationTab.LISTEN
                                },
                                onNavigateToShloka = { chNo, shlNo ->
                                    // Fetch & load shloka
                                    viewModel.loadShlokaByNumber(chNo, shlNo)
                                    viewingShlokaDetails = true
                                }
                            )
                        }
                        NavigationTab.CHAPTERS -> {
                            ChaptersScreen(
                                viewModel = viewModel,
                                onNavigateToChapter = { chapter ->
                                    viewModel.selectChapter(chapter)
                                    viewingShlokaDetails = true
                                }
                            )
                        }
                        NavigationTab.LISTEN -> {
                            // Immersive Audio Console & Chat Krishna Dual section
                            var insideListenTabMode by remember { mutableStateOf(true) } // true for audio, false for AI chatbot companion!
                            
                            Column(modifier = Modifier.fillMaxSize()) {
                                // Toggle header
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = 16.dp, vertical = 8.dp)
                                        .background(Color(0x11FFFFFF), RoundedCornerShape(20.dp))
                                        .padding(4.dp),
                                    horizontalArrangement = Arrangement.SpaceEvenly
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .weight(1f)
                                            .clip(RoundedCornerShape(16.dp))
                                            .background(if (insideListenTabMode) Saffron else Color.Transparent)
                                            .clickable { insideListenTabMode = true }
                                            .padding(vertical = 8.dp),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            if (appLanguage == com.example.ui.components.AppLanguage.HINDI) "पवित्र श्रवण पाठ (Audio)" else "Sacred Chant (Audio)",
                                            fontSize = 13.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = Color.White
                                        )
                                    }
                                    
                                    Box(
                                        modifier = Modifier
                                            .weight(1f)
                                            .clip(RoundedCornerShape(16.dp))
                                            .background(if (!insideListenTabMode) Saffron else Color.Transparent)
                                            .clickable { insideListenTabMode = false }
                                            .padding(vertical = 8.dp),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            if (appLanguage == com.example.ui.components.AppLanguage.HINDI) "कृष्ण एआई संवाद (Chat)" else "Krishna AI (Chat)",
                                            fontSize = 13.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = Color.White
                                        )
                                    }
                                }

                                if (insideListenTabMode) {
                                    ListeningScreen(
                                        viewModel = viewModel,
                                        onNavigateToRead = {
                                            viewingShlokaDetails = true
                                        }
                                    )
                                } else {
                                    ChatScreen(viewModel = viewModel)
                                }
                            }
                        }
                        NavigationTab.FAVORITES -> {
                            FavoritesScreen(
                                viewModel = viewModel,
                                onNavigateToShloka = { chNo, shlNo ->
                                    viewModel.loadShlokaByNumber(chNo, shlNo)
                                    viewingShlokaDetails = true
                                }
                            )
                        }
                        NavigationTab.PROFILE -> {
                            ProfileScreen(
                                viewModel = viewModel,
                                onNavigateToShloka = { chNo, shlNo ->
                                    viewModel.loadShlokaByNumber(chNo, shlNo)
                                    viewingShlokaDetails = true
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun CustomTopAppBar(
    appLanguage: com.example.ui.components.AppLanguage,
    onLanguageChanged: (com.example.ui.components.AppLanguage) -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .statusBarsPadding()
            .padding(horizontal = 16.dp, vertical = 6.dp)
            .background(Color(0x22FFFFFF), RoundedCornerShape(20.dp))
            .padding(horizontal = 16.dp, vertical = 10.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = com.example.ui.components.Localization.get("app_title", appLanguage),
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = DivineGold
                )
                Text(
                    text = com.example.ui.components.Localization.get("app_subtitle", appLanguage),
                    fontSize = 11.sp,
                    color = Color.White.copy(alpha = 0.7f)
                )
            }

            // Language Switcher Toggle
            Row(
                modifier = Modifier
                    .background(Color(0x33000000), RoundedCornerShape(12.dp))
                    .padding(2.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(10.dp))
                        .background(if (appLanguage == com.example.ui.components.AppLanguage.HINDI) Saffron else Color.Transparent)
                        .clickable { onLanguageChanged(com.example.ui.components.AppLanguage.HINDI) }
                        .padding(horizontal = 10.dp, vertical = 6.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        "हिन्दी",
                        color = Color.White,
                        fontSize = 11.sp,
                        fontWeight = if (appLanguage == com.example.ui.components.AppLanguage.HINDI) FontWeight.Bold else FontWeight.Normal
                    )
                }

                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(10.dp))
                        .background(if (appLanguage == com.example.ui.components.AppLanguage.ENGLISH) Saffron else Color.Transparent)
                        .clickable { onLanguageChanged(com.example.ui.components.AppLanguage.ENGLISH) }
                        .padding(horizontal = 10.dp, vertical = 6.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        "English",
                        color = Color.White,
                        fontSize = 11.sp,
                        fontWeight = if (appLanguage == com.example.ui.components.AppLanguage.ENGLISH) FontWeight.Bold else FontWeight.Normal
                    )
                }
            }
        }
    }
}

@Composable
fun CustomGlassBottomBar(
    appLanguage: com.example.ui.components.AppLanguage,
    currentTab: NavigationTab,
    onTabSelected: (NavigationTab) -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .navigationBarsPadding()
            .padding(horizontal = 12.dp, vertical = 6.dp)
            .background(
                Brush.verticalGradient(
                    colors = listOf(Color(0x3BFFFFFF), Color(0x1F0D0F2D))
                ),
                RoundedCornerShape(24.dp)
            )
            .padding(vertical = 6.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically
        ) {
            BottomTabItem(
                tab = NavigationTab.HOME,
                icon = Icons.Default.Home,
                label = com.example.ui.components.Localization.get("tab_home", appLanguage),
                isSelected = currentTab == NavigationTab.HOME,
                onClick = { onTabSelected(NavigationTab.HOME) }
            )
            BottomTabItem(
                tab = NavigationTab.CHAPTERS,
                icon = Icons.Default.MenuBook,
                label = com.example.ui.components.Localization.get("tab_chapters", appLanguage),
                isSelected = currentTab == NavigationTab.CHAPTERS,
                onClick = { onTabSelected(NavigationTab.CHAPTERS) }
            )
            BottomTabItem(
                tab = NavigationTab.LISTEN,
                icon = Icons.Default.Audiotrack,
                label = com.example.ui.components.Localization.get("tab_listen", appLanguage),
                isSelected = currentTab == NavigationTab.LISTEN,
                onClick = { onTabSelected(NavigationTab.LISTEN) }
            )
            BottomTabItem(
                tab = NavigationTab.FAVORITES,
                icon = Icons.Default.Bookmark,
                label = com.example.ui.components.Localization.get("tab_favorites", appLanguage),
                isSelected = currentTab == NavigationTab.FAVORITES,
                onClick = { onTabSelected(NavigationTab.FAVORITES) }
            )
            BottomTabItem(
                tab = NavigationTab.PROFILE,
                icon = Icons.Default.Person,
                label = com.example.ui.components.Localization.get("tab_profile", appLanguage),
                isSelected = currentTab == NavigationTab.PROFILE,
                onClick = { onTabSelected(NavigationTab.PROFILE) }
            )
        }
    }
}

@Composable
fun BottomTabItem(
    tab: NavigationTab,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    val testTagStr = "bottom_tab_" + tab.name.lowercase()
    Column(
        modifier = Modifier
            .testTag(testTagStr)
            .clickable { onClick() }
            .padding(6.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .clip(RoundedCornerShape(12.dp))
                .background(if (isSelected) Saffron.copy(alpha = 0.25f) else Color.Transparent)
                .padding(horizontal = 10.dp, vertical = 4.dp),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = label,
                tint = if (isSelected) DivineGold else Color.White.copy(alpha = 0.7f),
                modifier = Modifier.size(22.dp)
            )
        }
        
        Spacer(modifier = Modifier.height(2.dp))
        
        Text(
            text = label,
            fontSize = 10.sp,
            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
            color = if (isSelected) DivineGold else Color.White.copy(alpha = 0.6f)
        )
    }
}
