package com.example.notepad.domain.model

enum class NoteColorTag(val label: String) {
    DEFAULT("Default"),
    AMBER("Kuning"),
    MINT("Hijau"),
    SKY("Biru"),
    CORAL("Merah Muda"),
    LAVENDER("Ungu");

    companion object {
        fun fromName(value: String?): NoteColorTag =
            entries.find { it.name == value } ?: DEFAULT
    }
}
