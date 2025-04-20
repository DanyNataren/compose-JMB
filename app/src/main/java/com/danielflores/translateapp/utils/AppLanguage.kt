package com.danielflores.translateapp.utils

import android.annotation.SuppressLint
import java.util.Locale

/***
 * Project: Translate App
 * Package: com.danielflores.translateapp.utils
 * Created by Kevin Daniel Flores Nataren
 * File created at 04/abril/2025 at 10:46
 * All rights reserved 2025.
 **/
enum class AppLanguage {
    DEFAULT,
    SPANISH,
    ENGLISH;

    fun resolveLocale(systemLocale: Locale): Locale {
        return when (this) {
            DEFAULT -> systemLocale
            SPANISH -> Locale("es")
            ENGLISH -> Locale("en")
        }
    }
}
