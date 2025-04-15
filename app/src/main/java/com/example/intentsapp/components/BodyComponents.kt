package com.example.intentsapp.components

import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.intentsapp.navigation.Routes

/***
 * Project: Intents app
 * Package: com.example.intentsapp.components
 * Created by Kevin Daniel Flores Nataren
 * File created at 04/abril/2025 at 23:39
 * All rights reserved 2025.
 **/

@Composable
fun BottomNav(navHostController: NavHostController, routes: List<Routes>){
    BottomAppBar {
        NavigationBar(
            containerColor = MaterialTheme.colorScheme.surface
        ) {
            val currentRoute: String? = currentRoute(navHostController)
            routes.forEach{
                NavigationBarItem(
                    icon = {
                        Icon(
                            it.icon,
                            contentDescription = "",
                            tint = MaterialTheme.colorScheme.onSurface
                        )
                    },
                    label = { Text(it.title) },
                    selected = currentRoute == it.route,
                    onClick = {
                        navHostController.navigate(it.route)
                    },
                    alwaysShowLabel = false
                )
            }
        }
    }
}

@Composable
fun currentRoute(navHostController: NavHostController): String? {
    val current by  navHostController.currentBackStackEntryAsState()
    return current?.destination?.route
}