package com.daniel.descuentosapp.presentation.views

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableDoubleStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.daniel.descuentosapp.presentation.components.CenterAppBar
import com.daniel.descuentosapp.presentation.components.MainTextField
import com.daniel.descuentosapp.presentation.components.TwoCards
import com.daniel.descuentosapp.presentation.shared.MainOutlinedButton
import com.daniel.descuentosapp.presentation.shared.Space

/***
 * Project: Descuentos App
 * Package: com.daniel.descuentosapp.presentation.views
 * Created by Kevin Daniel Flores Nataren
 * File created at 22/03/2025 - 10:18
 * All rights reserved 2025.
 **/

@Composable
fun HomeView(){
    Scaffold(
        topBar = {
            CenterAppBar(
                containerColor = MaterialTheme.colorScheme.primary,
                name = "Discounts App",
            )
        }
    ) {
        ContentHomeView(it)
    }
}

@Composable
fun ContentHomeView(paddingValues: PaddingValues){
    Column(
        modifier = Modifier
            .padding(paddingValues)
            .padding(10.dp)
            .fillMaxSize()
            .padding(horizontal = 30.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        var price by remember { mutableStateOf("") }
        var discount by remember { mutableStateOf("") }
        var discountPrice by remember { mutableDoubleStateOf(0.0) }
        var totalDiscount by remember { mutableDoubleStateOf(0.0) }
        var showAlert by remember { mutableStateOf(false) }
        TwoCards(
            title1 = "Total",
            number1 = totalDiscount,
            title2 = "Discount",
            number2 = discountPrice
        )
        Space(
            height = 10.dp
        )
        MainTextField(
            value = price,
            onValueChange = { price = it },
            label = "Price",
            keyBoarOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number
            )
        )
        MainTextField(
            value = discount,
            onValueChange = { discount = it },
            label = "Discount",
            keyBoarOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number
            )
        )
        Space(
            height = 10.dp
        )
        MainOutlinedButton(
            buttonTitle = "Calculate",
            onClick = {
                if (price.isEmpty() || discount.isEmpty()) {
                    showAlert = true
                    return@MainOutlinedButton
                }
                discountPrice = calculatePrice(price.toDouble(), discount.toDouble())
                totalDiscount = calculateDiscount(price.toDouble(), discount.toDouble())
            }
        )
        MainOutlinedButton(
            buttonTitle = "Clear",
            contentColor = MaterialTheme.colorScheme.error,
            onClick = {
                discount=""
                price=""
                discountPrice=0.0
                totalDiscount=0.0
            }
        )
        if (showAlert){
            CustomAlert(
                title = "Error",
                message = "Please set a price and a discount",
                confirmText = "Ok",
                onConfirmClick = { showAlert = false },
                onDismissClick = { showAlert = false }
            )
        }
    }
}

@Composable
fun CustomAlert(
    title: String,
    message: String,
    confirmText: String,
    onConfirmClick: () -> Unit,
    onDismissClick: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismissClick,
        title = { Text(title) },
        text = { Text(message) },
        confirmButton = {
            Button(
                onClick = onConfirmClick
            ) {
                Text(confirmText)
            }
        }
    )
}

fun calculatePrice(price: Double, discount: Double): Double{
    val discount = calculateDiscount(price, discount)
    return kotlin.math.round((price - discount) * 100) / 100.0
}

fun calculateDiscount(price: Double, discount: Double): Double {
    return kotlin.math.round(price * (1 - discount / 100) * 100) / 100.0
}