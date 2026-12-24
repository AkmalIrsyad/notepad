package com.example.notepad.domain.use_case

import com.example.notepad.domain.model.InvalidNoteException
import com.example.notepad.domain.model.Note
import com.example.notepad.domain.repository.NoteRepository

class AddNote(private val repository: NoteRepository) {
    @Throws(InvalidNoteException::class)
    suspend operator fun invoke(note: Note) {
        if (note.title.isBlank()) {
            throw InvalidNoteException("Judul catatan tidak boleh kosong.")
        }
        if (note.content.isBlank()) {
            throw InvalidNoteException("Isi catatan tidak boleh kosong.")
        }
        repository.insertNote(note)
    }
}
