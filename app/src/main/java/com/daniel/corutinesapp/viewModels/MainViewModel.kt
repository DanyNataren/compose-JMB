package com.daniel.corutinesapp.viewModels

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

/***
 * Project: Corutines App
 * Package: com.daniel.corutinesapp.viewModels
 * Created by Kevin Daniel Flores Nataren
 * File created at 23/03/2025 - 23:22
 * All rights reserved 2025.
 **/
class MainViewModel: ViewModel() {
    var resultState by mutableStateOf("")
        private set

    var isLoading by mutableStateOf(false)
        private set

    fun fetchData(){
        viewModelScope.launch {
            try {
                callApi()
            }catch (e: Exception){
                println("Error: ${e.message}")
            }
        }
    }

    private suspend fun callApi(){
        if (isLoading)
            throw Exception("API Call in progress")
        isLoading = true
        resultState = withContext(Dispatchers.IO) {
            delay(5000)
            "API Response"
        }
        isLoading = false
    }
}