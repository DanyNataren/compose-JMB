package com.danielflores.roomgalleryapp.views

import android.graphics.BitmapFactory
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Button
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.danielflores.roomgalleryapp.viewModels.ImageViewModel
import java.io.File

/***
 * Project: Room Gallery App
 * Package: com.danielflores.roomgalleryapp.views
 * Created by Kevin Daniel Flores Nataren
 * File created at 02/February/2026 at 12:59
 * All rights reserved 2026.
 **/

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeView(navController: NavController, viewModel: ImageViewModel){
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Room Gallery") }
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = {navController.navigate("AddPhotoView")}
            ) {
                Icon(Icons.Default.Add, contentDescription = "")
            }
        }
    ) {
        ContentHomeView(it, viewModel)
    }
}

@Composable
fun ContentHomeView(paddingValues: PaddingValues, viewModel: ImageViewModel){
    val images by viewModel.imageList.collectAsState()
    Column(
        modifier = Modifier.padding(paddingValues)
    ) {
        LazyRow() {
            items(images) {item ->
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
//                    Text(item.path)
                    PhotoView(item.path)
                    IconButton(onClick = {viewModel.deleteImage(item)}) {
                        Icon(Icons.Filled.Delete, contentDescription = "")
                    }
                }
            }
        }
    }
}

@Composable
fun PhotoView(imagePath: String){
    val bitmap = remember {
        val file = File(imagePath)
        BitmapFactory.decodeFile(file.absolutePath)
    }
    Image(
        bitmap = bitmap.asImageBitmap(), contentDescription = "",
        modifier = Modifier
            .fillMaxWidth(0.9f)
            .fillMaxHeight(0.7f)
            .padding(15.dp)
            .shadow(10.dp, shape = RoundedCornerShape(1.dp))
            .clip(RoundedCornerShape(16.dp)),
        contentScale = ContentScale.Fit
    )
}