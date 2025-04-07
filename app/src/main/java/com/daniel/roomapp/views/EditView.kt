package com.daniel.roomapp.views

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.daniel.roomapp.components.CenterAppBar
import com.daniel.roomapp.components.FormatTimeText
import com.daniel.roomapp.models.Cronos
import com.daniel.roomapp.shared.CircleButton
import com.daniel.roomapp.shared.MainTextField
import com.daniel.roomapp.viewmodels.ChronometerViewModel
import com.daniel.roomapp.viewmodels.CronosViewModel

/***
 * Project: Room App
 * Package: com.daniel.roomapp.views
 * Created by Kevin Daniel Flores Nataren
 * File created at 04/04/2025 - 08:56
 * All rights reserved 2025.
 **/

@Composable
fun EditView(
    navController: NavController,
    id: Long,
    cronoViewModel: ChronometerViewModel,
    cronosViewModel: CronosViewModel
) {
    Scaffold(
        topBar = {
            CenterAppBar(
                name = "Edit Crono",
                containerColor = Color.Transparent,
            ) {
                navController.popBackStack()
            }
        },
    ) {
        ContentEditView(id, it, navController, cronoViewModel, cronosViewModel)
    }
}

@Composable
fun ContentEditView(
    id: Long,
    paddingValues: PaddingValues, navController: NavController,
    cronoViewModel: ChronometerViewModel,
    cronosViewModel: CronosViewModel
) {
    val state = cronoViewModel.state
    LaunchedEffect(state.activeChronometer) {
        cronoViewModel.cronos()
    }
    LaunchedEffect(Unit) {
        cronoViewModel.getCronoById(id)
    }
    Column(
        modifier = Modifier
            .padding(paddingValues)
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        FormatTimeText(cronoViewModel.cronoTime)
        Row(
            horizontalArrangement = Arrangement.Center,
            modifier = Modifier
                .padding(vertical = 16.dp)
        ) {
            CircleButton(
                icon = Icons.Default.PlayArrow,
                isEnabled = !state.activeChronometer,
            ) {
                cronoViewModel.initTimer()
            }
            CircleButton(
                icon = Icons.Default.Pause,
                isEnabled = state.activeChronometer,
            ) {
                cronoViewModel.pauseTimer()
            }
        }
        MainTextField(
            value = state.title,
            onValueChange = { cronoViewModel.onValue(it) },
            label = "Title"
        )
        Button(
            onClick = {
                cronosViewModel.updateCrono(
                    Cronos(
                        id = id,
                        title = state.title,
                        crono = cronoViewModel.cronoTime
                    )
                )
                cronoViewModel.stopTimer()
                navController.popBackStack()
            }
        ) {
            Text("Update")
        }
        DisposableEffect(Unit) {
            onDispose { cronoViewModel.stopTimer() }
        }
    }
}