package com.daniel.navigation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.daniel.navigation.presentation.views.DetailView
import com.daniel.navigation.presentation.views.HomeView

/***
 * Project: Navigation
 * Package: com.daniel.navigation.navigation
 * Created by Kevin Daniel Flores Nataren
 * File created at 21/03/2025 - 21:24
 * All rights reserved 2025.
 **/

@Composable
fun NavManager(){
    val navController = rememberNavController()
    NavHost(
        navController = navController, startDestination = "Home"
    ){
        composable("Home"){
            HomeView(navController)
        }
        composable("Detail/{id}/?{optional}", arguments = listOf(
            navArgument ("id"){
                type = NavType.IntType
            },
            navArgument ("optional"){
                type = NavType.StringType
            },
        )) {
            val id = it.arguments?.getInt("id") ?: 0
            val optional = it.arguments?.getString("optional")
            DetailView(navController, id, optional)
        }
    }
}