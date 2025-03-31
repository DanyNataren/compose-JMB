package com.daniel.onboardingapp.views

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.daniel.onboardingapp.onBoardingViews.LoaderData
import com.daniel.onboardingapp.R
import com.daniel.onboardingapp.dataStores.StoreOnBoarding
import com.daniel.onboardingapp.onBoardingViews.ONBOARDING_ROUTE
import kotlinx.coroutines.delay

/***
 * Project: OnBoarding App
 * Package: com.daniel.onboardingapp.views
 * Created by Kevin Daniel Flores Nataren
 * File created at 30/03/2025 - 20:19
 * All rights reserved 2025.
 **/

const val SPLASH_ROUTE = "SplashScreen"

@Composable
fun SplashScreen(navController: NavController, store: Boolean){
    Scaffold {
        ContentSplashScreen(it, navController, store)
    }
}

@Composable
fun ContentSplashScreen(paddingValues: PaddingValues, navController: NavController, store: Boolean){
    var screen by remember { mutableStateOf("") }
    screen = if (store) HOMEVIEW_ROUTE else ONBOARDING_ROUTE
    LaunchedEffect(key1 = true) {
        delay(2000)
        navController.navigate(screen) {
            popUpTo(0)
        }
    }
    Column(
        modifier = Modifier
            .padding(paddingValues)
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ){
        LoaderData(
            modifier = Modifier
                .size(200.dp)
                .fillMaxWidth()
                , R.raw.splash
        )
        Text("We are loading...", color = Color.Black)
    }
}