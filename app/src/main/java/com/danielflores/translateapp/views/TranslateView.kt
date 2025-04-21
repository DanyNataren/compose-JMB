package com.danielflores.translateapp.views

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import com.danielflores.translateapp.components.DropdownLang
import com.danielflores.translateapp.viewmodels.TranslateViewModel

/***
 * Project: Translate App
 * Package: com.danielflores.translateapp.views
 * Created by Kevin Daniel Flores Nataren
 * File created at 04/abril/2025 at 13:23
 * All rights reserved 2025.
 **/

@Composable
fun TranslateView(
    translateViewModel: TranslateViewModel
) {
    Scaffold {
        ContentTranslateView(it, translateViewModel)
    }
}

@Composable
fun ContentTranslateView(paddingValues: PaddingValues, translateViewModel: TranslateViewModel) {
    val state = translateViewModel.state
    val context = LocalContext.current
    val languagesOptions = translateViewModel.languagesOptions
    val itemSelection = translateViewModel.itemSelection
    var indexSource by remember { mutableIntStateOf(0) }
    var indexTarget by remember { mutableIntStateOf(1) }
    var expandSource by remember { mutableStateOf(false) }
    var expandTarget by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) {
        translateViewModel.setSourceLang(languagesOptions[0])
        translateViewModel.setTargetLang(languagesOptions[1])
    }
    Column(
        modifier = Modifier
            .padding(paddingValues)
            .fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            DropdownLang(
                itemSelection = itemSelection,
                selectedIndex = indexSource,
                expand = expandSource,
                onClickExpanded = { expandSource = true },
                onclickDismiss = { expandSource = false }
            ) { index ->
                indexSource = index
                translateViewModel.setSourceLang(languagesOptions[index])
                expandSource = false
            }
            Icon(
                Icons.AutoMirrored.Filled.ArrowForward,
                "",
                modifier = Modifier.padding(start = 15.dp, end = 15.dp)
            )
            DropdownLang(
                itemSelection = itemSelection,
                selectedIndex = indexTarget,
                expand = expandTarget,
                onClickExpanded = { expandTarget = true },
                onclickDismiss = { expandTarget = false }
            ) {
                indexTarget = it
                translateViewModel.setTargetLang(languagesOptions[it])
                expandTarget = false
            }
        }
        Spacer(modifier = Modifier.height(15.dp))
        OutlinedTextField(
            state.textToTranslate,
            onValueChange = {
                translateViewModel.onValue(it)
            },
            label = { Text("Write...") },
            keyboardOptions = KeyboardOptions.Default.copy(
                imeAction = ImeAction.Done
            ),
            keyboardActions = KeyboardActions(
                onDone = {
                    translateViewModel.onTranslate(context)
                }
            ),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color.Transparent,
                unfocusedBorderColor = Color.Transparent
            ),
            modifier = Modifier.fillMaxWidth()
        )
        if (state.isDownloading){
            CircularProgressIndicator()
            Text("Downloading model...")
        }else {
            OutlinedTextField(
                value = state.textTranslated,
                onValueChange = {},
                label = { Text("Your translated text") },
                readOnly = true,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color.Transparent,
                    unfocusedBorderColor = Color.Transparent
                ),
                modifier = Modifier.fillMaxSize()
            )
        }
    }
}