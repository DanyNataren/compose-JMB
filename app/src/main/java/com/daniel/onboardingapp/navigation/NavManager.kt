package com.daniel.onboardingapp.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.daniel.onboardingapp.dataStores.StoreOnBoarding
import com.daniel.onboardingapp.onBoardingViews.MainOnBoarding
import com.daniel.onboardingapp.onBoardingViews.ONBOARDING_ROUTE
import com.daniel.onboardingapp.views.HOMEVIEW_ROUTE
import com.daniel.onboardingapp.views.HomeView
import com.daniel.onboardingapp.views.SPLASH_ROUTE
import com.daniel.onboardingapp.views.SplashScreen

/***
 * Project: OnBoarding App
 * Package: com.daniel.onboardingapp.navigation
 * Created by Kevin Daniel Flores Nataren
 * File created at 30/03/2025 - 18:12
 * All rights reserved 2025.
 **/

@Composable
fun NavManager(){
    val context = LocalContext.current
    val dataStore = StoreOnBoarding(context)
    val store = dataStore.getOnBoarding.collectAsState(false)
    val navController = rememberNavController()
    NavHost(navController, startDestination = SPLASH_ROUTE) {
        composable(ONBOARDING_ROUTE){
            MainOnBoarding(navController, dataStore)
        }
        composable(HOMEVIEW_ROUTE){
            HomeView(navController)
        }
        composable(SPLASH_ROUTE){
            SplashScreen(navController, store.value)
        }
    }
}