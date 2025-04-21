package com.danielflores.translateapp.viewmodels

import android.content.Context
import android.widget.Toast
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.danielflores.translateapp.states.TranslateState
import com.google.mlkit.common.model.DownloadConditions
import com.google.mlkit.nl.translate.TranslateLanguage
import com.google.mlkit.nl.translate.Translation
import com.google.mlkit.nl.translate.Translator
import com.google.mlkit.nl.translate.TranslatorOptions

/***
 * Project: Translate App
 * Package: com.danielflores.translateapp.viewmodels
 * Created by Kevin Daniel Flores Nataren
 * File created at 04/abril/2025 at 13:28
 * All rights reserved 2025.
 **/
class TranslateViewModel : ViewModel() {
    var state by mutableStateOf(TranslateState())
        private set

    fun onValue(value: String) {
        state = state.copy(
            textToTranslate = value
        )
    }

    fun setSourceLang(sourceLang: String){
        state = state.copy(sourceLang = sourceLang)
    }
    fun setTargetLang(targetLang: String){
        state = state.copy(targetLang = targetLang)
    }

    val languagesOptions = listOf(
        TranslateLanguage.SPANISH,
        TranslateLanguage.ENGLISH,
        TranslateLanguage.ITALIAN,
        TranslateLanguage.FRENCH,
    )

    val itemSelection = listOf(
        "Spanish",
        "English",
        "Italian",
        "French",
    )

    fun onTranslate(context: Context) {
        val options = TranslatorOptions
            .Builder()
            .setSourceLanguage(state.sourceLang)
            .setTargetLanguage(state.targetLang)
            .build()
        val languageTranslator = Translation
            .getClient(options)
        languageTranslator.translate(state.textToTranslate)
            .addOnSuccessListener { translateText ->
                state = state.copy(
                    textTranslated = translateText
                )
            }.addOnFailureListener {
                Toast
                    .makeText(
                        context,
                        "Downloading model",
                        Toast.LENGTH_SHORT
                    )
                    .show()
                downloadModel(languageTranslator, context)
            }
    }

    private fun downloadModel(languageTranslator: Translator, context: Context) {
        state = state.copy(
            isDownloading = true
        )
        val conditions = DownloadConditions
            .Builder()
            .requireWifi()
            .build()
        languageTranslator
            .downloadModelIfNeeded(conditions)
            .addOnSuccessListener {
                Toast
                    .makeText(
                        context,
                        "Model downloaded successfully",
                        Toast.LENGTH_SHORT
                    )
                    .show()
                    state = state.copy(isDownloading = false)
            }.addOnFailureListener {
                Toast
                    .makeText(
                        context,
                        "Model download failed",
                        Toast.LENGTH_SHORT
                    )
                    .show()
            }
    }
}