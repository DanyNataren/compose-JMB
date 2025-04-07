package com.daniel.roomapp.room

import androidx.room.Database
import androidx.room.RoomDatabase
import com.daniel.roomapp.models.Cronos

/***
 * Project: Room App
 * Package: com.daniel.roomapp.room
 * Created by Kevin Daniel Flores Nataren
 * File created at 03/04/2025 - 22:56
 * All rights reserved 2025.
 **/

@Database(entities = [Cronos::class], version = 1, exportSchema = false)
abstract class CronosDatabase: RoomDatabase() {
    abstract fun cronosDao(): CronosDatabaseDao
}