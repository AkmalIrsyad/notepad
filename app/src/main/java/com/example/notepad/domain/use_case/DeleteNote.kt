package com.example.notepad.domain.use_case

import com.example.notepad.domain.model.Note
import com.example.notepad.domain.repository.NoteRepository

class DeleteNote(private val repository: NoteRepository) {
    suspend operator fun invoke(note: Note) = repository.deleteNote(note)
}
