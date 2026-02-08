package com.danielflores.roomgalleryapp.model

import androidx.room.Entity
import androidx.room.PrimaryKey

/***
 * Project: Room Gallery App
 * Package: com.danielflores.roomgalleryapp.model
 * Created by Kevin Daniel Flores Nataren
 * File created at 02/February/2026 at 13:12
 * All rights reserved 2026.
 **/

@Entity("images")
data class ImageModel(
    @PrimaryKey(autoGenerate = true)
    val id : Long = 0,
    val path: String
)
