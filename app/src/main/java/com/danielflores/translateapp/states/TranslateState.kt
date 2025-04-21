package com.danielflores.translateapp.states

/***
 * Project: Translate App
 * Package: com.danielflores.translateapp.states
 * Created by Kevin Daniel Flores Nataren
 * File created at 04/abril/2025 at 13:26
 * All rights reserved 2025.
 **/
data class TranslateState(
    val textToTranslate: String = "",
    val textTranslated: String = "",
    val isDownloading: Boolean  = false,
    val sourceLang: String = "",
    val targetLang: String = ""
)
