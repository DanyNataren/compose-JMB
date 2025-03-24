package com.daniel.datastoreapp

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

/***
 * Project: DataStore app
 * Package: com.daniel.datastoreapp
 * Created by Kevin Daniel Flores Nataren
 * File created at 24/03/2025 - 13:28
 * All rights reserved 2025.
 **/
class StoreDarkMode(private val context: Context) {
    companion object {
        private val Context.dataStore: DataStore<Preferences> by preferencesDataStore("DarkMode")
        val DARK_MODE = booleanPreferencesKey("dark_mode")
    }

    val getDarkMode: Flow<Boolean> = context.dataStore.data
        .map {
            it[DARK_MODE] == true
        }

    suspend fun saveDarkMode(darkMode: Boolean){
        context.dataStore.edit {
            it[DARK_MODE] = darkMode
        }
    }
}