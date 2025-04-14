package com.example.gamesapp.views

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.navigation.NavController
import com.example.gamesapp.components.CardGame
import com.example.gamesapp.components.CenterAppBar
import com.example.gamesapp.utils.Constants
import com.example.gamesapp.viewmodels.GamesViewModel

/***
 * Project: Games App
 * Package: com.example.gamesapp.views
 * Created by Kevin Daniel Flores Nataren
 * File created at 04/abril/2025 at 16:41
 * All rights reserved 2025.
 **/

@Composable
fun HomeView(viewModel: GamesViewModel, navController: NavController) {
    Scaffold(
        topBar = {
            CenterAppBar(
                name = "Games App",
                containerColor = MaterialTheme.colorScheme.surface,
                onActionButtonClick = {
                    navController.navigate(Constants.SEARCH_VIEW)
                }
            )
        }
    ) {
        ContentHomeView(viewModel, it, navController)
    }
}

@Composable
fun ContentHomeView(
    viewModel: GamesViewModel,
    paddingValues: PaddingValues,
    navController: NavController
) {
    val games by viewModel.games.collectAsState()
    val isLoading by viewModel.isGamesLoading.collectAsState()
    if (!isLoading){
        LazyColumn (
            modifier = Modifier.padding(paddingValues)
        ) {
            items(games){
                CardGame(it) {
                    navController.navigate(Constants.DETAILS_VIEW + "/${it.id}")
                }
                Text(it.name, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurface)
            }
        }
    } else{
      Column(
          modifier = Modifier
              .padding(paddingValues)
              .fillMaxSize(),
          verticalArrangement = Arrangement.Center,
          horizontalAlignment = Alignment.CenterHorizontally
      ) {
          CircularProgressIndicator()
      }
    }
}