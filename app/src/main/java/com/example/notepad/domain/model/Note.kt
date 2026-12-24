package com.example.notepad.domain.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "notes")
data class Note(
    val title: String,
    val content: String,
    val timestamp: Long,
    val colorTag: String = NoteColorTag.DEFAULT.name,
    val isPinned: Boolean = false,
    @PrimaryKey(autoGenerate = true) val id: Int? = null
)

class InvalidNoteException(message: String) : Exception(message)
