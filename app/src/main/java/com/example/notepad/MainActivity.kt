package com.example.notepad

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.notepad.presentation.add_edit_note.AddEditNoteScreen
import com.example.notepad.presentation.navigation.NoteMotionSpec
import com.example.notepad.presentation.notes.NotesScreen
import com.example.notepad.presentation.theme.NotepadTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        setContent {
            NotepadTheme {
                val navController = rememberNavController()
                NavHost(
                    navController = navController,
                    startDestination = "notes_screen",
                    enterTransition = { NoteMotionSpec.enterForward() },
                    exitTransition = { NoteMotionSpec.exitForward() },
                    popEnterTransition = { NoteMotionSpec.popEnterBackward() },
                    popExitTransition = { NoteMotionSpec.popExitBackward() }
                ) {
                    composable(route = "notes_screen") {
                        NotesScreen(
                            onNavigateToAddEdit = { noteId ->
                                navController.navigate("add_edit_note_screen?noteId=${noteId ?: -1}")
                            }
                        )
                    }
                    composable(
                        route = "add_edit_note_screen?noteId={noteId}",
                        arguments = listOf(
                            navArgument("noteId") {
                                type = NavType.IntType
                                defaultValue = -1
                            }
                        )
                    ) { backStackEntry ->
                        val noteId = backStackEntry.arguments?.getInt("noteId") ?: -1
                        AddEditNoteScreen(
                            isEditing = noteId != -1,
                            onNavigateBack = { navController.navigateUp() }
                        )
                    }
                }
            }
        }
    }
}
