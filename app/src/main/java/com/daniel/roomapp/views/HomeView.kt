package com.daniel.roomapp.views

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavController
import com.daniel.roomapp.components.CenterAppBar
import com.daniel.roomapp.shared.FloatButton
import com.daniel.roomapp.viewmodels.CronosViewModel
import androidx.compose.runtime.getValue
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.unit.dp
import com.daniel.roomapp.components.CronCard
import com.daniel.roomapp.components.FormatTimeText
import me.saket.swipe.SwipeAction
import me.saket.swipe.SwipeableActionsBox

/***
 * Project: Room App
 * Package: com.daniel.roomapp.views
 * Created by Kevin Daniel Flores Nataren
 * File created at 04/04/2025 - 08:55
 * All rights reserved 2025.
 **/

@Composable
fun HomeView(navController: NavController, cronosViewModel: CronosViewModel){
    Scaffold(
        topBar = {
            CenterAppBar(
                name = "Cronos App",
                containerColor = Color.Transparent,
            )
        },
        floatingActionButton = {
            FloatButton {
                navController.navigate("AddView")
            }
        }
    ) {
        ContentHomeView(it, navController, cronosViewModel)
    }
}

@Composable
fun ContentHomeView(
    paddingValues: PaddingValues,
    navController: NavController,
    cronosViewModel: CronosViewModel
){
    Column(
        modifier = Modifier
            .padding(paddingValues)
            .padding(horizontal = 5.dp)
            .fillMaxSize(),
    ) {
        val cronosList by cronosViewModel.cronosList.collectAsState()
        LazyColumn {
            items(cronosList) {
                val delete = SwipeAction(
                    icon = rememberVectorPainter(Icons.Default.Delete),
                    background = Color.Red,
                    onSwipe = { cronosViewModel.deleteCrono(it) },
                )
                SwipeableActionsBox(
                    endActions = listOf(delete),
                    swipeThreshold = 200.dp
                ) {
                    CronCard(
                        it.title,
                        it.crono
                    ) {
                        navController.navigate("EditView/${it.id}")
                    }
                }
            }
        }
    }
}