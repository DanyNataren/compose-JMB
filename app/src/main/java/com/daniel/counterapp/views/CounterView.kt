package com.daniel.counterapp.views

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.daniel.counterapp.viewModels.CounterViewModel

/***
 * Project: CounterApp
 * Package: com.daniel.counterapp.views
 * Created by Kevin Daniel Flores Nataren
 * File created at 22/03/2025 - 18:55
 * All rights reserved 2025.
 **/

@Composable
fun Counter(paddingValues: PaddingValues, viewModel: CounterViewModel) {
    val counter = viewModel.counter.value
    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues)
    ) {
        Text(text = "$counter", fontWeight = FontWeight.Bold, fontSize = 40.sp)
        FloatingActionButton(
            onClick = { viewModel.increment() },
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(15.dp)
        ) {
            Icon(imageVector = Icons.Default.Add, contentDescription = "Increment")
        }
    }
}