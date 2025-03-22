package com.daniel.navigation.presentation.views

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.daniel.navigation.presentation.components.CenterAppBar
import com.daniel.navigation.presentation.shared.ActionButton
import com.daniel.navigation.presentation.shared.MainButton
import com.daniel.navigation.presentation.shared.SpaceY

/***
 * Project: Navigation
 * Package: com.daniel.navigation.presentation.views
 * Created by Kevin Daniel Flores Nataren
 * File created at 21/03/2025 - 21:29
 * All rights reserved 2025.
 **/

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeView(navController: NavController) {
    val id = 124
    Scaffold(
        topBar = {
            CenterAppBar("Home View", Color.Blue, onNavigationClick = {
                navController.navigate("Detail/$id/?")
            })
        },
        floatingActionButton = {
            ActionButton(
                onClick = {
                    println("Button Clicked")
                },
                containerColor = Color.Blue,
                contentColor = Color.White,
                icon = Icons.Default.Add,
                contentDescription = "Add"
            )
        }
    ) {
        ContentHomeView(it, navController)
    }
}

@Composable
fun ContentHomeView(paddingValues: PaddingValues, navController: NavController) {
    val id = 123
    var optional by remember { mutableStateOf("") }
    Column(
        modifier = Modifier
            .padding(paddingValues)
            .fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Home View")
        SpaceY(5.dp)
        TextField(
            value = optional, onValueChange = { optional = it }, label = { Text("Optional") }
        )
        SpaceY(5.dp)
        MainButton(
            onClick = {
                navController.navigate("Detail/$id/?$optional")
            },
            containerColor = Color.Blue,
            contentColor = Color.White,
            buttonTitle = "Detail View",
        )
    }
}