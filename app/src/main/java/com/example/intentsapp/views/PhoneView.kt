package com.example.intentsapp.views

import android.content.Intent
import android.net.Uri
import android.widget.Space
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBackIos
import androidx.compose.material.icons.automirrored.filled.Backspace
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.intentsapp.components.CircleNumber
import androidx.core.net.toUri

/***
 * Project: Intents app
 * Package: com.example.intentsapp.views
 * Created by Kevin Daniel Flores Nataren
 * File created at 04/abril/2025 at 23:22
 * All rights reserved 2025.
 **/

@Composable
fun PhoneView() {
    Scaffold {
        ContentHomeView(it)
    }
}

@Composable
fun ContentHomeView(paddingValues: PaddingValues) {
    Column(
        modifier = Modifier
            .padding(paddingValues)
            .fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("PhoneView", fontSize = 40.sp, fontWeight = FontWeight.Bold)
        val items = listOf("1", "2", "3", "4", "5", "6", "7", "8", "9", "*", "0", "#")
        var number by remember { mutableStateOf("") }
        val context = LocalContext.current

        Text(number, fontSize = 40.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(30.dp))
        LazyVerticalGrid(
            columns = GridCells.Fixed(3)
        ) {
            items(items) {
                CircleNumber(
                    it
                ) {
                    number += it
                }
            }
        }
        Row {
            if (number.isNotEmpty()) {
                Button(
                    onClick = {
                        val intent = Intent(Intent.ACTION_DIAL, "tel:$number".toUri())
                        context.startActivity(intent)
                    },
                ) {
                    Icon(
                        Icons.Default.Phone,
                        contentDescription = "",
                        modifier = Modifier.size(40.dp)
                    )
                }
                Spacer(modifier = Modifier.width(20.dp))
                Button(
                    onClick = {
                        number = number.dropLast(1)
                    }
                ) {
                    Icon(
                        Icons.AutoMirrored.Filled.Backspace,
                        contentDescription = "",
                        modifier = Modifier.size(40.dp)
                    )
                }
            }
        }
    }
}