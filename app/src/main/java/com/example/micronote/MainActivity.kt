package com.example.micronote

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.micronote.navigation.MicroNoteNavGraph
import com.example.micronote.viewmodel.MicroNoteViewModel
import com.example.micronote.ui.theme.MicroNoteTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MicroNoteTheme {
                val context = LocalContext.current
                val application = context.applicationContext as android.app.Application

                val viewModel: MicroNoteViewModel = viewModel(
                    factory = androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory
                        .getInstance(application)
                )

                MicroNoteNavGraph(
                    viewModel = viewModel
                )
            }
        }
    }
}
