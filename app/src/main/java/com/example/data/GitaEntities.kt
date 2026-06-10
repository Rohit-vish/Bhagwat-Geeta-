package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.io.Serializable

@Entity(tableName = "chapters")
data class Chapter(
    @PrimaryKey val number: Int,
    val sanskritName: String,
    val hindiName: String,
    val totalShlokas: Int,
    val description: String
) : Serializable

@Entity(tableName = "shlokas", primaryKeys = ["chapterNumber", "shlokaNumber"])
data class Shloka(
    val chapterNumber: Int,
    val shlokaNumber: Int,
    val sanskritText: String,
    val hindiTranslation: String,
    val meaning: String,
    val lifeLesson: String,
    val englishTranslation: String = "",
    val englishMeaning: String = "",
    val englishLifeLesson: String = ""
) : Serializable

@Entity(tableName = "bookmarks", primaryKeys = ["chapterNumber", "shlokaNumber"])
data class Bookmark(
    val chapterNumber: Int,
    val shlokaNumber: Int,
    val notes: String = "",
    val timestamp: Long = System.currentTimeMillis()
) : Serializable

@Entity(tableName = "reading_history", primaryKeys = ["chapterNumber", "shlokaNumber"])
data class ReadingHistory(
    val chapterNumber: Int,
    val shlokaNumber: Int,
    val timestamp: Long = System.currentTimeMillis()
) : Serializable
