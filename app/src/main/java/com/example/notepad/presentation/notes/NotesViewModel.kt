// presentation/notes/NotesViewModel.kt
package com.example.notepad.presentation.notes

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.notepad.domain.model.Note
import com.example.notepad.domain.model.NoteColorTag
import com.example.notepad.domain.use_case.NoteUseCases
import com.example.notepad.domain.util.NoteOrderType
import com.example.notepad.domain.util.SortDirection
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class NotesViewModel @Inject constructor(
    private val noteUseCases: NoteUseCases
) : ViewModel() {

    private val _searchQuery = MutableStateFlow("")
    private val _selectedColorTag = MutableStateFlow<NoteColorTag?>(null)
    private val _orderType = MutableStateFlow(NoteOrderType.DATE)
    private val _sortDirection = MutableStateFlow(SortDirection.DESCENDING)

    private data class FilterConfig(
        val query: String,
        val colorTag: NoteColorTag?,
        val orderType: NoteOrderType,
        val sortDirection: SortDirection
    )

    private val filterConfig = combine(
        _searchQuery,
        _selectedColorTag,
        _orderType,
        _sortDirection
    ) { query, colorTag, orderType, sortDirection ->
        FilterConfig(query, colorTag, orderType, sortDirection)
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    val state: StateFlow<NotesState> = filterConfig
        .flatMapLatest { config ->
            noteUseCases.getNotes(
                searchQuery = config.query,
                selectedColorTag = config.colorTag,
                orderType = config.orderType,
                sortDirection = config.sortDirection
            ).map { notes ->
                NotesState(
                    notes = notes,
                    searchQuery = config.query,
                    selectedColorTag = config.colorTag,
                    orderType = config.orderType,
                    sortDirection = config.sortDirection
                )
            }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = NotesState()
        )

    private var recentlyDeletedNote: Note? = null

    fun onSearchQueryChange(query: String) {
        _searchQuery.value = query
    }

    fun onColorTagFilterChange(tag: NoteColorTag?) {
        _selectedColorTag.value = if (_selectedColorTag.value == tag) null else tag
    }

    fun onTogglePin(note: Note) {
        viewModelScope.launch {
            noteUseCases.togglePinNote(note)
        }
    }

    fun onOrderTypeChange(newOrderType: NoteOrderType) {
        if (_orderType.value == newOrderType) {
            toggleSortDirection()
        } else {
            _orderType.value = newOrderType
            _sortDirection.value = when (newOrderType) {
                NoteOrderType.DATE -> SortDirection.DESCENDING
                NoteOrderType.TITLE -> SortDirection.ASCENDING
            }
        }
    }

    fun toggleSortDirection() {
        _sortDirection.value = if (_sortDirection.value == SortDirection.ASCENDING) {
            SortDirection.DESCENDING
        } else {
            SortDirection.ASCENDING
        }
    }

    fun deleteNote(note: Note) {
        viewModelScope.launch {
            noteUseCases.deleteNote(note)
            recentlyDeletedNote = note
        }
    }

    fun restoreNote() {
        viewModelScope.launch {
            noteUseCases.addNote(recentlyDeletedNote ?: return@launch)
            recentlyDeletedNote = null
        }
    }
}
