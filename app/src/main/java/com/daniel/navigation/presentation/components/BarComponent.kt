package com.daniel.navigation.presentation.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.sp
import com.daniel.navigation.presentation.shared.MainIconButton

/***
 * Project: Navigation
 * Package: com.daniel.navigation.presentation.components
 * Created by Kevin Daniel Flores Nataren
 * File created at 21/03/2025 - 21:25
 * All rights reserved 2025.
 **/

@Composable
fun TitleBar(
    name: String,
) {
    Text(name, fontSize = 25.sp, color = Color.White)
}

@Composable
@OptIn(ExperimentalMaterial3Api::class)
fun CenterAppBar(
    name: String,
    containerColor: Color,
    onNavigationClick: () -> Unit
){
    CenterAlignedTopAppBar(
        title = { TitleBar(name) },
        colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
            containerColor = containerColor
        ),
        navigationIcon = {
            MainIconButton(
                onClick = onNavigationClick,
                icon = Icons.AutoMirrored.Filled.ArrowBack,
                tint = Color.White
            )
        }
    )
}