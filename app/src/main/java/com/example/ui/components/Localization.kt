package com.example.ui.components

enum class AppLanguage {
    HINDI, ENGLISH
}

object Localization {
    fun get(key: String, language: AppLanguage): String {
        return when (language) {
            AppLanguage.HINDI -> hindiStrings[key] ?: key
            AppLanguage.ENGLISH -> englishStrings[key] ?: key
        }
    }

    fun getLocalizedChapterName(number: Int, sanskritDb: String, hindiDb: String, language: AppLanguage): String {
        if (language == AppLanguage.HINDI) return hindiDb
        return when(number) {
            1 -> "Arjuna Despondency (Ch 1)"
            2 -> "Sankhya Yoga (Ch 2)"
            3 -> "Karma Yoga (Ch 3)"
            4 -> "Jnana Karma Sanyasa Yoga (Ch 4)"
            5 -> "Karma Sanyasa Yoga (Ch 5)"
            6 -> "Dhyana Yoga (Ch 6)"
            7 -> "Jnana Vijnana Yoga (Ch 7)"
            8 -> "Aksara Brahma Yoga (Ch 8)"
            9 -> "Raja Vidya Raja Guhya Yoga (Ch 9)"
            10 -> "Vibhuti Yoga (Ch 10)"
            11 -> "Visvarupa Darsana Yoga (Ch 11)"
            12 -> "Bhakti Yoga (Ch 12)"
            13 -> "Ksetra Ksetrajna Vibhaga Yoga (Ch 13)"
            14 -> "Gunatraya Vibhaga Yoga (Ch 14)"
            15 -> "Purusottama Yoga (Ch 15)"
            16 -> "Daivasura Sampad Vibhaga Yoga (Ch 16)"
            17 -> "Sraddhatraya Vibhaga Yoga (Ch 17)"
            18 -> "Moksa Sanyasa Yoga (Ch 18)"
            else -> sanskritDb
        }
    }

    fun getLocalizedChapterDescription(number: Int, hindiDb: String, language: AppLanguage): String {
        if (language == AppLanguage.HINDI) return hindiDb
        return when(number) {
            1 -> "The confrontation of brothers and kinsmen on the battlefield of Kurukshetra, leading to Arjuna's overwhelming despondency and refusal to fight."
            2 -> "Lord Krishna instructs Arjuna on the immortality of the soul, the divine principle of selfless action (Nishkama Karma), and the state of equanimity (Sthitaprajna)."
            3 -> "The path of action. Lord Krishna explains that selfless performance of one's duty without attachment is superior to renunciation of duty."
            4 -> "The balance of transcendental knowledge and action. Secrets of divine descents (incarnations) and purifying action in the fire of wisdom."
            5 -> "Renunciation of action vs selfless action. True renunciation is performed by being in the world but remaining untouched, like a lotus leaf on water."
            6 -> "The yoga of meditation and self-control. Lord Krishna teaches Arjuna to control the restless mind through constant practice (Abhyasa) and detachment (Vairagya)."
            7 -> "Divine knowledge and realization. Understanding God's material and spiritual energies, the illusion of Maya, and attaining Him through unswerving devotion."
            8 -> "The path of the eternal. The vital importance of remembering the Supreme Divine at the time of death, and the path to liberation."
            9 -> "The most confidential knowledge. The supremacy of the Divine, protection guaranteed to devotees (Yoga-Kshema), and the acceptance of simple, loving offerings."
            10 -> "The infinite opulences of God. Lord Krishna describes His manifestations in the most glorious, powerful, and beautiful creations in the universe."
            11 -> "The vision of the Cosmic Form. Arjuna is granted divine eyes to witness the terrifying, infinite Universal Form (Vishwarupa) containing all of creation."
            12 -> "The yoga of devotion. Clarifying the worship of the personal vs impersonal. The qualities of devotees dearest to Lord Krishna, such as compassion and equanimity."
            13 -> "The field and the knower of the field. Differentiating between the temporary physical body ('Ksetra') and the eternal conscious soul/conscience ('Ksetrajna')."
            14 -> "The three modes of material nature: Sattva (goodness/purity), Rajas (passion/desire), and Tamas (ignorance/inertia), and rising above them to be liberated."
            15 -> "The supreme soul. The allegory of the inverted Ashvatha (banyan) tree of material existence. Knowing Lord Purushottama as the ultimate essence of the Vedas."
            16 -> "The divine and demonic natures. Distinguishing virtues (non-violence, truth, humility) from vices (ego, anger). Lust, anger, and greed are defined as the three gates to hell."
            17 -> "The divisions of faith. Tripartite division of faith, worship, food, penance, and charity based on the three gunas, and the purifying power of 'Om Tat Sat'."
            18 -> "The yoga of liberation and renunciation. Recapitulation of all spiritual wisdom. Duties, dedication, selfless actions, and final surrender to the absolute loving grace."
            else -> hindiDb
        }
    }

