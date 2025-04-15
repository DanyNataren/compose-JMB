package com.example.intentsapp.views

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import com.example.intentsapp.components.BottomNav
import com.example.intentsapp.navigation.NavManager
import com.example.intentsapp.navigation.Routes

/***
 * Project: Intents app
 * Package: com.example.intentsapp.views
 * Created by Kevin Daniel Flores Nataren
 * File created at 04/abril/2025 at 23:22
 * All rights reserved 2025.
 **/

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun HomeView(){
    val navController = rememberNavController()
    val navigationRoutes = listOf(
        Routes.PhoneView,
        Routes.SmsView,
        Routes.EmailView
    )
    Scaffold(
        modifier = Modifier
            .fillMaxSize(),
        bottomBar = { BottomNav(navController, navigationRoutes) }
    ) {
        NavManager(navController)
    }
}