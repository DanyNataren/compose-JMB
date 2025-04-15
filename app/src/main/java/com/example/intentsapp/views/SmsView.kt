package com.example.intentsapp.views

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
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
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.net.toUri

/***
 * Project: Intents app
 * Package: com.example.intentsapp.views
 * Created by Kevin Daniel Flores Nataren
 * File created at 04/abril/2025 at 23:23
 * All rights reserved 2025.
 **/

@Composable
fun SmsView(){
    Scaffold {
        ContentSmsView(it)
    }
}

@Composable
fun ContentSmsView(paddingValues: PaddingValues){
    Column(
        modifier = Modifier
            .padding(paddingValues)
            .fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        var number by remember { mutableStateOf("") }
        var message by remember { mutableStateOf("") }
        val context = LocalContext.current
        Text("SmsView", fontSize = 40.sp, fontWeight = FontWeight.Bold)
        OutlinedTextField(
            value = number,
            onValueChange = {number = it},
            label = {Text("Number")},
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Phone
            ),
            modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp)
        )
        OutlinedTextField(
            value = message,
            onValueChange = {message = it},
            label = {Text("Message")},
            modifier = Modifier
                .fillMaxWidth()
                .height(300.dp)
                .padding(10.dp)
        )

        Button(
            onClick = {
                val intent = Intent(Intent.ACTION_SENDTO)
                intent.data = "smsto:$number".toUri()
                intent.putExtra("sms_body",message)
                context.startActivity(intent)
            }
        ) {
            Icon(Icons.AutoMirrored.Filled.Send, contentDescription = "")
        }
    }
}