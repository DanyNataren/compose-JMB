package com.daniel.onboardingapp.onBoardingViews

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.daniel.onboardingapp.dataStores.StoreOnBoarding
import com.daniel.onboardingapp.views.HOMEVIEW_ROUTE
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

/***
 * Project: OnBoarding App
 * Package: com.daniel.onboardingapp.onBoardingViews
 * Created by Kevin Daniel Flores Nataren
 * File created at 24/03/2025 - 16:38
 * All rights reserved 2025.
 **/

@Composable
fun FinishButton(currentPage: Int, navController: NavController, store: StoreOnBoarding) {
    Row(
        modifier = Modifier
            .padding(bottom = 20.dp)
            .fillMaxWidth(),
        horizontalArrangement = Arrangement.Center
    ) {
        if (currentPage == 2) {
            OutlinedButton(
                onClick = {
                    navController.navigate(HOMEVIEW_ROUTE){popUpTo(0)}
                    CoroutineScope(Dispatchers.IO).launch {
                        store.saveOnBoarding(true)
                    }
                },
            ) {
                Text(
                    text = "Start",
                    modifier = Modifier.padding(vertical = 8.dp, horizontal = 40.dp),
                    color = Color.Gray
                )

            }
        }
    }
}