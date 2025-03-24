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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.daniel.descuentosapp.presentation.components.CenterAppBar
import com.daniel.descuentosapp.presentation.components.MainTextField
import com.daniel.descuentosapp.presentation.components.TwoCards
import com.daniel.descuentosapp.presentation.shared.MainOutlinedButton
import com.daniel.descuentosapp.presentation.shared.Space
import com.daniel.descuentosapp.viewModels.CalculateViewModel

/***
 * Project: Descuentos App
 * Package: com.daniel.descuentosapp.presentation.views
 * Created by Kevin Daniel Flores Nataren
 * File created at 22/03/2025 - 10:18
 * All rights reserved 2025.
 **/

@Composable
fun HomeView(calculateViewModel: CalculateViewModel){
    Scaffold(
        topBar = {
            CenterAppBar(
                containerColor = MaterialTheme.colorScheme.primary,
                name = "Discounts App",
            )
        }
    ) {
        ContentHomeView(it, calculateViewModel)
    }
}

@Composable
fun ContentHomeView(paddingValues: PaddingValues, calculateViewModel: CalculateViewModel){
    Column(
        modifier = Modifier
            .padding(paddingValues)
            .padding(10.dp)
            .fillMaxSize()
            .padding(horizontal = 30.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        TwoCards(
            title1 = "Total",
            number1 = calculateViewModel.totalPrice,
            title2 = "Discount",
            number2 = calculateViewModel.discountPrice
        )
        Space(
            height = 10.dp
        )
        MainTextField(
            value = calculateViewModel.price,
            onValueChange = { calculateViewModel.onValueChange("price", it) },
            label = "Price",
            keyBoarOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number
            )
        )
        MainTextField(
            value = calculateViewModel.discount,
            onValueChange = { calculateViewModel.onValueChange("discount",it) },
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
                calculateViewModel.calculate()
            }
        )
        MainOutlinedButton(
            buttonTitle = "Clear",
            contentColor = MaterialTheme.colorScheme.error,
            onClick = {
                calculateViewModel.clearValues()
            }
        )
        if (calculateViewModel.showAlert){
            CustomAlert(
                title = "Error",
                message = "Please set a price and a discount",
                confirmText = "Ok",
                onConfirmClick = { calculateViewModel.hideAlert() },
            )
        }
    }
}

@Composable
fun CustomAlert(
    title: String,
    message: String,
    confirmText: String,
    onConfirmClick: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onConfirmClick,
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