    private val hindiStrings = mapOf(
        "app_title" to " श्रीमद भागवत गीता ",
        "app_subtitle" to "जीवन का दिव्य ज्ञान",
        "tab_home" to "होम",
        "tab_chapters" to "अध्याय",
        "tab_listen" to "श्रवण",
        "tab_favorites" to "पसंदीदा",
        "tab_profile" to "प्रोफ़ाइल",
        
        "krishna_ai_title" to "कृष्ण एआई मार्गदर्शक",
        "krishna_ai_subtitle" to "अपनी शंकाएं और जीवन की समस्याएं भगवान श्रीकृष्ण से साझा करें",
        "krishna_ai_header_sub" to "भगवद्गीता के ज्ञान से अपनी शंकाओं का समाधान करें",
        
        "today_quote_title" to "आज का गीता संदेश",
        "read_wisdom" to "ज्ञान पढ़ें",
        
        "continue_reading" to "पढ़ना जारी रखें (हाल ही में देखे गए)",
        "quick_chapter_access" to "अध्यायों तक त्वरित पहुँच",
        
        "all_chapters_title" to "सम्पूर्ण १८ अध्याय",
        "shlokas_count" to "%d श्लोक",
        
        "chapter_prefix" to "अध्याय",
        "shloka_prefix" to "श्लोक",
        "shloka_complete" to "॥ श्लोक %d ॥",
        
        "hindi_translation_title" to "हिन्दी अनुवाद",
        "meaning_title" to "विस्तृत व्याख्या (Meaning)",
        "life_lesson_title" to "व्यावहारिक जीवन संदेश",
        
        "reciting_title" to "बोल रहा है: %s",
        "recitation_label" to "Recitation",
        "pause_label" to "विराम दें",
        "playback_speed" to "गति",
        
        "sleep_timer" to "निद्रा टाइमर",
        "sleep_timer_title" to "निद्रा टाइमर सैट करें",
        "sleep_timer_option" to "%d मिनट के बाद रुकें",
        "sleep_timer_off" to "बंद करें (Turn off)",
        "sleep_timer_remaining" to "शेष: %02d:%02d",
        
        "saved_notes_title" to "पसंदीदा श्लोक (Saved Notes)",
        "search_saved_placeholder" to "पसंदीदा श्लोकों में खोजें...",
        "no_saved_msg" to "कोई पसंदीदा श्लोक सहेजा नहीं गया है।",
        "search_no_match" to "कोई मेल नहीं मिला।",
        "saved_instruction" to "श्लोक पढ़ते समय बुकमार्क बटन दबाकर उन्हें यहाँ सहेजें।",
        "my_notes_label" to "मेरी निजी टिप्पणी (Notes):",
        "new_note_dialog_title" to "अध्याय %d श्लोक %d पर प्रविष्टि",
        "new_note_dialog_label" to "अपनी आध्यात्मिक टिप्पणी दर्ज करें",
        "save_button" to "सहेजें (Save)",
        "cancel_button" to "रद्द करें",
        
        "profile_title" to "आध्यात्मिक प्रगति (Profile)",
        "streak_suffix" to "दिवसीय साधना चक्र",
        "streak_desc" to "नियमित स्वाध्याय से आत्मज्ञान का मार्ग बढ़ता है।",
        "stats_title" to "साधना आँकड़े (Statistics)",
        "stat_read" to "पढ़े गए श्लोक",
        "stat_saved" to "सहेजे गए श्लोक",
        "stat_notes" to "आध्यात्मिक नोट्स",
        
        "achievements_title" to "आध्यात्मिक उपाधियाँ (Spiritual Achievements)",
        "ach_seeker_title" to "जिज्ञासु साधक (The Seeker)",
        "ach_seeker_desc" to "प्रथम बार भगवद्गीता के किसी श्लोक को एकाग्र होकर पढ़ना।",
        "ach_thinker_title" to "मननशील योगी (The Thinker)",
        "ach_thinker_desc" to "श्लोक पर अपनी विचार-टिप्पणी सहेजकर ज्ञान का मनन करना।",
        "ach_devotee_title" to "शरणार्थी भक्त (The Devotee)",
        "ach_devotee_desc" to "कठिनाइयों के समाधान हेतु साक्षात् कृष्ण एआई से संवाद करना।",
        "ach_enlightened_title" to "स्थितप्रज्ञ ज्ञानी (The Enlightened)",
        "ach_enlightened_desc" to "काफी संख्या में श्लोकों का गूढ़ स्वाध्याय सम्पन्न करना।",
        
        "clear_history" to "पठित इतिहास मिटाएं (Clear History)",
        
        "listening_mode_title" to "श्रवण साधना (Listening Mode)",
        "continuous_play_title" to "श्रीमद भागवत गीता निरन्तर पाठ",
        "select_chapter_listen" to "पाठ हेतु अध्याय चुनें",
        
        "chat_cleared_msg" to "संवाद इतिहास साफ़ किया गया",
        "chat_thought_msg" to "श्रीकृष्ण विचार कर रहे हैं...",
        "chat_input_placeholder" to "भगवान श्रीकृष्ण से मार्गदर्शन प्राप्त करें...",
        "chat_suggestions_title" to "ये पूछकर देखें (Suggestions):",
        "krishna_said_prefix" to "श्रीकृष्ण उवाच:",
        "my_query_prefix" to "मेरा प्रश्न:"
    )

