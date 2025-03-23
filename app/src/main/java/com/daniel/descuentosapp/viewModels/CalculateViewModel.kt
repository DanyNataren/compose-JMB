package com.daniel.descuentosapp.viewModels

import androidx.lifecycle.ViewModel

/***
 * Project: DescuentosApp
 * Package: com.daniel.descuentosapp.viewModels
 * Created by Kevin Daniel Flores Nataren
 * File created at 23/03/2025 - 14:02
 * All rights reserved 2025.
 **/
class CalculateViewModel: ViewModel() {

    fun calculate(price: String, discount: String): Pair<Double, Pair<Double, Boolean>>{
        var discountPrice = 0.0
        var totalDiscount = 0.0
        if (price.isEmpty() || discount.isEmpty()) {
            return Pair(discountPrice, Pair(totalDiscount, true))
        }
        discountPrice = calculatePrice(
            price.toDouble(),
            discount.toDouble()
        )
        totalDiscount = calculateDiscount(
            price.toDouble(),
            discount.toDouble()
        )
        return Pair(discountPrice, Pair(totalDiscount, false))
    }



    private fun calculatePrice(price: Double, discount: Double): Double{
        val discount = calculateDiscount(price, discount)
        return kotlin.math.round((price - discount) * 100) / 100.0
    }

    private fun calculateDiscount(price: Double, discount: Double): Double {
        return kotlin.math.round(price * (1 - discount / 100) * 100) / 100.0
    }
}