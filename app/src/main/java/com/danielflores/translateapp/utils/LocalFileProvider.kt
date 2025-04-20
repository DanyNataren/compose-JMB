package com.danielflores.translateapp.utils

import androidx.compose.runtime.compositionLocalOf
import java.util.Locale

/***
 * Project: Translate App
 * Package: com.danielflores.translateapp.utils
 * Created by Kevin Daniel Flores Nataren
 * File created at 04/abril/2025 at 10:51
 * All rights reserved 2025.
 **/

val LocalAppLocale = compositionLocalOf { Locale.getDefault() }