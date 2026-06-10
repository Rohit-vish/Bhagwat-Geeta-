package com.example.data

import kotlinx.coroutines.flow.Flow

class GitaRepository(
    private val chapterDao: ChapterDao,
    private val shlokaDao: ShlokaDao,
    private val bookmarkDao: BookmarkDao,
    private val historyDao: HistoryDao
) {
    val allChapters: Flow<List<Chapter>> = chapterDao.getAllChapters()

    fun getChapterByNumber(number: Int): Flow<Chapter?> {
        return chapterDao.getChapterByNumber(number)
    }

    fun getShlokasForChapter(chapterNumber: Int): Flow<List<Shloka>> {
        return shlokaDao.getShlokasForChapter(chapterNumber)
    }

    fun getShloka(chapterNumber: Int, shlokaNumber: Int): Flow<Shloka?> {
        return shlokaDao.getShloka(chapterNumber, shlokaNumber)
    }

    fun searchShlokas(query: String): Flow<List<Shloka>> {
        return shlokaDao.searchShlokas(query)
    }

    val allBookmarks: Flow<List<Bookmark>> = bookmarkDao.getAllBookmarks()

    fun isBookmarked(chapterNumber: Int, shlokaNumber: Int): Flow<Boolean> {
        return bookmarkDao.isBookmarked(chapterNumber, shlokaNumber)
    }

    suspend fun insertBookmark(bookmark: Bookmark) {
        bookmarkDao.insertBookmark(bookmark)
    }

    suspend fun deleteBookmark(chapterNumber: Int, shlokaNumber: Int) {
        bookmarkDao.deleteBookmark(chapterNumber, shlokaNumber)
    }

    suspend fun updateBookmarkNotes(chapterNumber: Int, shlokaNumber: Int, notes: String) {
        bookmarkDao.updateBookmarkNotes(chapterNumber, shlokaNumber, notes)
    }

    fun getHistory(limit: Int = 20): Flow<List<ReadingHistory>> {
        return historyDao.getHistory(limit)
    }

    suspend fun insertHistory(history: ReadingHistory) {
        historyDao.insertHistory(history)
    }

    suspend fun clearHistory() {
        historyDao.clearHistory()
    }

    suspend fun insertShloka(shloka: Shloka) {
        shlokaDao.insertShlokas(listOf(shloka))
    }
}
