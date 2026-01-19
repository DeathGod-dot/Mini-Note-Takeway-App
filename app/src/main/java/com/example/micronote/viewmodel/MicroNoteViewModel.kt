package com.example.micronote.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.micronote.data.database.MicroNoteDatabase
import com.example.micronote.data.entity.MicroNote
import com.example.micronote.data.repository.MicroNoteRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class MicroNoteViewModel(application: Application): AndroidViewModel(application){

    private val repository: MicroNoteRepository
    val allNotes : Flow<List<MicroNote>>

    init {
        val dao = MicroNoteDatabase
            .getDatabase(application)
            .microNoteDao()

        repository = MicroNoteRepository(dao)
        allNotes = repository.getAllNotes()
    }

    fun addNote(content: String){
        if (content.isBlank()) return

        val note = MicroNote(
            content = content,
            createdAt = System.currentTimeMillis()
        )

        viewModelScope.launch {
            repository.insertNote(note)
        }
    }

    fun getNoteById(noteId: Long): Flow<MicroNote?>{
        return repository.getNoteById(noteId)
    }
}
