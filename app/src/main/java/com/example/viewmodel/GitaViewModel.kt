package com.example.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.*
import com.example.service.GeminiService
import com.example.service.GitaTtsPlayer
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class GitaViewModel(application: Application) : AndroidViewModel(application) {

    private val db = GitaDatabase.getDatabase(application, viewModelScope)
    private val repository = GitaRepository(
        db.chapterDao(),
        db.shlokaDao(),
        db.bookmarkDao(),
        db.historyDao()
    )

    private val ttsPlayer = GitaTtsPlayer(application)

    // Chapters
    val chapters: StateFlow<List<Chapter>> = repository.allChapters
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val _selectedChapter = MutableStateFlow<Chapter?>(null)
    val selectedChapter: StateFlow<Chapter?> = _selectedChapter.asStateFlow()

    // Shlokas for selected chapter
    private val _shlokas = MutableStateFlow<List<Shloka>>(emptyList())
    val shlokas: StateFlow<List<Shloka>> = _shlokas.asStateFlow()

    private val _selectedShloka = MutableStateFlow<Shloka?>(null)
    val selectedShloka: StateFlow<Shloka?> = _selectedShloka.asStateFlow()

    private val _currentShlokaIndex = MutableStateFlow(1)
    val currentShlokaIndex: StateFlow<Int> = _currentShlokaIndex.asStateFlow()

    private val _shlokaLoading = MutableStateFlow(false)
    val shlokaLoading: StateFlow<Boolean> = _shlokaLoading.asStateFlow()

    // Bookmarks and History
    val bookmarks: StateFlow<List<Bookmark>> = repository.allBookmarks
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val _isBookmarked = MutableStateFlow(false)
    val isBookmarked: StateFlow<Boolean> = _isBookmarked.asStateFlow()

    val history: StateFlow<List<ReadingHistory>> = repository.getHistory(30)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // Search
    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    val searchResults: StateFlow<List<Shloka>> = _searchQuery
        .debounce(300)
        .flatMapLatest { query ->
            if (query.trim().isEmpty()) {
                flowOf(emptyList())
            } else {
                repository.searchShlokas(query)
            }
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // App Language Support
    private val _appLanguage = MutableStateFlow(com.example.ui.components.AppLanguage.HINDI)
    val appLanguage: StateFlow<com.example.ui.components.AppLanguage> = _appLanguage.asStateFlow()

    fun setAppLanguage(language: com.example.ui.components.AppLanguage) {
        _appLanguage.value = language
        // Dynamically update the greeting if it's the only message in the conversation
        if (_chatMessages.value.size == 1 && _chatMessages.value.first().first == "model") {
            _chatMessages.value = listOf(
                "model" to if (language == com.example.ui.components.AppLanguage.HINDI) {
                    "प्रणाम सखे! मैं कुरुक्षेत्र से तुम्हारा सारथी श्रीकृष्ण हूँ। संसार के इस महासंग्राम में तुम्हें क्या असमंजस या पीड़ा घेरे हुए है? अपना मन मेरे सामने खोलकर रखो, मैं भगवद्गीता के दिव्य ज्ञान से तुम्हारा मार्ग प्रशस्त करूँगा।"
                } else {
                    "Pranam sanyasin! I am your charioteer Lord Krishna from Kurukshetra. What distress, doubt, or pain bhils you in the battlefield of life? Lay open your mind to Me, and with the divine wisdom of Bhagavad Gita, I shall illuminate your path."
                }
            )
        }
    }

    // Chatbot (Krishna AI)
    private val _chatMessages = MutableStateFlow<List<Pair<String, String>>>(
        listOf(
            "model" to "प्रणाम सखे! मैं कुरुक्षेत्र से तुम्हारा सारथी श्रीकृष्ण हूँ। संसार के इस महासंग्राम में तुम्हें क्या असमंजस या पीड़ा घेरे हुए है? अपना मन मेरे सामने खोलकर रखो, मैं भगवद्गीता के दिव्य ज्ञान से तुम्हारा मार्ग प्रशस्त करूँगा।"
        )
    )
    val chatMessages: StateFlow<List<Pair<String, String>>> = _chatMessages.asStateFlow()

    private val _chatLoading = MutableStateFlow(false)
    val chatLoading: StateFlow<Boolean> = _chatLoading.asStateFlow()

    // TTS Status
    val isPlaying: StateFlow<Boolean> = ttsPlayer.isPlaying
    val playbackSpeed: StateFlow<Float> = ttsPlayer.playbackSpeed
    val textProgress: StateFlow<String> = ttsPlayer.textProgress

    // Daily quote of the day (आज का गीता संदेश)
    private val _dailyShloka = MutableStateFlow<Shloka?>(null)
    val dailyShloka: StateFlow<Shloka?> = _dailyShloka.asStateFlow()

    init {
        ensureDatabaseSeeded()
        loadDailyQuote()
    }

    private fun ensureDatabaseSeeded() {
        viewModelScope.launch(kotlinx.coroutines.Dispatchers.IO) {
            val count = db.chapterDao().getChapterCount()
            if (count == 0) {
                GitaDatabase.populateDatabase(db)
            }
        }
    }

    fun selectChapter(chapter: Chapter) {
        _selectedChapter.value = chapter
        viewModelScope.launch {
            repository.getShlokasForChapter(chapter.number).collect { list ->
                _shlokas.value = list
                
                val current = _selectedShloka.value
                if (current != null && current.chapterNumber == chapter.number) {
                    val updatedInstance = list.find { it.shlokaNumber == current.shlokaNumber }
                    if (updatedInstance != null && updatedInstance != current) {
                        _selectedShloka.value = updatedInstance
                    }
                } else {
                    if (list.isNotEmpty()) {
                        selectShloka(list.first())
                    } else {
                        _selectedShloka.value = null
                        _currentShlokaIndex.value = 1
                    }
                }
            }
        }
    }

    fun selectShloka(shloka: Shloka) {
        _selectedShloka.value = shloka
        _currentShlokaIndex.value = shloka.shlokaNumber
        verifyBookmarkStatus(shloka.chapterNumber, shloka.shlokaNumber)
        saveToHistory(shloka.chapterNumber, shloka.shlokaNumber)
        stopAudio()
    }

    fun loadShlokaByNumber(chapterNumber: Int, shlokaNumber: Int) {
        viewModelScope.launch {
            stopAudio()

            // 1. First, check if already in existing list in state
            val foundOffline = _shlokas.value.find { it.shlokaNumber == shlokaNumber }
            if (foundOffline != null) {
                selectShloka(foundOffline)
                _shlokaLoading.value = false
                return@launch
            }

            // 2. Next, check the DAO directly (in case the flow hasn't loaded/emitted yet)
            val offlineShloka = repository.getShloka(chapterNumber, shlokaNumber).firstOrNull()
            if (offlineShloka != null) {
                selectShloka(offlineShloka)
                _shlokaLoading.value = false
                return@launch
            }

            // 3. If NOT in database, we generate and save the local fallback shloka IMMEDIATELY (0ms!)
            _shlokaLoading.value = true
            val fallback = OfflineShlokaGenerator.generate(chapterNumber, shlokaNumber)
            repository.insertShloka(fallback)
            selectShloka(fallback)
            _shlokaLoading.value = false

            // 4. Then, asynchronously fetch the exact, real shloka from Gemini API in the background.
            // This prevents blocking the user while navigating between verses.
            viewModelScope.launch(kotlinx.coroutines.Dispatchers.IO) {
                try {
                    val loadedFromAI = GeminiService.fetchShlokaFromAI(chapterNumber, shlokaNumber)
                    if (loadedFromAI != null) {
                        repository.insertShloka(loadedFromAI)
                        
                        // If the user is still looking at this specific shloka, seamlessly update the screen
                        if (_selectedShloka.value?.chapterNumber == chapterNumber && 
                            _selectedShloka.value?.shlokaNumber == shlokaNumber) {
                            _selectedShloka.value = loadedFromAI
                        }
                    }
                } catch (e: Exception) {
                    android.util.Log.e("GitaViewModel", "Error fetching dynamic shloka", e)
                }
            }
        }
    }

    fun nextShloka() {
        val chapter = _selectedChapter.value ?: return
        val currentNum = _currentShlokaIndex.value
        if (currentNum < chapter.totalShlokas) {
            loadShlokaByNumber(chapter.number, currentNum + 1)
        }
    }

    fun prevShloka() {
        val currentNum = _currentShlokaIndex.value
        if (currentNum > 1) {
            val chapter = _selectedChapter.value ?: return
            loadShlokaByNumber(chapter.number, currentNum - 1)
        }
    }

    fun toggleBookmark() {
        val shloka = _selectedShloka.value ?: return
        viewModelScope.launch {
            val isCurrentlyBookmarked = repository.isBookmarked(shloka.chapterNumber, shloka.shlokaNumber).first()
            if (isCurrentlyBookmarked) {
                repository.deleteBookmark(shloka.chapterNumber, shloka.shlokaNumber)
                _isBookmarked.value = false
            } else {
                repository.insertBookmark(Bookmark(shloka.chapterNumber, shloka.shlokaNumber))
                _isBookmarked.value = true
            }
        }
    }

    private fun verifyBookmarkStatus(chapterNo: Int, shlokaNo: Int) {
        viewModelScope.launch {
            repository.isBookmarked(chapterNo, shlokaNo).collect { status ->
                _isBookmarked.value = status
            }
        }
    }

    fun updateBookmarkNotes(chapterNo: Int, shlokaNo: Int, notes: String) {
        viewModelScope.launch {
            repository.updateBookmarkNotes(chapterNo, shlokaNo, notes)
        }
    }

    private fun saveToHistory(chapterNo: Int, shlokaNo: Int) {
        viewModelScope.launch {
            repository.insertHistory(ReadingHistory(chapterNo, shlokaNo))
        }
    }

    fun clearAllHistory() {
        viewModelScope.launch {
            repository.clearHistory()
        }
    }

    // Audio / TTS Controls
    fun playAudio() {
        val shloka = _selectedShloka.value ?: return
        ttsPlayer.speak(shloka.sanskritText, shloka.hindiTranslation)
    }

    fun pauseAudio() {
        ttsPlayer.pause()
    }

    fun stopAudio() {
        ttsPlayer.stop()
    }

    fun setSpeed(speed: Float) {
        ttsPlayer.setSpeed(speed)
    }

    // Chatbot send message
    fun sendChatMessage(message: String) {
        if (message.trim().isEmpty()) return
        val userQuery = message.trim()

        val updatedHistory = _chatMessages.value.toMutableList()
        updatedHistory.add("user" to userQuery)
        _chatMessages.value = updatedHistory

        _chatLoading.value = true

        viewModelScope.launch {
            // Exclude first welcome message from API history
            val apiHistory = _chatMessages.value.drop(1).dropLast(1)
            val guidance = GeminiService.getKrishnaGuidance(userQuery, apiHistory, _appLanguage.value)
            
            val finalMessages = _chatMessages.value.toMutableList()
            finalMessages.add("model" to guidance)
            _chatMessages.value = finalMessages
            _chatLoading.value = false
        }
    }

    fun clearChat() {
        _chatMessages.value = listOf(
            "model" to if (_appLanguage.value == com.example.ui.components.AppLanguage.HINDI) {
                "प्रणाम सखे! मैं कुरुक्षेत्र से तुम्हारा सारथी श्रीकृष्ण हूँ। संसार के इस महासंग्राम में तुम्हें क्या असमंजस या पीड़ा घेरे हुए है? अपना मन मेरे सामने खोलकर रखो, मैं भगवद्गीता के दिव्य ज्ञान से तुम्हारा मार्ग प्रशस्त करूँगा।"
            } else {
                "Pranam sanyasin! I am your charioteer Lord Krishna from Kurukshetra. What distress, doubt, or pain bhils you in the battlefield of life? Lay open your mind to Me, and with the divine wisdom of Bhagavad Gita, I shall illuminate your path."
            }
        )
    }

    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
    }

    private fun loadDailyQuote() {
        viewModelScope.launch {
            // Seed five famous choices. Default to Chapter 2 Shloka 47 or load from database.
            repository.getShloka(2, 47).collect { seeded ->
                if (seeded != null) {
                    _dailyShloka.value = seeded
                } else {
                    // Quick default
                    _dailyShloka.value = Shloka(
                        chapterNumber = 2,
                        shlokaNumber = 47,
                        sanskritText = "कर्मण्येवाधिकारस्ते मा फलेषु कदाचन।\nमा कर्मफलहेतुर्भूर्मा ते सङ्गोऽस्त्वकर्मणि॥",
                        hindiTranslation = "तुम्हारा अधिकार केवल कर्म करने पर है, उसके फलों पर कभी नहीं। तुम कर्मों के फल की इच्छा वाले मत बनो और तुम्हारी रुचि कभी अकर्म (कर्म न करने) में भी न हो।",
                        meaning = "यह गीता का सबसे प्रसिद्ध उपदेश है। श्रीकृष्ण अर्जुन को समझाते हैं कि मनुष्य का अधिकार केवल अपने नियत कर्म पर है। कर्म का फल ईश्वर के और विभिन्न सांसारिक कारणों के अधीन होता है। फल की चिंता से मुक्त होकर किया गया कर्म ही सच्चा निष्काम कर्मयोग है।",
                        lifeLesson = "वर्तमान में जीएं। परिणाम की चिंता में अपनी आज की ऊर्जा को नष्ट न करें। अपना सर्वश्रेष्ठ योगदान दें और परिणाम को ईश्वर तथा समय पर छोड़ दें।"
                    )
                }
            }
        }
    }

    override fun onCleared() {
        super.onCleared()
        ttsPlayer.shutdown()
    }
}
