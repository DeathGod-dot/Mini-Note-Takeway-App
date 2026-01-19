package com.example.micronote.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.micronote.screens.notelist.NotesListScreen
import com.example.micronote.screens.readnote.ReadNoteScreen
import com.example.micronote.screens.writenote.WriteNoteScreen
import com.example.micronote.viewmodel.MicroNoteViewModel

@Composable
fun MicroNoteNavGraph(
    viewModel: MicroNoteViewModel,
    modifier: Modifier = Modifier
){
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "notes_list",
        modifier = modifier
    ){
        composable("notes_list"){
            NotesListScreen(
                viewModel = viewModel,
                onAddNoteClick = {
                    navController.navigate("write_note")
                },
                onNoteClick = {noteId ->
                    navController.navigate("read_note/$noteId")
                }
            )
        }

        composable("write_note"){
            WriteNoteScreen(
                viewModel = viewModel,
                onSave = {
                    navController.popBackStack()
                }
            )
        }

        composable(
            "read_note/{noteId}",
            arguments = listOf(
                navArgument("noteId"){
                    type = NavType.LongType }
            )
        ){
            backStackEntry ->
            val noteId = backStackEntry.arguments?.getLong("noteId") ?: return@composable

            ReadNoteScreen(
                noteId = noteId,
                viewModel = viewModel,
                onBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}