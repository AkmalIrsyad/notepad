package com.example.notepad.domain.use_case

import com.example.notepad.domain.model.Note
import com.example.notepad.domain.model.NoteColorTag
import com.example.notepad.domain.repository.NoteRepository
import com.example.notepad.domain.util.NoteOrderType
import com.example.notepad.domain.util.SortDirection
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class GetNotes(
    private val repository: NoteRepository
) {
    operator fun invoke(
        searchQuery: String = "",
        selectedColorTag: NoteColorTag? = null,
        orderType: NoteOrderType = NoteOrderType.DATE,
        sortDirection: SortDirection = SortDirection.DESCENDING
    ): Flow<List<Note>> {
        return repository.getNotes().map { notes ->
            val filtered = notes.filter { note ->
                val matchesQuery = searchQuery.isBlank() || run {
                    val query = searchQuery.trim()
                    note.title.contains(query, ignoreCase = true) ||
                        note.content.contains(query, ignoreCase = true)
                }
                val matchesColor = selectedColorTag == null ||
                    NoteColorTag.fromName(note.colorTag) == selectedColorTag
                matchesQuery && matchesColor
            }

            val ordered = when (orderType) {
                NoteOrderType.DATE -> when (sortDirection) {
                    SortDirection.ASCENDING -> filtered.sortedBy { it.timestamp }
                    SortDirection.DESCENDING -> filtered.sortedByDescending { it.timestamp }
                }
                NoteOrderType.TITLE -> when (sortDirection) {
                    SortDirection.ASCENDING -> filtered.sortedBy { it.title.lowercase() }
                    SortDirection.DESCENDING -> filtered.sortedByDescending { it.title.lowercase() }
                }
            }

            ordered.sortedByDescending { it.isPinned }
        }
    }
}
class GetNote(private val repository: NoteRepository) {
    suspend operator fun invoke(id: Int): Note? = repository.getNoteById(id)
}
