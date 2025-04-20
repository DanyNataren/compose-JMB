package com.danielflores.translateapp

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.danielflores.translateapp.utils.AppLanguage
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map

/***
 * Project: Translate App
 * Package: com.danielflores.translateapp
 * Created by Kevin Daniel Flores Nataren
 * File created at 04/abril/2025 at 12:32
 * All rights reserved 2025.
 **/
object StoreLanguage {
    private const val LANGUAGE_KEY = "app_language"
    private val Context.dataStore: DataStore<Preferences> by preferencesDataStore("IndexLang")
    private val LANGUAGE = stringPreferencesKey(LANGUAGE_KEY)

    suspend fun getSavedLanguage(context: Context): AppLanguage {
        val preferences = context.dataStore.data.first()
        val langName = preferences[LANGUAGE] ?: AppLanguage.DEFAULT.name
        return AppLanguage.valueOf(langName)
    }

    suspend fun saveLanguage(context: Context, language: AppLanguage) {
        context.dataStore.edit { preferences ->
            preferences[LANGUAGE] = language.name
        }
    }
}