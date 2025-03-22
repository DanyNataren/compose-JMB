package com.daniel.navigation.presentation.shared

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp

/***
 * Project: Navigation
 * Package: com.daniel.navigation.presentation.shared
 * Created by Kevin Daniel Flores Nataren
 * File created at 21/03/2025 - 22:16
 * All rights reserved 2025.
 **/

@Composable
fun Space(height: Dp, width: Dp) {
    Spacer(modifier = Modifier.height(height).width(width))
}

@Composable
fun SpaceY(height: Dp) {
    Spacer(modifier = Modifier.height(height))
}
@Composable
fun SpaceX(width: Dp) {
    Spacer(modifier = Modifier.width(width))
}