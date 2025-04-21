package com.danielflores.translateapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import com.danielflores.translateapp.ui.theme.TranslateAppTheme
import com.danielflores.translateapp.viewmodels.TranslateViewModel
import com.danielflores.translateapp.views.TranslateView

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val translateViewModel: TranslateViewModel by viewModels()
        enableEdgeToEdge()
        setContent {
            TranslateAppTheme {
                TranslateView(translateViewModel)
            }
        }
    }
}