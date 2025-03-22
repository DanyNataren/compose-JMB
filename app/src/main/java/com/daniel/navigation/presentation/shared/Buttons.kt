package com.daniel.navigation.presentation.shared

import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector

/***
 * Project: Navigation
 * Package: com.daniel.navigation.presentation.shared
 * Created by Kevin Daniel Flores Nataren
 * File created at 21/03/2025 - 22:04
 * All rights reserved 2025.
 **/

@Composable
fun ActionButton(
    onClick: () -> Unit,
    containerColor: Color,
    contentColor: Color,
    icon: ImageVector,
    contentDescription: String
){
    FloatingActionButton(
        onClick = onClick,
        containerColor = containerColor,
        contentColor = contentColor
    ) {
        Icon(icon, contentDescription = contentDescription)
    }
}

@Composable
fun MainButton(
    onClick: () -> Unit,
    containerColor: Color,
    contentColor: Color,
    buttonTitle: String,
    icon: ImageVector? = null,
) {
    Button(
        onClick = onClick,
        colors = ButtonDefaults.buttonColors(
            containerColor = containerColor,
            contentColor = contentColor
        )
    ) {
        if (icon != null) {
            Icon(icon, contentDescription = buttonTitle)
        }
        Text(buttonTitle)
    }
}

@Composable
fun MainIconButton(
    onClick: () -> Unit,
    icon: ImageVector,
    tint: Color
){
    IconButton(
        onClick=onClick,
    ) {
        Icon(icon, contentDescription = "Icon Button", tint=tint)
    }
}