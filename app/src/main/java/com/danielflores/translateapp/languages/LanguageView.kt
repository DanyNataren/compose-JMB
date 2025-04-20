package com.danielflores.translateapp.languages

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.res.stringResource
import com.danielflores.translateapp.R
import com.danielflores.translateapp.utils.AppLanguage

/***
 * Project: Translate App
 * Package: com.danielflores.translateapp.languages
 * Created by Kevin Daniel Flores Nataren
 * File created at 04/abril/2025 at 10:27
 * All rights reserved 2025.
 **/

@Composable
fun LanguageView(
    selectedLanguage: AppLanguage,
    onLanguageSelected: (AppLanguage) -> Unit
) {
    val items = listOf(
        stringResource(R.string.default_dropdown_language_option),
        stringResource(R.string.spanish_dropdown_language_option),
        stringResource(R.string.english_dropdown_language_option)
    )

    var expanded by remember { mutableStateOf(false) }

    val selectedIndex = when (selectedLanguage) {
        AppLanguage.DEFAULT -> 0
        AppLanguage.SPANISH -> 1
        AppLanguage.ENGLISH -> 2
    }

    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(items[selectedIndex])
            IconButton(onClick = { expanded = true }) {
                Icon(Icons.Default.ArrowDropDown, contentDescription = null)
            }
            DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                items.forEachIndexed { index, item ->
                    DropdownMenuItem(
                        text = { Text(item) },
                        onClick = {
                            expanded = false
                            onLanguageSelected(
                                when (index) {
                                    1 -> AppLanguage.SPANISH
                                    2 -> AppLanguage.ENGLISH
                                    else -> AppLanguage.DEFAULT
                                }
                            )
                        }
                    )
                }
            }
        }
    }
}

