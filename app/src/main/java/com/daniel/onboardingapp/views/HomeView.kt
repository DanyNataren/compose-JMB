package com.daniel.onboardingapp.views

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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

/***
 * Project: OnBoarding App
 * Package: com.daniel.onboardingapp.views
 * Created by Kevin Daniel Flores Nataren
 * File created at 30/03/2025 - 18:10
 * All rights reserved 2025.
 **/

const val HOMEVIEW_ROUTE = "HomeView"

@Composable
fun HomeView(navController: NavController){
    Scaffold {
        ContentHomeView(it)
    }
}

@Composable
fun ContentHomeView(paddingValues: PaddingValues){
    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .padding(paddingValues)
            .fillMaxSize()
    ) {
        Text("Home", fontSize = 30.sp, fontWeight = FontWeight.Bold)
    }
}