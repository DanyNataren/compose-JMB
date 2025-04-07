package com.daniel.roomapp.states

/***
 * Project: Room App
 * Package: com.daniel.roomapp.states
 * Created by Kevin Daniel Flores Nataren
 * File created at 04/04/2025 - 10:17
 * All rights reserved 2025.
 **/
data class CronoState(
    val activeChronometer: Boolean = false,
    val showSaveButton: Boolean = false,
    val showTextField: Boolean = false,
    val title: String = "",
)
