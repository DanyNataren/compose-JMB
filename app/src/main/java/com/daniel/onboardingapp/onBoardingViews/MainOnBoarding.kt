package com.daniel.onboardingapp.onBoardingViews

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavController
import com.daniel.onboardingapp.R
import com.daniel.onboardingapp.data.PageData
import com.daniel.onboardingapp.dataStores.StoreOnBoarding

/***
 * Project: OnBoarding App
 * Package: com.daniel.onboardingapp.onBoardingViews
 * Created by Kevin Daniel Flores Nataren
 * File created at 24/03/2025 - 18:44
 * All rights reserved 2025.
 **/

const val ONBOARDING_ROUTE = "OnBoarding"

@Composable
fun MainOnBoarding(navController: NavController, storeOnBoarding: StoreOnBoarding){
    Scaffold {
        ContentMainOnBoarding(it, navController, storeOnBoarding)
    }
}

@Composable
fun ContentMainOnBoarding(
    paddingValues: PaddingValues,
    navController: NavController,
    store: StoreOnBoarding
){
    val items = ArrayList<PageData>()
    items.add(PageData(
        title = "Welcome to OnBoarding App",
        desc = "Lorem ipsum dolor sit amet, consetetur sadipscing elitr, sed diam nonumy ei",
        image = R.raw.page1
    ))
    items.add(PageData(
        title = "Explore the app",
        desc = "Lorem ipsum dolor sit amet, consetetur sadipscing elitr, sed diam",
        image = R.raw.page2
    ))
    items.add(PageData(
        title = "Start your journey",
        desc = "Lorem ipsum dolor sit conseteur, amet sadipscing sed, elitr diam",
        image = R.raw.page3
    ))
    val pagerState = rememberPagerState (
        pageCount = { items.size },
        initialPage = 0,
    )
    OnBoardingPager(
        item=items,
        pagerState=pagerState,
        modifier = Modifier
            .padding(paddingValues).fillMaxSize().background(Color.White),
        navController,
        store
    )
}