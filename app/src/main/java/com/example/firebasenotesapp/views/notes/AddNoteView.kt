package com.example.firebasenotesapp.views.notes

import android.widget.Toast
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Save
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.firebasenotesapp.viewModels.NotesViewModel

/***
 * Project: FirebaseNotes app
 * Package: com.example.firebasenotesapp.views.notes
 * Created by Kevin Daniel Flores Nataren
 * File created at 04/abril/2025 at 12:55
 * All rights reserved 2025.
 **/

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddNoteView(
    navController: NavController,
    notesViewModel: NotesViewModel
) {
    val context = LocalContext.current
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("New Note") },
                navigationIcon = {
                    IconButton(onClick = {
                        navController.popBackStack()
                    }) { Icon(Icons.AutoMirrored.Filled.ArrowBack, "") }
                },
                actions = {
                    IconButton(
                        onClick = {
                            notesViewModel.saveNewNote {
                                Toast.makeText(context, "Saved", Toast.LENGTH_SHORT).show()
                                navController.popBackStack()
                            }
                        }
                    ) { Icon(Icons.Default.Save, "") }
                }
            )
        }
    ) {
        ContentAddNoteView(it, notesViewModel)
    }
}

@Composable
fun ContentAddNoteView(
    paddingValues: PaddingValues,
    notesViewModel: NotesViewModel
) {
    Column(
        modifier = Modifier
            .padding(paddingValues)
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        OutlinedTextField(
            value = notesViewModel.title,
            onValueChange = { notesViewModel.setFields("title", it) },
            label = { Text("Title") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp)
        )
        OutlinedTextField(
            value = notesViewModel.note,
            onValueChange = { notesViewModel.setFields("note", it) },
            label = { Text("Title") },
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight()
                .padding(start = 20.dp, end = 20.dp, bottom = 10.dp)
        )
    }
}