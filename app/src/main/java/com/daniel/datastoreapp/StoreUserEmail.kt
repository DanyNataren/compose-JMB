package com.daniel.datastoreapp

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

/***
 * Project: DataStore app
 * Package: com.daniel.datastoreapp
 * Created by Kevin Daniel Flores Nataren
 * File created at 24/03/2025 - 13:10
 * All rights reserved 2025.
 **/
class StoreUserEmail(private val context: Context) {
    companion object {
        private val Context.dataStore: DataStore<Preferences> by preferencesDataStore("UserEmail")
        val USER_EMAIL = stringPreferencesKey("user_email")
    }

    val getEmail: Flow<String> = context.dataStore.data
        .map {
            it[USER_EMAIL] ?: ""
        }

    suspend fun saveEmail(email: String){
        context.dataStore.edit {
            it[USER_EMAIL] = email
        }
    }
}