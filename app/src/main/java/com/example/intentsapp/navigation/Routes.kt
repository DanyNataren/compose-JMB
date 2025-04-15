package com.example.intentsapp.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Sms
import androidx.compose.ui.graphics.vector.ImageVector

/***
 * Project: Intents app
 * Package: com.example.intentsapp.navigation
 * Created by Kevin Daniel Flores Nataren
 * File created at 04/abril/2025 at 23:25
 * All rights reserved 2025.
 **/
sealed class Routes (
    val icon: ImageVector,
    val title: String,
    val route: String,
){
    data object PhoneView: Routes(
        icon = Icons.Default.Phone,
        title = "Phone",
        route = "PhoneView"
    )

    data object SmsView: Routes(
        icon = Icons.Default.Sms,
        title = "SMS",
        route = "SmsView"
    )

    data object EmailView: Routes(
        icon = Icons.Default.Email,
        title = "Email",
        route = "EmailView"
    )


}