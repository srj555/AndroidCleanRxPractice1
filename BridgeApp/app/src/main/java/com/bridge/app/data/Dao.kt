package com.bridge.app.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface PromptDao {
    @Query("SELECT * FROM prompts ORDER BY id ASC")
    fun observeAll(): Flow<List<Prompt>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(prompts: List<Prompt>)

    @Query("SELECT COUNT(*) FROM prompts")
    suspend fun count(): Int
}

@Dao
interface EntryDao {
    @Query("SELECT * FROM entries WHERE epochDay = :epochDay ORDER BY id DESC LIMIT 1")
    fun observeForDay(epochDay: Long): Flow<Entry?>

    @Query("SELECT * FROM entries ORDER BY epochDay DESC, id DESC")
    fun observeAll(): Flow<List<Entry>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(entry: Entry)
}
