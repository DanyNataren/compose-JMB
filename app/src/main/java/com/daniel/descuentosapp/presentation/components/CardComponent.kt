package com.daniel.descuentosapp.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.daniel.descuentosapp.presentation.shared.Space

/***
 * Project: Descuentos App
 * Package: com.daniel.descuentosapp.presentation.components
 * Created by Kevin Daniel Flores Nataren
 * File created at 22/03/2025 - 10:17
 * All rights reserved 2025.
 **/

@Composable
fun TwoCards(
    title1: String,
    number1: Double,
    title2: String,
    number2: Number
){
    Row(
        modifier = Modifier
            .fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceEvenly,
    ) {
        MainCard(
            title = title1,
            number = number1,
            modifier = Modifier
                .weight(1f)
        )
        Space(width = 10.dp)
        MainCard(
            title = title2,
            number = number2.toDouble(),
            modifier = Modifier.weight(1f)
        )
    }
}

@Composable
fun MainCard(title: String, number: Double, modifier: Modifier = Modifier){
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(
            contentColor = Color.LightGray,

        )
    ) {
        Column(
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .padding(16.dp)
        ) {
            Text(title, color = Color.Black, fontSize = 20.sp)
            Text("$$number", color = Color.Black, fontSize = 20.sp)
        }
    }
}