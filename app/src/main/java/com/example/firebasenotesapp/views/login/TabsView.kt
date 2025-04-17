package com.example.firebasenotesapp.views.login

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import com.example.firebasenotesapp.viewModels.LoginViewModel

/***
 * Project: FirebaseNotes app
 * Package: com.example.firebasenotesapp.views
 * Created by Kevin Daniel Flores Nataren
 * File created at 04/abril/2025 at 16:14
 * All rights reserved 2025.
 **/

@Composable
fun TabsView(
    navController: NavController,
    loginViewModel: LoginViewModel
) {
    Scaffold {
        ContentTabsView(it, navController, loginViewModel)
    }
}

@Composable
fun ContentTabsView(
    paddingValues: PaddingValues,
    navController: NavController,
    loginViewModel: LoginViewModel
) {
    var selectedTab by remember { mutableIntStateOf(0) }
    val tabs = listOf("Log In", "Register")
    Column(
        modifier = Modifier.padding(paddingValues)
    ) {
        TabRow(
            selectedTabIndex = selectedTab,
            contentColor = MaterialTheme.colorScheme.onSurface,
            containerColor = MaterialTheme.colorScheme.surface,
            indicator = {
                TabRowDefaults.SecondaryIndicator(
                    Modifier.tabIndicatorOffset(it[selectedTab]),
                )
            }
        ) {
            tabs.forEachIndexed { index, title ->
                Tab(
                    selected = selectedTab == index,
                    onClick = {
                        selectedTab = index
                    },
                    text = { Text(title) }
                )
            }
        }
        when (selectedTab) {
            0 -> LoginView(navController, loginViewModel)
            1 -> RegisterView(navController, loginViewModel)
        }
    }
}