package com.example.firebasenotesapp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.firebasenotesapp.viewModels.LoginViewModel
import com.example.firebasenotesapp.viewModels.NotesViewModel
import com.example.firebasenotesapp.views.login.TabsView
import com.example.firebasenotesapp.views.notes.AddNoteView
import com.example.firebasenotesapp.views.notes.EditNoteView
import com.example.firebasenotesapp.views.notes.HomeView
import com.google.firebase.auth.FirebaseAuth

/***
 * Project: FirebaseNotes app
 * Package: com.example.firebasenotesapp.navigation
 * Created by Kevin Daniel Flores Nataren
 * File created at 04/abril/2025 at 16:12
 * All rights reserved 2025.
 **/

@Composable
fun NavManager(
    loginVM: LoginViewModel,
    notesVM: NotesViewModel
){
    val navController = rememberNavController()
    val initRoute = if (!FirebaseAuth.getInstance().currentUser?.email.isNullOrEmpty()) "HomeView"
                    else "LoginView"
    NavHost(navController, startDestination = initRoute) {
        composable("LoginView"){
            TabsView(navController, loginVM)
        }
        composable("HomeView") {
            HomeView(navController,notesVM)
        }
        composable("AddNoteView") {
            AddNoteView(navController, notesVM)
        }
        composable("EditNoteView/{id}", arguments = listOf(
            navArgument("id") { type = NavType.StringType }
        )) {
            val id = it.arguments?.getString("id") ?: ""
            EditNoteView(id, navController, notesVM)
        }
    }
}