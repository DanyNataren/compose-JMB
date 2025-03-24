package com.daniel.descuentosapp.viewModels

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.daniel.descuentosapp.model.CalculateState

/***
 * Project: DescuentosApp
 * Package: com.daniel.descuentosapp.viewModels
 * Created by Kevin Daniel Flores Nataren
 * File created at 23/03/2025 - 14:02
 * All rights reserved 2025.
 **/
class CalculateViewModel: ViewModel() {
    var state by mutableStateOf(CalculateState())
        private set

    fun onValue(attribute: String, value: String){
        state = state.copy(
            price = if(attribute == "price") value else state.price,
            discount = if(attribute == "discount") value else state.discount
        )
    }

    fun clearState(){
        state = CalculateState()
    }

    fun calculate(){
        if (state.price.isEmpty() || state.discount.isEmpty()) {
            changeShowAlert()
            return
        }
        state = state.copy(
            discountPrice = calculatePrice(
                state.price.toDouble(),
                state.discount.toDouble()
            ),
            totalPrice =  calculateDiscount(
                state.price.toDouble(),
                state.discount.toDouble()
            )
        )
    }

    private fun calculatePrice(price: Double, discount: Double): Double{
        val discount = calculateDiscount(price, discount)
        return kotlin.math.round((price - discount) * 100) / 100.0
    }

    private fun calculateDiscount(price: Double, discount: Double): Double {
        return kotlin.math.round(price * (1 - discount / 100) * 100) / 100.0
    }

    fun changeShowAlert(){
        state = state.copy(
            showAlert = !state.showAlert
        )
    }

}