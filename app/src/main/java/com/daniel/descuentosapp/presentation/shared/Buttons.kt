package com.daniel.descuentosapp.presentation.shared

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp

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
    containerColor: Color = MaterialTheme.colorScheme.primary,
    contentColor: Color = MaterialTheme.colorScheme.onPrimary,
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
fun MainOutlinedButton(
    onClick: () -> Unit,
    contentColor: Color = MaterialTheme.colorScheme.primary,
    borderColor: Color = Color.Black,
    buttonTitle: String,
    icon: ImageVector? = null,
) {
    OutlinedButton(
        onClick = onClick,
        colors = ButtonDefaults.buttonColors(
            containerColor = Color.Transparent,
            contentColor = contentColor,
        ),
        border = BorderStroke(0.5.dp, borderColor),
        modifier = Modifier.fillMaxWidth()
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