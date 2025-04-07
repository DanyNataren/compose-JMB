package com.daniel.roomapp.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.sp
import com.daniel.roomapp.shared.MainIconButton

/***
 * Project: Room App
 * Package: com.daniel.roomapp.components
 * Created by Kevin Daniel Flores Nataren
 * File created at 04/04/2025 - 08:59
 * All rights reserved 2025.
 **/

@Composable
fun TitleBar(
    name: String,
) {
    Text(name, fontSize = 25.sp, color = Color.Black)
}

@Composable
@OptIn(ExperimentalMaterial3Api::class)
fun CenterAppBar(
    name: String,
    containerColor: Color,
    onNavigationClick: (() -> Unit)? = null
){
    CenterAlignedTopAppBar(
        title = { TitleBar(name) },
        colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
            containerColor = containerColor
        ),
        navigationIcon = {
            if (onNavigationClick != null) {
                MainIconButton(
                    onClick = onNavigationClick,
                    icon = Icons.AutoMirrored.Filled.ArrowBack,
                    tint = Color.Black
                )
            }
        }
    )
}