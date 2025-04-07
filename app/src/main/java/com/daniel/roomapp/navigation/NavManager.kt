package com.daniel.roomapp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.daniel.roomapp.viewmodels.ChronometerViewModel
import com.daniel.roomapp.viewmodels.CronosViewModel
import com.daniel.roomapp.views.AddView
import com.daniel.roomapp.views.EditView
import com.daniel.roomapp.views.HomeView

/***
 * Project: Room App
 * Package: com.daniel.roomapp.navigation
 * Created by Kevin Daniel Flores Nataren
 * File created at 04/04/2025 - 08:54
 * All rights reserved 2025.
 **/

@Composable
fun NavManager(cronoViewModel: ChronometerViewModel, cronosViewModel: CronosViewModel){
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "Home"){
        composable("Home"){
            HomeView(navController, cronosViewModel)
        }
        composable("AddView"){
            AddView(navController, cronoViewModel, cronosViewModel)
        }
        composable("EditView/{id}", arguments = listOf(
            navArgument("id"){type = NavType.LongType}
        )){
            val id = it.arguments?.getLong("id") ?: 0
            EditView(navController, id,  cronoViewModel, cronosViewModel)
        }
    }
}