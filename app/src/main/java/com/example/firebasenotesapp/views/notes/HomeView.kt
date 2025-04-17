package com.example.firebasenotesapp.views.notes

import android.widget.Toast
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import com.example.firebasenotesapp.viewModels.NotesViewModel
import androidx.compose.runtime.getValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.firebasenotesapp.components.CardNote
import me.saket.swipe.SwipeAction
import me.saket.swipe.SwipeableActionsBox

/***
 * Project: FirebaseNotes app
 * Package: com.example.firebasenotesapp.views
 * Created by Kevin Daniel Flores Nataren
 * File created at 04/abril/2025 at 16:14
 * All rights reserved 2025.
 **/

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeView(
    navController: NavController,
    notesViewModel: NotesViewModel
){
    LaunchedEffect(Unit) {
        notesViewModel.fetchNotes()
    }
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("My notes") },
                actions = {
                    IconButton(onClick = {
                        navController.navigate("AddNoteView")
                    }) {
                        Icon(Icons.Default.AddCircle, "")
                    }
                    IconButton(onClick = {
                        notesViewModel.signOut()
                        navController.popBackStack()
                    }) {
                        Icon(Icons.AutoMirrored.Filled.ExitToApp, "")
                    }
                }
            )
        }
    ) {
        ContentHomeView(it, navController, notesViewModel)
    }
}

@Composable
fun ContentHomeView(
    paddingValues: PaddingValues,
    navController: NavController,
    notesViewModel: NotesViewModel
){
    val context = LocalContext.current
    Column(
        modifier = Modifier
            .padding(paddingValues)
    ) {
        val data by notesViewModel.notesData.collectAsState()
        LazyColumn {
            items(data) {
                val delete = SwipeAction(
                    icon = rememberVectorPainter(Icons.Default.Delete),
                    background = Color.Red,
                    onSwipe = { notesViewModel.deleteNote(it.idDoc) {
                        Toast.makeText(context, "Deleted", Toast.LENGTH_SHORT).show()
                    }}
                )
                SwipeableActionsBox(
                    endActions = listOf(delete),
                    swipeThreshold = 200.dp
                ) {
                    CardNote(
                        title = it.title,
                        date = it.date,
                        note = it.note
                    ) {
                        navController.navigate("EditNoteView/${it.idDoc}")
                    }
                }
            }
        }
    }
}