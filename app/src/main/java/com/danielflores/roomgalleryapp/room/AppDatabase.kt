package com.danielflores.roomgalleryapp.room

import androidx.room.Database
import androidx.room.RoomDatabase
import com.danielflores.roomgalleryapp.model.ImageModel

/***
 * Project: Room Gallery App
 * Package: com.danielflores.roomgalleryapp.room
 * Created by Kevin Daniel Flores Nataren
 * File created at 02/February/2026 at 13:22
 * All rights reserved 2026.
 **/
@Database([ImageModel::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun imageDao(): ImageDao
}