package com.daniel.descuentosapp.viewModels

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableDoubleStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

/***
 * Project: DescuentosApp
 * Package: com.daniel.descuentosapp.viewModels
 * Created by Kevin Daniel Flores Nataren
 * File created at 23/03/2025 - 14:02
 * All rights reserved 2025.
 **/
class CalculateViewModel: ViewModel() {

    var price by mutableStateOf("")
        private set

    var discount by mutableStateOf("")
        private set

    var discountPrice: Double by mutableDoubleStateOf(0.0)
        private set

    var totalPrice: Double by mutableDoubleStateOf(0.0)
        private set

    var showAlert: Boolean by mutableStateOf(false)
        private set

    fun onValueChange(attribute: String, value: String){
        when (attribute) {
            "price" -> price = value
            "discount" -> discount = value
        }
    }

    fun clearValues(){
        price = ""
        discount = ""
        discountPrice = 0.0
        totalPrice = 0.0
    }

    fun calculate(){
        if (price.isEmpty() || discount.isEmpty()) {
            showAlert = true
            return
        }
        discountPrice = calculatePrice(
            price.toDouble(),
            discount.toDouble()
        )
        totalPrice = calculateDiscount(
            price.toDouble(),
            discount.toDouble()
        )
    }

    private fun calculatePrice(price: Double, discount: Double): Double{
        val discount = calculateDiscount(price, discount)
        return kotlin.math.round((price - discount) * 100) / 100.0
    }

    private fun calculateDiscount(price: Double, discount: Double): Double {
        return kotlin.math.round(price * (1 - discount / 100) * 100) / 100.0
    }

    fun hideAlert(){
        showAlert = false
    }
}