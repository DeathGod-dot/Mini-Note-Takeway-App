package com.example.micronote.data.repository

import com.example.micronote.data.dao.MicroNoteDao
import com.example.micronote.data.entity.MicroNote
import kotlinx.coroutines.flow.Flow

class MicroNoteRepository(
    private val microNoteDao: MicroNoteDao
){

    fun getAllNotes(): Flow<List<MicroNote>>{
        return microNoteDao.getAllNotes()
    }

    fun getNoteById(noteId: Long): Flow<MicroNote?>{
        return microNoteDao.getNoteById(noteId)
    }

    suspend fun insertNote(note: MicroNote){
        microNoteDao.insertNote(note)
    }
}