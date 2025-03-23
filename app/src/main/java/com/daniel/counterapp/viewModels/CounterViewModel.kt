package com.daniel.counterapp.viewModels

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel

/***
 * Project: CounterApp
 * Package: com.daniel.counterapp.viewModels
 * Created by Kevin Daniel Flores Nataren
 * File created at 22/03/2025 - 19:01
 * All rights reserved 2025.
 **/
class CounterViewModel: ViewModel() {
    private val _counter  = mutableIntStateOf(0)
    val counter : State<Int> = _counter

    fun increment() {
        _counter.intValue++
    }

}