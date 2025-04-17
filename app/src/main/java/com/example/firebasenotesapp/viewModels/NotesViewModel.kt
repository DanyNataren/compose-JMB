package com.example.firebasenotesapp.viewModels

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.firebasenotesapp.models.NoteAddState
import com.example.firebasenotesapp.models.NotesState
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.firestore
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

/***
 * Project: FirebaseNotes app
 * Package: com.example.firebasenotesapp.viewModels
 * Created by Kevin Daniel Flores Nataren
 * File created at 04/abril/2025 at 16:13
 * All rights reserved 2025.
 **/
class NotesViewModel : ViewModel() {
    private val auth: FirebaseAuth = Firebase.auth
    private val firestore: FirebaseFirestore = Firebase.firestore
    var notesData = MutableStateFlow<List<NotesState>>(emptyList())
        private set
    var title by mutableStateOf("")
    var note by mutableStateOf("")
    var state by mutableStateOf(NotesState())
        private set

    fun setStateFields(camp: String, value: String) {
        when (camp) {
            "title" -> state = state.copy(title = value)
            "note" -> state = state.copy(note = value)
        }
    }

    fun setFields(camp: String, value: String) {
        when (camp) {
            "title" -> title = value
            "note" -> note = value
        }
    }

    fun clearCamps() {
        title = ""
        note = ""
    }

    fun getNoteById(id: String) {
        firestore.collection("Notes")
            .document(id)
            .addSnapshotListener { query, _ ->
                if (query != null) {
                    val note = query.toObject(NotesState::class.java)?.copy(idDoc = query.id)
                    state = state.copy(
                        title = note?.title ?: "",
                        note = note?.note ?: "",
                        idDoc = note?.idDoc ?: ""
                    )
                }
            }
    }

    fun fetchNotes() {
        val email = auth.currentUser?.email.toString()
        firestore.collection("Notes")
            .whereEqualTo("userEmail", email)
            .addSnapshotListener { querySnapshot, error ->
                if (error != null) {
                    return@addSnapshotListener
                }
                val documents = mutableListOf<NotesState>()
                if (querySnapshot != null) {
                    for (document in querySnapshot) {
                        val myDoc =
                            document.toObject(NotesState::class.java).copy(idDoc = document.id)
                        documents.add(myDoc)
                    }
                }
                notesData.value = documents
            }
    }

    fun deleteNote(
        idNote: String,
        onSuccess: () -> Unit
    ){
        viewModelScope.launch {
            try {
                firestore.collection("Notes").document(idNote).delete()
                    .addOnSuccessListener {
                        onSuccess()
                    }
            }catch (e: Exception){
                Log.d("Error in jetpack compose", "Error while deleting: ${e.localizedMessage}")
            }
        }
    }

    fun editNote(
        onSuccess: () -> Unit
    ) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val editNote = hashMapOf(
                    "title" to state.title,
                    "note" to state.note,
                )
                firestore.collection("Notes").document(state.idDoc)
                    .update(editNote as Map<String, Any>).addOnSuccessListener {
                        onSuccess()
                    }
            } catch (e: Exception) {
                Log.d("Error in jetpack compose", "Error while updating: ${e.localizedMessage}")
            }
        }
    }

    fun saveNewNote(
        onSuccess: () -> Unit
    ) {
        val email = auth.currentUser?.email
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val newNote = NoteAddState(
                    title = title,
                    note = note,
                    date = formatDate(),
                    userEmail = email.toString()
                )
                firestore.collection("Notes").add(newNote).addOnSuccessListener {
                    onSuccess()
                    clearCamps()
                }
            } catch (e: Exception) {
                Log.d("Error in jetpack compose", "Error while saving: ${e.localizedMessage}")
            }
        }
    }

    private fun formatDate(): String {
        val currentDate: Date = Calendar.getInstance().time
        val res = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
        return res.format(currentDate)
    }

    fun signOut() {
        auth.signOut()
    }
}