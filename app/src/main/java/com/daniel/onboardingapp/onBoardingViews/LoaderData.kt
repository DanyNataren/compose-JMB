package com.daniel.onboardingapp.onBoardingViews

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import com.airbnb.lottie.compose.LottieAnimation
import com.airbnb.lottie.compose.LottieCompositionSpec
import com.airbnb.lottie.compose.LottieConstants
import com.airbnb.lottie.compose.rememberLottieComposition

/***
 * Project: OnBoarding App
 * Package: com.daniel.onboardingapp.views
 * Created by Kevin Daniel Flores Nataren
 * File created at 24/03/2025 - 14:30
 * All rights reserved 2025.
 **/

@Composable
fun LoaderData(modifier: Modifier, image: Int){
    val composition by rememberLottieComposition(LottieCompositionSpec.RawRes(image))
    LottieAnimation(
        composition = composition,
        iterations = LottieConstants.IterateForever,
        modifier = modifier
    )
}