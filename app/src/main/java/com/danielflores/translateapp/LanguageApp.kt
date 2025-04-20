package com.danielflores.translateapp

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.danielflores.translateapp.languages.LanguageView
import com.danielflores.translateapp.utils.AppLanguage
import com.danielflores.translateapp.utils.LocalAppLocale
import com.danielflores.translateapp.utils.LocaleUtils
import com.danielflores.translateapp.utils.LocaleUtils.getDeviceSystemLocale

/***
 * Project: Translate App
 * Package: com.danielflores.translateapp
 * Created by Kevin Daniel Flores Nataren
 * File created at 04/abril/2025 at 10:52
 * All rights reserved 2025.
 **/

@Composable
fun LanguageApp() {
    val context = LocalContext.current
    var selectedLanguage by remember { mutableStateOf(AppLanguage.DEFAULT) }
    LaunchedEffect(Unit) {
        selectedLanguage = StoreLanguage.getSavedLanguage(context)
    }
    LaunchedEffect(selectedLanguage) {
        StoreLanguage.saveLanguage(context, selectedLanguage)
    }
    val systemLocale = getDeviceSystemLocale(context)
    val currentLocale = selectedLanguage.resolveLocale(systemLocale)
    val localizedContext = remember(currentLocale) {
        LocaleUtils.updateLocale(context, currentLocale)
    }
    CompositionLocalProvider(LocalAppLocale provides currentLocale) {
        MaterialTheme {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                LanguageView(
                    selectedLanguage = selectedLanguage,
                    onLanguageSelected = { selectedLanguage = it }
                )

                Spacer(modifier = Modifier.height(24.dp))

                val greeting = localizedContext.getString(R.string.greeting)
                Text(text = greeting, fontSize = 22.sp)
            }
        }
    }
}
