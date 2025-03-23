package com.daniel.counterapp.viewModels

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel

/***
 * Project: CounterApp
 * Package: com.daniel.counterapp.viewModels
 * Created by Kevin Daniel Flores Nataren
 * File created at 22/03/2025 - 19:58
 * All rights reserved 2025.
 **/
class LoteriaViewModel: ViewModel() {
    private val _lotoNumbers = mutableStateOf(emptyList<Int>())
    val lotoNumbers: State<List<Int>> = _lotoNumbers

    fun generateNumbers() {
        val numbers = (1..60).shuffled().take(6).sorted()
        _lotoNumbers.value = numbers
    }
}