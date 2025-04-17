package com.example.firebasenotesapp.models

/***
 * Project: FirebaseNotes app
 * Package: com.example.firebasenotesapp.models
 * Created by Kevin Daniel Flores Nataren
 * File created at 04/abril/2025 at 13:46
 * All rights reserved 2025.
 **/
data class NoteAddState(
    val title: String = "",
    val note: String = "",
    val date: String = "",
    val userEmail: String = "",
)
