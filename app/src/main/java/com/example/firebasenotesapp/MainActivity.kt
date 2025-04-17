package com.example.firebasenotesapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.firebasenotesapp.navigation.NavManager
import com.example.firebasenotesapp.ui.theme.FirebaseNotesAppTheme
import com.example.firebasenotesapp.viewModels.LoginViewModel
import com.example.firebasenotesapp.viewModels.NotesViewModel
import com.example.firebasenotesapp.views.login.TabsView

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val loginVM: LoginViewModel by viewModels()
        val notesVM: NotesViewModel by viewModels()
        enableEdgeToEdge()
        setContent {
            FirebaseNotesAppTheme {
                NavManager(loginVM, notesVM)
            }
        }
    }
}