package com.danielflores.roomgalleryapp.viewModels

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import androidx.room.Room
import com.danielflores.roomgalleryapp.model.ImageModel
import com.danielflores.roomgalleryapp.room.AppDatabase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.io.File

/***
 * Project: Room Gallery App
 * Package: com.danielflores.roomgalleryapp.viewModels
 * Created by Kevin Daniel Flores Nataren
 * File created at 02/February/2026 at 13:26
 * All rights reserved 2026.
 **/
class ImageViewModel(application: Application) : AndroidViewModel(application) {
    private val db = Room.databaseBuilder(
        application,
        AppDatabase::class.java,
        name = "images_database"
    ).build()

    private val _imageList = MutableStateFlow<List<ImageModel>>(emptyList())

    val imageList = _imageList.asStateFlow()

    init {
        viewModelScope.launch(Dispatchers.IO) {
            db.imageDao().getImages().collect { items -> _imageList.value = items }
        }
    }

    fun insertImage(item: ImageModel){
        viewModelScope.launch(Dispatchers.IO) {
            db.imageDao().insertImage(item)
        }
    }
    
    fun deleteImage(item: ImageModel){
        viewModelScope.launch(Dispatchers.IO) {
            deletePhoto(item.path)
            db.imageDao().deleteImage(item)
        }
    }

    private fun deletePhoto(path: String){
        val file = File(path)
        if (file.exists()){
            file.delete()
        }
    }
}