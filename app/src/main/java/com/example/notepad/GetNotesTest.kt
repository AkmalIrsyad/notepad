package com.example.notepad

import com.example.notepad.domain.model.Note
import com.example.notepad.domain.model.NoteColorTag
import com.example.notepad.domain.use_case.GetNotes
import com.example.notepad.domain.util.NoteOrderType
import com.example.notepad.domain.util.SortDirection
import kotlinx.coroutines.flow.first


class GetNotesTest {

    private lateinit var repository: FakeNoteRepository
    private lateinit var getNotes: GetNotes

    @Before
    fun setUp() {
        repository = FakeNoteRepository()
        getNotes = GetNotes(repository)

        repository.emitNotes(
            listOf(
                Note(
                    id = 1,
                    title = "Belanja Mingguan",
                    content = "Beli kopi dan roti",
                    timestamp = 100L,
                    colorTag = NoteColorTag.AMBER.name,
                    isPinned = false
                ),
                Note(
                    id = 2,
                    title = "Arsitektur Android",
                    content = "Review Room KSP dan Hilt",
                    timestamp = 300L,
                    colorTag = NoteColorTag.SKY.name,
                    isPinned = false
                ),
                Note(
                    id = 3,
                    title = "Catatan Rapat",
                    content = "Target rilis aplikasi kopi",
                    timestamp = 200L,
                    colorTag = NoteColorTag.AMBER.name,
                    isPinned = true
                )
            )
        )
    }

    @Test
    fun `pinned notes selalu berada di urutan teratas`() = runTest {
        val result = getNotes(
            orderType = NoteOrderType.DATE,
            sortDirection = SortDirection.DESCENDING
        ).first()

        assertEquals(3, result.first().id)
        assertEquals(listOf(3, 2, 1), result.map { it.id })
    }

    @Test
    fun `pencarian menyaring berdasarkan judul atau isi secara case-insensitive`() = runTest {
        val result = getNotes(searchQuery = "KOPI").first()

        assertEquals(listOf(3, 1), result.map { it.id })
    }

    @Test
    fun `filter color tag hanya mengembalikan catatan dengan warna cocok`() = runTest {
        val result = getNotes(selectedColorTag = NoteColorTag.AMBER).first()

        assertEquals(listOf(3, 1), result.map { it.id })
    }

    @Test
    fun `urutkan berdasarkan judul ascending setelah pinned`() = runTest {
        val result = getNotes(
            orderType = NoteOrderType.TITLE,
            sortDirection = SortDirection.ASCENDING
        ).first()

        assertEquals(
            listOf("Catatan Rapat", "Arsitektur Android", "Belanja Mingguan"),
            result.map { it.title }
        )
    }
}
