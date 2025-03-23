package com.daniel.descuentosapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import com.daniel.descuentosapp.presentation.views.HomeView
import com.daniel.descuentosapp.ui.theme.DescuentosAppTheme
import com.daniel.descuentosapp.viewModels.CalculateViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val viewModel: CalculateViewModel by viewModels()
        enableEdgeToEdge()
        setContent {
            DescuentosAppTheme {
                HomeView(viewModel)
            }
        }
    }
}