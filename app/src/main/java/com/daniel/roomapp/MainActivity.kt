package com.daniel.roomapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import com.daniel.roomapp.navigation.NavManager
import com.daniel.roomapp.ui.theme.RoomAppTheme
import com.daniel.roomapp.viewmodels.ChronometerViewModel
import com.daniel.roomapp.viewmodels.CronosViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val cronoViewModel: ChronometerViewModel by viewModels()
        val cronosViewModel: CronosViewModel by viewModels()
        enableEdgeToEdge()
        setContent {
            RoomAppTheme {
                NavManager(cronoViewModel, cronosViewModel)
            }
        }
    }
}