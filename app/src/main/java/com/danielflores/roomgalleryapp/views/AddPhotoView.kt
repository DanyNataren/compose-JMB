package com.danielflores.roomgalleryapp.views

/***
 * Project: Room Gallery App
 * Package: com.danielflores.roomgalleryapp.views
 * Created by Kevin Daniel Flores Nataren
 * File created at 02/February/2026 at 13:00
 * All rights reserved 2026.
 **/

import android.Manifest
import android.annotation.SuppressLint
import android.content.ContentValues
import android.content.Context
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Build
import android.os.Environment
import android.provider.MediaStore
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonColors
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.core.content.FileProvider
import androidx.navigation.NavController
import coil.compose.rememberAsyncImagePainter
import com.danielflores.roomgalleryapp.R
import com.danielflores.roomgalleryapp.model.ImageModel
import com.danielflores.roomgalleryapp.viewModels.ImageViewModel
import java.io.File
import java.io.FileOutputStream
import java.io.InputStream
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Objects

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddPhotoView(navigationController: NavController, viewModel: ImageViewModel) {
    val context = LocalContext.current

    var tempUri by rememberSaveable { mutableStateOf(Uri.EMPTY) }
    var image by rememberSaveable { mutableStateOf(Uri.EMPTY) }

    val cameraLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.TakePicture()
    ) { success ->
        if (success && tempUri != Uri.EMPTY) {
            // Si la cámara tuvo éxito, la foto ESTÁ en tempUri.
            // Actualizamos la variable 'image' para mostrarla.
            image = tempUri
        }
    }

    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        if (isGranted) {
            // Si nos dan permiso, creamos el archivo Y lanzamos la cámara
            val file = context.createImageFile()
            tempUri = FileProvider.getUriForFile(
                Objects.requireNonNull(context),
                context.packageName + ".provider", file
            )
            cameraLauncher.launch(tempUri)
        } else {
            Toast.makeText(context, "Permiso denegado", Toast.LENGTH_LONG).show()
        }
    }
    val saveImageInRoom = {
        try {
            val imagePath = context.saveImageToRoom(image) // Usamos 'image' que ahora es segura
            viewModel.insertImage(ImageModel(path = imagePath))
            Toast.makeText(context, "Foto guardada correctamente", Toast.LENGTH_SHORT).show()
            // Opcional: Limpiar la imagen después de guardar
            // image = Uri.EMPTY
        } catch (e: Exception) {
            Toast.makeText(context, "Error: ${e.message}", Toast.LENGTH_LONG).show()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Add Photo", color = Color.Black) },
                navigationIcon = {
                    IconButton(
                        onClick = { navigationController.popBackStack() },
                    ) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "", tint = Color.Black)
                    }
                })
        }
    ) {
        Column(
            modifier = Modifier
                .padding(it)
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                modifier = Modifier
                    .clickable {
                        val permissionCheck =
                            ContextCompat.checkSelfPermission(context, Manifest.permission.CAMERA)
                        if (permissionCheck == PackageManager.PERMISSION_GRANTED) {
                            val file = context.createImageFile()
                            tempUri = FileProvider.getUriForFile(
                                Objects.requireNonNull(context),
                                context.packageName + ".provider", file
                            )
                            cameraLauncher.launch(tempUri)
                        } else {
                            permissionLauncher.launch(Manifest.permission.CAMERA)
                        }
                    }
                    .padding(16.dp, 8.dp),
                painter = rememberAsyncImagePainter(
                    if (image != Uri.EMPTY) image else R.drawable.photo
                ),
                contentDescription = null
            )

            Button(onClick = {
                if (image != Uri.EMPTY) {
                    saveImageInRoom()
                    navigationController.popBackStack()
                } else {
                    Toast.makeText(context, "Primero toma una foto", Toast.LENGTH_SHORT).show()
                }
            }) {
                Text(text = "Guardar foto")
            }
            Spacer(modifier = Modifier.height(25.dp))
        }
    }
}

@SuppressLint("SimpleDateFormat")
fun Context.createImageFile(): File {
    val timeStamp = SimpleDateFormat("yyyyMMdd_HHmmss").format(Date())
    val imageFileName = "JPEG_" + timeStamp + "_"
    return File.createTempFile(
        imageFileName,
        ".jpg",
        externalCacheDir
    )
}

@SuppressLint("ObsoleteSdkInt")
fun saveImageToGallery(context: Context, tempUri: Uri) {
    try {
        val timestamp =
            SimpleDateFormat("yyyyMMdd_HHmmss", java.util.Locale.getDefault()).format(Date())
        val filename = "JPEG_$timestamp.jpg"
        val contentValues = ContentValues().apply {
            put(MediaStore.MediaColumns.DISPLAY_NAME, filename)
            put(MediaStore.MediaColumns.MIME_TYPE, "image/jpeg")
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                put(
                    MediaStore.MediaColumns.RELATIVE_PATH,
                    Environment.DIRECTORY_PICTURES + "/RoomGalleryApp"
                )
                put(
                    MediaStore.MediaColumns.IS_PENDING,
                    1
                ) // Marcamos como pendiente mientras escribimos
            }
        }
        val resolver = context.contentResolver
        val imageUri = resolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues)
        imageUri?.let { uri ->
            val inputStream: InputStream? = resolver.openInputStream(tempUri)
            val outputStream = resolver.openOutputStream(uri)
            inputStream?.use { input ->
                outputStream?.use { output ->
                    input.copyTo(output)
                }
            }
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                contentValues.clear()
                contentValues.put(MediaStore.MediaColumns.IS_PENDING, 0)
                resolver.update(uri, contentValues, null, null)
            }
            Toast.makeText(context, "Imagen guardada en Galería", Toast.LENGTH_SHORT).show()
        } ?: run {
            Toast.makeText(context, "Error al crear entrada en MediaStore", Toast.LENGTH_SHORT)
                .show()
        }

    } catch (e: Exception) {
        e.printStackTrace()
        Toast.makeText(context, "Error: ${e.message}", Toast.LENGTH_LONG).show()
    }
}

@SuppressLint("Recycle", "SimpleDateFormat")
fun Context.saveImageToRoom(imageUri: Uri): String {
    val timeStamp = SimpleDateFormat("yyyyMMdd_HHmmss").format(Date())
    val imageFileName = "JPEG_$timeStamp.jpg"

    val outputDir = getExternalFilesDir(Environment.DIRECTORY_PICTURES)

    if (outputDir?.exists() == false) {
        outputDir.mkdirs()
    }

    val outputFile = File(outputDir, imageFileName)

    val inputStream = contentResolver.openInputStream(imageUri)
    val outputStream = FileOutputStream(outputFile)

    inputStream?.use { input ->
        outputStream.use { output ->
            input.copyTo(output)
        }
    }

    return outputFile.absolutePath
}