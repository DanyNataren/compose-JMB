package com.danielflores.translateapp.utils

import android.annotation.SuppressLint
import android.content.Context
import android.os.Build
import java.util.Locale

/***
 * Project: Translate App
 * Package: com.danielflores.translateapp.utils
 * Created by Kevin Daniel Flores Nataren
 * File created at 04/abril/2025 at 10:49
 * All rights reserved 2025.
 **/
object LocaleUtils {
    fun updateLocale(context: Context, locale: Locale): Context{
        Locale.setDefault(locale)
        val config = context.resources.configuration
        config.setLocale(locale)
        return context.createConfigurationContext(config)
    }
    @SuppressLint("ObsoleteSdkInt")
    fun getDeviceSystemLocale(context: Context): Locale {
        val appContext = context.applicationContext
        val configuration = appContext.resources.configuration

        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
            configuration.locales.get(0)
        } else {
            @Suppress("DEPRECATION")
            configuration.locale
        }
    }
}