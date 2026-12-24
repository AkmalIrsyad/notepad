package com.example.notepad.presentation.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import com.example.notepad.domain.model.NoteColorTag

data class NoteTagPalette(
    val containerColor: Color,
    val swatchColor: Color
)

@Composable
fun NoteColorTag.palette(isDark: Boolean): NoteTagPalette {
    return when (this) {
        NoteColorTag.DEFAULT -> NoteTagPalette(
            containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
            swatchColor = MaterialTheme.colorScheme.outline
        )
        NoteColorTag.AMBER -> NoteTagPalette(
            containerColor = if (isDark) Color(0xFF3A3012) else Color(0xFFFFF3CC),
            swatchColor = if (isDark) Color(0xFFE5B842) else Color(0xFFB8860B)
        )
        NoteColorTag.MINT -> NoteTagPalette(
            containerColor = if (isDark) Color(0xFF133326) else Color(0xFFD4F5E4),
            swatchColor = if (isDark) Color(0xFF4EC28B) else Color(0xFF1E7E52)
        )
        NoteColorTag.SKY -> NoteTagPalette(
            containerColor = if (isDark) Color(0xFF142B42) else Color(0xFFD9ECFF),
            swatchColor = if (isDark) Color(0xFF5AA9FA) else Color(0xFF1D6EC2)
        )
        NoteColorTag.CORAL -> NoteTagPalette(
            containerColor = if (isDark) Color(0xFF3E1C24) else Color(0xFFFFDCE2),
            swatchColor = if (isDark) Color(0xFFF07A92) else Color(0xFFC23B58)
        )
        NoteColorTag.LAVENDER -> NoteTagPalette(
            containerColor = if (isDark) Color(0xFF2B2142) else Color(0xFFECE2FF),
            swatchColor = if (isDark) Color(0xFFB394F4) else Color(0xFF6A48B8)
        )
    }
}
