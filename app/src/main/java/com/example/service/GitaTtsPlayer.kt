package com.example.service

import android.content.Context
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import android.util.Log
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import java.util.Locale

class GitaTtsPlayer(private val context: Context) {
    private var tts: TextToSpeech? = null
    private var isInitialized = false

    private val _isPlaying = MutableStateFlow(false)
    val isPlaying: StateFlow<Boolean> = _isPlaying

    private val _playbackSpeed = MutableStateFlow(1.0f)
    val playbackSpeed: StateFlow<Float> = _playbackSpeed

    private val _textProgress = MutableStateFlow("")
    val textProgress: StateFlow<String> = _textProgress

    init {
        initTts(useGoogle = true)
    }

    private fun initTts(useGoogle: Boolean) {
        Log.d("GitaTtsPlayer", "Initializing TextToSpeech engine (useGoogle = $useGoogle)...")
        try {
            if (useGoogle) {
                tts = TextToSpeech(context.applicationContext, { status ->
                    handleTtsInit(status, useGoogle)
                }, "com.google.android.tts")
            } else {
                tts = TextToSpeech(context.applicationContext) { status ->
                    handleTtsInit(status, useGoogle)
                }
            }
        } catch (e: Exception) {
            Log.e("GitaTtsPlayer", "Failed to create TTS instance with useGoogle=$useGoogle", e)
            if (useGoogle) {
                initTts(useGoogle = false)
            }
        }
    }

    private fun handleTtsInit(status: Int, wasGoogle: Boolean) {
        if (status == TextToSpeech.SUCCESS) {
            Log.d("GitaTtsPlayer", "TTS Engine initialized successfully (wasGoogle=$wasGoogle)")
            val localeHindi = Locale("hi", "IN")
            var result = tts?.setLanguage(localeHindi)
            
            if (result == TextToSpeech.LANG_NOT_SUPPORTED || result == TextToSpeech.LANG_MISSING_DATA) {
                Log.d("GitaTtsPlayer", "hi_IN not supported, trying base hindi locale")
                result = tts?.setLanguage(Locale("hi"))
            }
            
            if (result == TextToSpeech.LANG_NOT_SUPPORTED || result == TextToSpeech.LANG_MISSING_DATA) {
                Log.w("GitaTtsPlayer", "Hindi locale not supported natively. Trying default locale.")
                val defaultLocaleResult = tts?.setLanguage(Locale.getDefault())
                Log.d("GitaTtsPlayer", "Default locale set language response: $defaultLocaleResult")
            } else {
                Log.d("GitaTtsPlayer", "Language set successfully inside TTS: $result")
            }

            isInitialized = true
            tts?.setSpeechRate(_playbackSpeed.value)
            setupUtteranceListener()
        } else {
            Log.e("GitaTtsPlayer", "Initialization of TextToSpeech failed with status: $status (wasGoogle=$wasGoogle)")
            if (wasGoogle) {
                Log.d("GitaTtsPlayer", "Google TTS initialization failed, falling back to default device TTS engine")
                try {
                    tts?.shutdown()
                } catch (e: Exception) {}
                initTts(useGoogle = false)
            }
        }
    }

    private fun setupUtteranceListener() {
        tts?.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
            override fun onStart(utteranceId: String?) {
                Log.d("GitaTtsPlayer", "Started speaking: $utteranceId")
                _isPlaying.value = true
                val progressText = when (utteranceId) {
                    "sanskrit_shloka" -> "संस्कृत पाठ / Sanskrit Recitation"
                    "hindi_translation" -> "हिन्दी अनुवाद / Hindi Translation"
                    else -> utteranceId ?: ""
                }
                _textProgress.value = progressText
            }

            override fun onDone(utteranceId: String?) {
                Log.d("GitaTtsPlayer", "Done speaking element: $utteranceId")
                if (utteranceId == "sanskrit_shloka") {
                    _textProgress.value = "हिन्दी अनुवाद / Hindi Translation"
                } else {
                    _isPlaying.value = false
                    _textProgress.value = ""
                }
            }

            @Deprecated("Deprecated in Java", ReplaceWith("Log.e(\"GitaTtsPlayer\", \"Error speaking: \$utteranceId\")"))
            override fun onError(utteranceId: String?) {
                _isPlaying.value = false
                _textProgress.value = ""
                Log.e("GitaTtsPlayer", "Error speaking: $utteranceId")
            }

            override fun onError(utteranceId: String?, errorCode: Int) {
                _isPlaying.value = false
                _textProgress.value = ""
                Log.e("GitaTtsPlayer", "Error speaking: $utteranceId, error code: $errorCode")
            }
        })
    }

    fun speak(sanskritText: String, hindiTranslation: String) {
        if (tts == null) {
            initTts(useGoogle = true)
        }
        
        if (!isInitialized || tts == null) {
            Log.e("GitaTtsPlayer", "TTS not initialized")
            return
        }

        // Apply clean speech rate
        tts?.setSpeechRate(_playbackSpeed.value)

        // Clear previous speaking
        tts?.stop()

        // Speak Sanskrit first (using "sanskrit_shloka" as utteranceId)
        val speakSanskritParams = android.os.Bundle().apply {
            putString(TextToSpeech.Engine.KEY_PARAM_UTTERANCE_ID, "sanskrit_shloka")
        }
        tts?.speak(sanskritText, TextToSpeech.QUEUE_FLUSH, speakSanskritParams, "sanskrit_shloka")

        // Speak Hindi translation (using "hindi_translation" as utteranceId)
        val speakHindiParams = android.os.Bundle().apply {
            putString(TextToSpeech.Engine.KEY_PARAM_UTTERANCE_ID, "hindi_translation")
        }
        tts?.speak("हिन्दी अनुवाद: $hindiTranslation", TextToSpeech.QUEUE_ADD, speakHindiParams, "hindi_translation")
        
        _isPlaying.value = true
    }

    fun pause() {
        stop()
    }

    fun stop() {
        if (isInitialized && tts != null) {
            tts?.stop()
            _isPlaying.value = false
            _textProgress.value = ""
        }
    }

    fun setSpeed(speed: Float) {
        _playbackSpeed.value = speed
        if (isInitialized && tts != null) {
            tts?.setSpeechRate(speed)
        }
    }

    fun shutdown() {
        tts?.shutdown()
        tts = null
    }
}
