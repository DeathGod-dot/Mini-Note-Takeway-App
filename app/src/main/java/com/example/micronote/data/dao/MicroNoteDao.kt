package com.example.micronote.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.micronote.data.entity.MicroNote
import kotlinx.coroutines.flow.Flow

@Dao
interface MicroNoteDao {

    @Insert
    suspend fun insertNote(note: MicroNote)

    @Query("SELECT * FROM micro_notes  ORDER BY createdAt  DESC")
    fun getAllNotes(): Flow<List<MicroNote>>

    @Query("SELECT * FROM  micro_notes WHERE id = :noteId")
    fun getNoteById(noteId : Long): Flow<MicroNote?>
}