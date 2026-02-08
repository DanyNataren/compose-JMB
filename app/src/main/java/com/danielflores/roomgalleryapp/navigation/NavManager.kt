package com.danielflores.roomgalleryapp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.danielflores.roomgalleryapp.viewModels.ImageViewModel
import com.danielflores.roomgalleryapp.views.AddPhotoView
import com.danielflores.roomgalleryapp.views.HomeView

/***
 * Project: Room Gallery App
 * Package: com.danielflores.roomgalleryapp.navigation
 * Created by Kevin Daniel Flores Nataren
 * File created at 02/February/2026 at 13:01
 * All rights reserved 2026.
 **/

@Composable
fun NavManager(viewModel: ImageViewModel){
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "Home"){
        composable("Home") {
            HomeView(navController, viewModel)
        }
        composable("AddPhotoView") {
            AddPhotoView(navController, viewModel)
        }
    }
}