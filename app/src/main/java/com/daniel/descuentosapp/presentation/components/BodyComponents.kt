package com.daniel.descuentosapp.presentation.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/***
 * Project: Descuentos App
 * Package: com.daniel.descuentosapp.presentation.components
 * Created by Kevin Daniel Flores Nataren
 * File created at 22/03/2025 - 10:17
 * All rights reserved 2025.
 **/

@Composable
fun MainTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    keyBoarOptions: KeyboardOptions
){
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        keyboardOptions = keyBoarOptions,
        modifier = Modifier
            .fillMaxWidth()
    )
}