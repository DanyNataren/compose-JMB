package com.example.intentsapp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import com.example.intentsapp.views.EmailView
import com.example.intentsapp.views.PhoneView
import com.example.intentsapp.views.SmsView

/***
 * Project: Intents app
 * Package: com.example.intentsapp.navigation
 * Created by Kevin Daniel Flores Nataren
 * File created at 04/abril/2025 at 23:31
 * All rights reserved 2025.
 **/

@Composable
fun NavManager(navHostController: NavHostController){
    NavHost(
        navHostController,
        startDestination = Routes.PhoneView.route
    ){
        composable(Routes.PhoneView.route){
            PhoneView()
        }
        composable(Routes.SmsView.route){
            SmsView()
        }
        composable(Routes.EmailView.route){
            EmailView()
        }
    }
}