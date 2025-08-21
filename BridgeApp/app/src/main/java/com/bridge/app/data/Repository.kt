package com.bridge.app.data

import android.content.Context
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import org.json.JSONArray
import java.io.BufferedReader
import java.io.InputStreamReader
import java.time.LocalDate

class Repository(
    private val context: Context,
    private val db: AppDatabase
) {
    private val promptDao = db.promptDao()
    private val entryDao = db.entryDao()

    fun observeAllPrompts(): Flow<List<Prompt>> = promptDao.observeAll()

    fun observeTodayEntry(): Flow<Entry?> = entryDao.observeForDay(LocalDate.now().toEpochDay())

    fun observeAllEntries(): Flow<List<Entry>> = entryDao.observeAll()

    suspend fun addEntryForToday(promptId: Int?, content: String) {
        val entry = Entry(
            epochDay = LocalDate.now().toEpochDay(),
            promptId = promptId,
            content = content
        )
        entryDao.insert(entry)
    }

    suspend fun seedPromptsIfNeeded() {
        if (promptDao.count() > 0) return
        val prompts = readPromptsFromAssets()
        if (prompts.isNotEmpty()) {
            promptDao.insertAll(prompts)
        }
    }

    private fun readPromptsFromAssets(): List<Prompt> {
        val assets = context.assets
        return try {
            assets.open("prompts.json").use { input ->
                val reader = BufferedReader(InputStreamReader(input))
                val json = reader.readText()
                val array = JSONArray(json)
                val list = mutableListOf<Prompt>()
                for (i in 0 until array.length()) {
                    val obj = array.getJSONObject(i)
                    list.add(
                        Prompt(
                            text = obj.getString("text"),
                            category = obj.getString("category")
                        )
                    )
                }
                list
            }
        } catch (_: Throwable) {
            emptyList()
        }
    }
}
