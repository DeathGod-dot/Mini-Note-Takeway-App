package com.example.micronote.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "micro_notes")
data class MicroNote(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0L,
    val content: String,
    val createdAt: Long
)
