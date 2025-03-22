package com.daniel.holamundo.presentation.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/***
 * Project: HolaMundo
 * Package: com.daniel.holamundo.presentation.components
 * Created by Kevin Daniel Flores Nataren
 * File created at 21/03/2025 - 18:24
 * All rights reserved 2025.
 **/

@Composable
fun NormalButtonDisabled() {
    Button(
        onClick = {

        },
        enabled = false
    ) {
        Text("Normal Button disabled", fontSize = 17.sp)
    }
}

@Composable
fun NormalButton() {
    Button(
        onClick = {

        },
        colors = ButtonDefaults.buttonColors(
            containerColor = Color.Red
        )
    ) {
        Text("Normal Button", fontSize = 25.sp)
    }
}

@Composable
fun TextButtonExample() {
    TextButton(
        onClick = {

        }
    ) {
        Text("Text Button", fontSize = 25.sp)
    }
}

@Composable
fun OutlinedButtonExample() {
    OutlinedButton(
        onClick = {},
        border = BorderStroke(1.dp, Color.Blue)
    ) {
        Text("Outlined Button", fontSize = 25.sp)
    }
}

@Composable
fun IconButtonExample() {
    IconButton(
        onClick = {}
    ) {
        Icon(
            Icons.Filled.Home,
            contentDescription = "Home",
            tint = Color.Red,
            modifier = Modifier
                .size(40.dp)
        )
    }
}

@Composable
fun SwitchButtonExample() {
    var switched by remember { mutableStateOf(false) }
    Switch(
        checked = switched,
        onCheckedChange = {
            switched = it
        },
        colors = SwitchDefaults.colors(
            checkedThumbColor = Color.Red,
            checkedTrackColor = Color.Red.copy(alpha = 0.5f),
            uncheckedThumbColor = Color.Blue,
            uncheckedTrackColor = Color.Blue.copy(alpha = 0.5f)
        )
    )
}

@Composable
fun DarkMode(darkmode: MutableState<Boolean>){
    Button(
        onClick = {
            darkmode.value = !darkmode.value
        },
        colors = ButtonDefaults.buttonColors(
            containerColor = Color.Black
        )
    ) {
        Icon(
            Icons.Filled.Star,
            contentDescription = "Dark Mode",
        )
        Spacer(modifier = Modifier.width(5.dp))
        Text("Dark Mode", fontSize = 25.sp)
    }
}

@Composable
fun FloatingAction(){
    FloatingActionButton(
        onClick = {},
        containerColor = Color.Blue,
        contentColor = Color.White
    ) {
        Icon(
            Icons.Filled.Add,
            contentDescription = "Floating Action Button",
            modifier = Modifier
                .size(30.dp)
        )
    }
}