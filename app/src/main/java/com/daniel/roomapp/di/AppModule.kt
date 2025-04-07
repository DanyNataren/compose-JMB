package com.daniel.roomapp.di

import android.content.Context
import androidx.room.Room
import com.daniel.roomapp.room.CronosDatabase
import com.daniel.roomapp.room.CronosDatabaseDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/***
 * Project: Room App
 * Package: com.daniel.roomapp.di
 * Created by Kevin Daniel Flores Nataren
 * File created at 03/04/2025 - 23:07
 * All rights reserved 2025.
 **/

@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    @Singleton
    @Provides
    fun providesCronosDao(cronoDatabase: CronosDatabase) : CronosDatabaseDao {
        return cronoDatabase.cronosDao()
    }

    @Singleton
    @Provides
    fun providesCronosDatabase(@ApplicationContext context: Context): CronosDatabase {
        return Room.databaseBuilder(
            context,
            CronosDatabase::class.java,
            "cronos_db"
        )
            .fallbackToDestructiveMigration()
            .build()
    }
}