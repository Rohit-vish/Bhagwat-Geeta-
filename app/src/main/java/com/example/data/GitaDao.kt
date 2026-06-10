package com.example.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface ChapterDao {
    @Query("SELECT * FROM chapters ORDER BY number ASC")
    fun getAllChapters(): Flow<List<Chapter>>

    @Query("SELECT * FROM chapters WHERE number = :number LIMIT 1")
    fun getChapterByNumber(number: Int): Flow<Chapter?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertChapters(chapters: List<Chapter>)

    @Query("SELECT COUNT(*) FROM chapters")
    suspend fun getChapterCount(): Int
}

@Dao
interface ShlokaDao {
    @Query("SELECT * FROM shlokas WHERE chapterNumber = :chapterNumber ORDER BY shlokaNumber ASC")
    fun getShlokasForChapter(chapterNumber: Int): Flow<List<Shloka>>

    @Query("SELECT * FROM shlokas WHERE chapterNumber = :chapterNumber AND shlokaNumber = :shlokaNumber LIMIT 1")
    fun getShloka(chapterNumber: Int, shlokaNumber: Int): Flow<Shloka?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertShlokas(shlokas: List<Shloka>)

    @Query("""
        SELECT * FROM shlokas 
        WHERE sanskritText LIKE '%' || :query || '%' 
        OR hindiTranslation LIKE '%' || :query || '%' 
        OR meaning LIKE '%' || :query || '%' 
        OR lifeLesson LIKE '%' || :query || '%'
    """)
    fun searchShlokas(query: String): Flow<List<Shloka>>
}

@Dao
interface BookmarkDao {
    @Query("SELECT * FROM bookmarks ORDER BY timestamp DESC")
    fun getAllBookmarks(): Flow<List<Bookmark>>

    @Query("SELECT EXISTS(SELECT 1 FROM bookmarks WHERE chapterNumber = :chapterNumber AND shlokaNumber = :shlokaNumber)")
    fun isBookmarked(chapterNumber: Int, shlokaNumber: Int): Flow<Boolean>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBookmark(bookmark: Bookmark)

    @Query("DELETE FROM bookmarks WHERE chapterNumber = :chapterNumber AND shlokaNumber = :shlokaNumber")
    suspend fun deleteBookmark(chapterNumber: Int, shlokaNumber: Int)

    @Query("UPDATE bookmarks SET notes = :notes WHERE chapterNumber = :chapterNumber AND shlokaNumber = :shlokaNumber")
    suspend fun updateBookmarkNotes(chapterNumber: Int, shlokaNumber: Int, notes: String)
}

@Dao
interface HistoryDao {
    @Query("SELECT * FROM reading_history ORDER BY timestamp DESC LIMIT :limit")
    fun getHistory(limit: Int): Flow<List<ReadingHistory>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertHistory(history: ReadingHistory)

    @Query("DELETE FROM reading_history")
    suspend fun clearHistory()
}
