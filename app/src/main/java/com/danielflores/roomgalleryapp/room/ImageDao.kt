package com.danielflores.roomgalleryapp.room

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.danielflores.roomgalleryapp.model.ImageModel
import kotlinx.coroutines.flow.Flow

/***
 * Project: Room Gallery App
 * Package: com.danielflores.roomgalleryapp.room
 * Created by Kevin Daniel Flores Nataren
 * File created at 02/February/2026 at 13:14
 * All rights reserved 2026.
 **/
@Dao
interface ImageDao {
    @Query("SELECT * FROM images")
    fun getImages() : Flow<List<ImageModel>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertImage(item: ImageModel)

    @Delete
    suspend fun deleteImage(item: ImageModel)
}