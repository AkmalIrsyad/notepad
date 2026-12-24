package com.example.notepad

import com.example.notepad.domain.model.Note
import com.example.notepad.domain.model.NoteColorTag
import com.example.notepad.domain.use_case.AddNote
import com.example.notepad.domain.use_case.DeleteNote
import com.example.notepad.domain.use_case.GetNote
import com.example.notepad.domain.use_case.GetNotes
import com.example.notepad.domain.use_case.NoteUseCases
import com.example.notepad.domain.use_case.TogglePinNote
import com.example.notepad.presentation.notes.NotesViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.TestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TestWatcher
import org.junit.runner.Description

@OptIn(ExperimentalCoroutinesApi::class)
class MainDispatcherRule(
    val dispatcher: TestDispatcher = StandardTestDispatcher()
) : TestWatcher() {
    override fun starting(description: Description) {
        Dispatchers.setMain(dispatcher)
    }

    override fun finished(description: Description) {
        Dispatchers.resetMain()
    }
}

@OptIn(ExperimentalCoroutinesApi::class)
class NotesViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private lateinit var repository: FakeNoteRepository
    private lateinit var viewModel: NotesViewModel

    @Before
    fun setUp() {
        repository = FakeNoteRepository()
        val useCases = NoteUseCases(
            getNotes = GetNotes(repository),
            getNote = GetNote(repository),
            addNote = AddNote(repository),
            deleteNote = DeleteNote(repository),
            togglePinNote = TogglePinNote(repository)
        )
        viewModel = NotesViewModel(useCases)
    }

    @Test
    fun `search dan filter color tag memperbarui NotesState`() = runTest {
        val collectJob = launch(mainDispatcherRule.dispatcher) {
            viewModel.state.collect {}
        }

        repository.emitNotes(
            listOf(
                Note(1, "Kotlin", "Flow & StateFlow", 10L, NoteColorTag.MINT.name, false),
                Note(2, "Compose", "Material 3 Chips", 20L, NoteColorTag.SKY.name, false)
            )
        )

        viewModel.onSearchQueryChange("Flow")
        viewModel.onColorTagFilterChange(NoteColorTag.MINT)
        advanceUntilIdle()

        val state = viewModel.state.value
        assertEquals(1, state.notes.size)
        assertEquals("Kotlin", state.notes.first().title)
        assertEquals(NoteColorTag.MINT, state.selectedColorTag)

        collectJob.cancel()
    }

    @Test
    fun `deleteNote lalu restoreNote mengembalikan catatan`() = runTest {
        val collectJob = launch(mainDispatcherRule.dispatcher) {
            viewModel.state.collect {}
        }

        val note = Note(1, "Draft", "Isi draft", 10L, NoteColorTag.DEFAULT.name, false)
        repository.emitNotes(listOf(note))
        advanceUntilIdle()

        viewModel.deleteNote(note)
        advanceUntilIdle()
        assertTrue(viewModel.state.value.notes.isEmpty())

        viewModel.restoreNote()
        advanceUntilIdle()
        assertEquals(1, viewModel.state.value.notes.size)
        assertEquals("Draft", viewModel.state.value.notes.first().title)

        collectJob.cancel()
    }
}
