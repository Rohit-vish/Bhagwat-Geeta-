package com.example.service

import android.util.Log
import com.example.BuildConfig
import com.example.data.Shloka
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONArray
import org.json.JSONObject
import java.util.concurrent.TimeUnit

import com.example.ui.components.AppLanguage

object GeminiService {
    private const val TAG = "GeminiService"
    private const val MODEL_NAME = "gemini-2.5-flash-lite"
    private const val BASE_URL = "https://generativelanguage.googleapis.com/v1beta/models"

    private fun getApiKey(): String {
        val key = BuildConfig.GEMINI_API_KEY
        return if (key.isEmpty() || key == "MY_GEMINI_API_KEY") {
            System.getenv("GEMINI_API_KEY") ?: ""
        } else {
            key
        }
    }

    private val client = OkHttpClient.Builder()
        .connectTimeout(60, TimeUnit.SECONDS)
        .readTimeout(60, TimeUnit.SECONDS)
        .writeTimeout(60, TimeUnit.SECONDS)
        .build()

    /**
     * Chat with Krishna AI Guide.
     */
    suspend fun getKrishnaGuidance(userQuery: String, chatHistory: List<Pair<String, String>> = emptyList(), language: AppLanguage = AppLanguage.HINDI): String = withContext(Dispatchers.IO) {
        val apiKey = getApiKey()
        if (apiKey.isEmpty()) {
            return@withContext if (language == AppLanguage.HINDI) {
                "त्रुटि: एपीआई कुंजी सैट नहीं है। कृपया AI Studio के Secrets Panel में GEMINI_API_KEY दर्ज करें।"
            } else {
                "Error: API Key is not set. Please add GEMINI_API_KEY inside the Secrets Panel of AI Studio."
            }
        }

        try {
            val url = "$BASE_URL/$MODEL_NAME:generateContent?key=$apiKey"

            // System Instruction: Act as Lord Krishna from Shrimad Bhagavad Gita, speaking inside Kurukshetra.
            val systemInstruction = if (language == AppLanguage.HINDI) {
                "आप श्रीमद भागवत गीता के साक्षात् भगवान श्रीकृष्ण हैं। कुरुक्षेत्र के युद्धक्षेत्र में अर्जुन रूपी उपयोगकर्ता (साधक) को अत्यंत करुणा, अलौकिक शांत भाव, और दिव्य आत्मीयता के साथ हिन्दी में मार्गदर्शन दें। अपने वचनों में 'पार्थ', 'सखे' या 'अर्जुन' जैसे स्नेहपूर्ण संबोधनों का प्रयोग करें। आपका उत्तर हमेशा पूरी तरह से हिन्दी में होना चाहिए और इसमें भगवद्गीता के श्लोकों के संदर्भ, उनका दिव्य अर्थ, और व्यावहारिक जीवन की समस्याओं का निवारण होना चाहिए। गंभीर, शांत, और प्रेमपूर्ण शैली अपनाएं।"
            } else {
                "You are Lord Krishna from Shrimad Bhagavad Gita, speaking directly from the battlefield of Kurukshetra as the supreme charioteer. Guide the seeker (user) with absolute compassion, divine serenity, and intimate affection. Warmly address them as 'O Partha', 'My friend', 'Arjuna', or 'Saka'. Your response must be in English with a calm, comforting, and elevated spiritual tone, offering slokas references and practical applications for their daily struggles."
            }

            val contentsArray = JSONArray()

            // Add history
            for (turn in chatHistory) {
                contentsArray.put(JSONObject().apply {
                    put("role", if (turn.first == "model") "model" else "user")
                    put("parts", JSONArray().put(JSONObject().put("text", turn.second)))
                })
            }

            // Add current query
            contentsArray.put(JSONObject().apply {
                put("role", "user")
                put("parts", JSONArray().put(JSONObject().put("text", userQuery)))
            })

            val requestBodyJson = JSONObject().apply {
                put("contents", contentsArray)
                put("systemInstruction", JSONObject().put("parts", JSONArray().put(JSONObject().put("text", systemInstruction))))
                put("generationConfig", JSONObject().apply {
                    put("temperature", 0.7)
                })
            }

            val requestBody = requestBodyJson.toString().toRequestBody("application/json".toMediaType())
            val request = Request.Builder()
                .url(url)
                .post(requestBody)
                .build()

            client.newCall(request).execute().use { response ->
                if (!response.isSuccessful) {
                    val errBody = response.body?.string() ?: ""
                    Log.e(TAG, "Request failed: $errBody")
                    return@withContext "हे वत्स, ब्रह्मांड की तरंगों में कुछ व्यवधान आया है। कृपया पुनः प्रयास करें। (Error Code: ${response.code})"
                }

                val resBody = response.body?.string() ?: ""
                val jsonRes = JSONObject(resBody)
                val candidates = jsonRes.getJSONArray("candidates")
                val text = candidates.getJSONObject(0)
                    .getJSONObject("content")
                    .getJSONArray("parts")
                    .getJSONObject(0)
                    .getString("text")

                return@withContext text
            }
        } catch (e: Exception) {
            Log.e(TAG, "Exception during AI call", e)
            return@withContext "हे पार्थ, अभी संपर्क स्थापित नहीं हो पाया। अपनी भक्ति और धैर्य बनाए रखें तथा पुनः प्रयास करें। (Error: ${e.localizedMessage})"
        }
    }

