package com.daniel.navigation.presentation.views

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.daniel.navigation.presentation.components.CenterAppBar
import com.daniel.navigation.presentation.shared.MainButton
import com.daniel.navigation.presentation.shared.SpaceY

/***
 * Project: Navigation
 * Package: com.daniel.navigation.presentation.views
 * Created by Kevin Daniel Flores Nataren
 * File created at 21/03/2025 - 21:33
 * All rights reserved 2025.
 **/

@Composable
fun DetailView(navController: NavController, id: Int, optional: String?) {
    Scaffold(
        topBar = {
            CenterAppBar("Home View", Color.Magenta, onNavigationClick = {
                navController.navigate("Home")
            })
        }
    ) {
        ContentDetailView(it, navController, id, optional)
    }
}

@Composable
fun ContentDetailView(
    paddingValues: PaddingValues,
    navController: NavController,
    id: Int,
    optional: String?
) {
    Column(
        modifier = Modifier
            .padding(paddingValues)
            .fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Home View")
        Text("ID: $id", fontSize = 10.sp)
        SpaceY(5.dp)
        if (optional != null && optional.isNotEmpty()) {
            Text("Optional: $optional", fontSize = 10.sp)
            SpaceY(5.dp)
        }
        MainButton(
            onClick = {
                navController.navigate("Home")
            },
            containerColor = Color.Magenta,
            contentColor = Color.White,
            buttonTitle = "Home View",
        )
    }
}