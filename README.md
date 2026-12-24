# Notepad App — Material Design 3

Aplikasi pencatat (*notepad*) Android modern yang dibangun menggunakan **Kotlin**, **Jetpack Compose**, **Material Design 3**, **Room Database**, dan **Clean Architecture (MVVM)**.

## Fitur Utama

- **Material Design 3 & Dynamic Color** — Mendukung tema *light/dark* otomatis serta warna dinamis di Android 12+ (`dynamicLightColorScheme` / `dynamicDarkColorScheme`).
- **Manajemen Catatan (CRUD)** — Tambah, edit, lihat, dan hapus catatan secara lokal menggunakan Room Database, lengkap dengan fitur **Urungkan (*Undo*)** melalui *Snackbar*.
- **Pinned Notes** — Sematkan catatan penting agar selalu tampil di bagian paling atas daftar.
- **Color Tag Selection** — Kategorikan catatan dengan 6 pilihan warna (`Default`, `Kuning`, `Hijau`, `Biru`, `Merah Muda`, `Ungu`) yang ramah di *light* maupun *dark mode*.
- **Pencarian & Penyortiran** — Cari berdasarkan judul atau isi catatan, filter berdasarkan warna tag, dan urutkan berdasarkan **Tanggal** atau **Judul** (Ascending/Descending).
- **Transisi Motion** — Navigasi antar layar (*forward/backward*) menggunakan animasi geser horizontal dan *fade* yang mulus (`NoteMotionSpec`).
- **Migrasi Database Aman** — Dilengkapi `MIGRATION_1_2` Room sehingga pembaruan skema (`colorTag` dan `isPinned`) tidak menghapus catatan lama.

---

## Screenshots

|             Daftar Catatan & Pin              |                 Tambah / Edit Catatan                 |              Pencarian & Filter Warna               |
|:---------------------------------------------:|:-----------------------------------------------------:|:---------------------------------------------------:|
| ![Daftar Catatan](screenshots/notes_list.jpg) | ![Tambah Edit Catatan](screenshots/add_edit_note.jpg) | ![Pencarian dan Filter](screenshots/notes_list.jpg) |


## Arsitektur & Teknologi

Proyek ini menerapkan **Clean Architecture** dengan pemisahan layer `data`, `domain`, dan `presentation`:

```text
com.example.notepad
├── data
│   ├── data_source        # NoteDatabase, NoteDao, & Migration
│   └── repository         # NoteRepositoryImpl
├── di                     # AppModule (Dagger Hilt)
├── domain
│   ├── model              # Note, NoteColorTag, InvalidNoteException
│   ├── repository         # NoteRepository interface
│   ├── use_case           # GetNotes, GetNote, AddNote, DeleteNote, TogglePinNote
│   └── util               # NoteOrderType, SortDirection
├── presentation
│   ├── add_edit_note      # AddEditNoteScreen & AddEditNoteViewModel
│   ├── navigation         # NoteMotionSpec (forward/backward transitions)
│   ├── notes              # NotesScreen, NotesViewModel, NotesState
│   └── theme              # NotepadTheme & NoteColorTagStyle
└── MainActivity.kt
