package com.example.notepad.domain.use_case

import com.example.notepad.domain.model.Note
import com.example.notepad.domain.repository.NoteRepository

class TogglePinNote(
    private val repository: NoteRepository
) {
    suspend operator fun invoke(note: Note) {
        repository.insertNote(note.copy(isPinned = !note.isPinned))
    }
}
