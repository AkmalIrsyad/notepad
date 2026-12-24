package com.example.notepad.presentation.notes

import com.example.notepad.domain.model.Note
import com.example.notepad.domain.model.NoteColorTag
import com.example.notepad.domain.util.NoteOrderType
import com.example.notepad.domain.util.SortDirection

data class NotesState(
    val notes: List<Note> = emptyList(),
    val searchQuery: String = "",
    val selectedColorTag: NoteColorTag? = null,
    val orderType: NoteOrderType = NoteOrderType.DATE,
    val sortDirection: SortDirection = SortDirection.DESCENDING
)
