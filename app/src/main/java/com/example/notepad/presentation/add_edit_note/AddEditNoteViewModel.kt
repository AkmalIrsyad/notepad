package com.example.notepad.presentation.add_edit_note

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.notepad.domain.model.InvalidNoteException
import com.example.notepad.domain.model.Note
import com.example.notepad.domain.model.NoteColorTag
import com.example.notepad.domain.use_case.NoteUseCases
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AddEditNoteViewModel @Inject constructor(
    private val noteUseCases: NoteUseCases,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val _title = mutableStateOf("")
    val title: State<String> = _title

    private val _content = mutableStateOf("")
    val content: State<String> = _content

    private val _selectedColorTag = mutableStateOf(NoteColorTag.DEFAULT)
    val selectedColorTag: State<NoteColorTag> = _selectedColorTag

    private val _isPinned = mutableStateOf(false)
    val isPinned: State<Boolean> = _isPinned

    private val _eventFlow = MutableSharedFlow<UiEvent>()
    val eventFlow = _eventFlow.asSharedFlow()

    private var currentNoteId: Int? = null
    private var currentTimestamp: Long? = null

    init {
        savedStateHandle.get<Int>("noteId")?.let { noteId ->
            if (noteId != -1) {
                viewModelScope.launch {
                    noteUseCases.getNote(noteId)?.also { note ->
                        currentNoteId = note.id
                        currentTimestamp = note.timestamp
                        _title.value = note.title
                        _content.value = note.content
                        _selectedColorTag.value = NoteColorTag.fromName(note.colorTag)
                        _isPinned.value = note.isPinned
                    }
                }
            }
        }
    }

    fun onTitleChange(newTitle: String) {
        _title.value = newTitle
    }

    fun onContentChange(newContent: String) {
        _content.value = newContent
    }

    fun onColorTagChange(tag: NoteColorTag) {
        _selectedColorTag.value = tag
    }

    fun onTogglePin() {
        _isPinned.value = !_isPinned.value
    }

    fun saveNote() {
        viewModelScope.launch {
            try {
                noteUseCases.addNote(
                    Note(
                        title = title.value,
                        content = content.value,
                        timestamp = currentTimestamp ?: System.currentTimeMillis(),
                        colorTag = selectedColorTag.value.name,
                        isPinned = isPinned.value,
                        id = currentNoteId
                    )
                )
                _eventFlow.emit(UiEvent.SaveNote)
            } catch (e: InvalidNoteException) {
                _eventFlow.emit(UiEvent.ShowSnackbar(e.message ?: "Gagal menyimpan catatan"))
            }
        }
    }

    sealed class UiEvent {
        data class ShowSnackbar(val message: String) : UiEvent()
        object SaveNote : UiEvent()
    }
}
