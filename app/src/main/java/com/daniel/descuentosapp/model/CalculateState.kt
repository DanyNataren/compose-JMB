package com.daniel.descuentosapp.model

/***
 * Project: DescuentosApp
 * Package: com.daniel.descuentosapp.model
 * Created by Kevin Daniel Flores Nataren
 * File created at 23/03/2025 - 20:53
 * All rights reserved 2025.
 **/
data class CalculateState(
    val price: String = "",
    val discount: String = "",
    val discountPrice: Double = 0.0,
    val totalPrice: Double = 0.0,
    val showAlert: Boolean = false
)
