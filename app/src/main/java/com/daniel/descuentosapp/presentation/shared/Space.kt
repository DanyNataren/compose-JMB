package com.daniel.descuentosapp.presentation.shared

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/***
 * Project: Navigation
 * Package: com.daniel.navigation.presentation.shared
 * Created by Kevin Daniel Flores Nataren
 * File created at 21/03/2025 - 22:16
 * All rights reserved 2025.
 **/

@Composable
fun Space(height: Dp = 0.dp, width: Dp = 0.dp) {
    Spacer(modifier = Modifier.height(height).width(width))
}