    private val englishStrings = mapOf(
        "app_title" to "Bhagavad Gita",
        "app_subtitle" to "Divine Wisdom of Soul",
        "tab_home" to "Home",
        "tab_chapters" to "Chapters",
        "tab_listen" to "Listen",
        "tab_favorites" to "Favorites",
        "tab_profile" to "Profile",
        
        "krishna_ai_title" to "Krishna AI Guide",
        "krishna_ai_subtitle" to "Share your doubts and challenges with Lord Krishna",
        "krishna_ai_header_sub" to "Seek guidance from the supreme wisdom of Gita",
        
        "today_quote_title" to "Wisdom of the Day",
        "read_wisdom" to "Read Wisdom",
        
        "continue_reading" to "Continue Reading (Recents)",
        "quick_chapter_access" to "Quick Chapter Access",
        
        "all_chapters_title" to "All 18 Sacred Chapters",
        "shlokas_count" to "%d Shlokas",
        
        "chapter_prefix" to "Chapter",
        "shloka_prefix" to "Shloka",
        "shloka_complete" to "|| Shloka %d ||",
        
        "hindi_translation_title" to "Translation",
        "meaning_title" to "Detailed Commentary (Meaning)",
        "life_lesson_title" to "Spiritual Life Message",
        
        "reciting_title" to "Reciting: %s",
        "recitation_label" to "Recitation",
        "pause_label" to "Pause",
        "playback_speed" to "Speed",
        
        "sleep_timer" to "Sleep Timer",
        "sleep_timer_title" to "Setup Sleep Timer",
        "sleep_timer_option" to "Stop after %d minutes",
        "sleep_timer_off" to "Turn Off Timer",
        "sleep_timer_remaining" to "Ends in %02d:%02d",
        
        "saved_notes_title" to "Saved Reflections & Notes",
        "search_saved_placeholder" to "Search in bookmarks or notes...",
        "no_saved_msg" to "No saved shlokas or reflections yet.",
        "search_no_match" to "No matching results found.",
        "saved_instruction" to "Tap the Bookmark icon while reading to save and reflect here.",
        "my_notes_label" to "My Personal Notes:",
        "new_note_dialog_title" to "Reflection on Chapter %d Shloka %d",
        "new_note_dialog_label" to "Enter your spiritual notes/realization...",
        "save_button" to "Save Note",
        "cancel_button" to "Cancel",
        
        "profile_title" to "Spiritual Progress",
        "streak_suffix" to "Day Study Streak",
        "streak_desc" to "Regular contemplation speeds the journey representation.",
        "stats_title" to "Meditation Statistics",
        "stat_read" to "Shlokas Studied",
        "stat_saved" to "Saved Verses",
        "stat_notes" to "Diary Reflections",
        
        "achievements_title" to "Spiritual Achievements",
        "ach_seeker_title" to "The Sincere Seeker",
        "ach_seeker_desc" to "Focused contemplation on a verse of the Gita for the first time.",
        "ach_thinker_title" to "The Mindful Yogi",
        "ach_thinker_desc" to "Reflected on a verse and saved deep spiritual insights.",
        "ach_devotee_title" to "The Surrendered Disciple",
        "ach_devotee_desc" to "Conversed with Krishna AI for finding paths in life.",
        "ach_enlightened_title" to "The Sthitaprajna Sage",
        "ach_enlightened_desc" to "Completed intensive spiritual study of multiple verses.",
        
        "clear_history" to "Reset Study Journey",
        
        "listening_mode_title" to "Chant Meditation (Listen)",
        "continuous_play_title" to "Continuous Gita Chanting Recital",
        "select_chapter_listen" to "Select Chapter to Play",
        
        "chat_cleared_msg" to "Dialogue history cleared",
        "chat_thought_msg" to "Lord Krishna is contemplating...",
        "chat_input_placeholder" to "Ask your charioteer Lord Krishna for guidance...",
        "chat_suggestions_title" to "Suggested topics to ask:",
        "krishna_said_prefix" to "Lord Krishna Speaks:",
        "my_query_prefix" to "My Inquiry:"
    )
}
