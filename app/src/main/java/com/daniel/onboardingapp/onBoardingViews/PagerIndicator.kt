package com.daniel.onboardingapp.onBoardingViews

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

/***
 * Project: OnBoarding App
 * Package: com.daniel.onboardingapp.onBoardingViews
 * Created by Kevin Daniel Flores Nataren
 * File created at 24/03/2025 - 16:49
 * All rights reserved 2025.
 **/

@Composable
fun PageIndicator(size: Int, currentPage: Int){
    Row(
        horizontalArrangement = Arrangement.SpaceBetween,
        modifier = Modifier
            .padding(top = 60.dp)
    ) {
        repeat(size){
            Indicator(it == currentPage)
        }
    }
}

@Composable
fun Indicator(isSelect: Boolean){
    Box(
        modifier = Modifier
            .padding(5.dp)
            .height(10.dp)
            .width(10.dp) // 10.dp to make a circle
            .clip(CircleShape)
            .background(if(isSelect) Color.Red else Color.Gray)
    )
}