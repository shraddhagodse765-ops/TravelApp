package com.example.travelapp

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query

@Dao
interface MemoryDao {

    @Insert
    suspend fun insertMemory(memory: Memory)

    @Query("SELECT * FROM memories ORDER BY id DESC")
    suspend fun getAllMemories(): List<Memory>

    @Query("SELECT COUNT(*) FROM memories")
    suspend fun getMemoryCount(): Int

    @Delete
    suspend fun deleteMemory(memory: Memory)
}