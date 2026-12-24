package com.example.notepad

import com.example.notepad.domain.model.Note
import com.example.notepad.domain.repository.NoteRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.map

class FakeNoteRepository : NoteRepository {

    private val notesFlow = MutableStateFlow<List<Note>>(emptyList())
    private var nextId = 1

    override fun getNotes(): Flow<List<Note>> = notesFlow

    override suspend fun getNoteById(id: Int): Note? =
        notesFlow.value.find { it.id == id }

    override suspend fun insertNote(note: Note) {
        val current = notesFlow.value.toMutableList()
        val resolvedNote = if (note.id == null) {
            note.copy(id = nextId++)
        } else {
            note
        }
        val existingIndex = current.indexOfFirst { it.id == resolvedNote.id }
        if (existingIndex >= 0) {
            current[existingIndex] = resolvedNote
        } else {
            current.add(resolvedNote)
        }
        notesFlow.value = current
    }

    override suspend fun deleteNote(note: Note) {
        notesFlow.value = notesFlow.value.filterNot { it.id == note.id }
    }

    fun emitNotes(notes: List<Note>) {
        notesFlow.value = notes.map { note ->
            if (note.id == null) note.copy(id = nextId++) else note
        }
    }
}