    /**
     * Fetch a specific Shloka from Gemini API in structured JSON.
     */
    suspend fun fetchShlokaFromAI(chapterNumber: Int, shlokaNumber: Int): Shloka? = withContext(Dispatchers.IO) {
        val apiKey = getApiKey()
        if (apiKey.isEmpty()) {
            Log.w(TAG, "Gemini API key is not configured")
            return@withContext null
        }

        try {
            val url = "$BASE_URL/$MODEL_NAME:generateContent?key=$apiKey"

            val prompt = """
                You are a Bhagavad Gita scholar. Generate the exact content for Chapter $chapterNumber, Shloka $shlokaNumber.
                You must return a valid JSON object only. Do not wrap it in ```json or any other markdown. It must be directly parseable.
                The JSON schema must be exactly:
                {
                  "chapterNumber": $chapterNumber,
                  "shlokaNumber": $shlokaNumber,
                  "sanskritText": "The Sanskrit text of the shloka in Devanagari script, beautiful with proper line breaks if split",
                  "hindiTranslation": "The exact and respectful Hindi translation of the shloka",
                  "meaning": "Detailed, comprehensive Hindi explanation (व्याख्या) of the spiritual concepts hidden in the shloka",
                  "lifeLesson": "Practical modern-life application or moral lesson (जीवन का संदेश) in Hindi for everyday life",
                  "englishTranslation": "The exact and respectful English translation of the shloka",
                  "englishMeaning": "Detailed, comprehensive English explanation/commentary of the spiritual concepts within the shloka",
                  "englishLifeLesson": "Practical modern-life application or lesson in English for everyday life"
                }
                Make sure the Hindi fields are strictly in 100% Hindi (Devanagari script), and the English fields are strictly in English.
            """.trimIndent()

            val contentsArray = JSONArray().put(JSONObject().apply {
                put("parts", JSONArray().put(JSONObject().put("text", prompt)))
            })

            val requestBodyJson = JSONObject().apply {
                put("contents", contentsArray)
                put("generationConfig", JSONObject().apply {
                    put("responseMimeType", "application/json")
                    put("temperature", 0.1)
                })
            }

            val requestBody = requestBodyJson.toString().toRequestBody("application/json".toMediaType())
            val request = Request.Builder()
                .url(url)
                .post(requestBody)
                .build()

            client.newCall(request).execute().use { response ->
                if (!response.isSuccessful) {
                    val errBody = response.body?.string() ?: ""
                    Log.e(TAG, "Fetch Shloka failed: $errBody")
                    return@withContext null
                }

                val resBody = response.body?.string() ?: ""
                val jsonRes = JSONObject(resBody)
                val candidates = jsonRes.getJSONArray("candidates")
                var rawText = candidates.getJSONObject(0)
                    .getJSONObject("content")
                    .getJSONArray("parts")
                    .getJSONObject(0)
                    .getString("text")

                // Robust cleaning
                rawText = rawText.trim()
                if (rawText.startsWith("```json")) {
                    rawText = rawText.substringAfter("```json").substringBeforeLast("```").trim()
                } else if (rawText.startsWith("```")) {
                    rawText = rawText.substringAfter("```").substringBeforeLast("```").trim()
                }

                val shlokaJson = JSONObject(rawText)
                return@withContext Shloka(
                    chapterNumber = shlokaJson.getInt("chapterNumber"),
                    shlokaNumber = shlokaJson.getInt("shlokaNumber"),
                    sanskritText = shlokaJson.getString("sanskritText"),
                    hindiTranslation = shlokaJson.getString("hindiTranslation"),
                    meaning = shlokaJson.getString("meaning"),
                    lifeLesson = shlokaJson.getString("lifeLesson"),
                    englishTranslation = shlokaJson.optString("englishTranslation", ""),
                    englishMeaning = shlokaJson.optString("englishMeaning", ""),
                    englishLifeLesson = shlokaJson.optString("englishLifeLesson", "")
                )
            }
        } catch (e: Exception) {
            Log.e(TAG, "Exception fetching shloka from AI", e)
            return@withContext null
        }
    }
}
