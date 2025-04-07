package com.daniel.roomapp.models

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

/***
 * Project: Room App
 * Package: com.daniel.roomapp.models
 * Created by Kevin Daniel Flores Nataren
 * File created at 03/04/2025 - 22:33
 * All rights reserved 2025.
 **/

//Entities are the classes that represent the data in the database. Equals tables in SQL
// Attributes are the columns in the table

@Entity(tableName = "cronos")
data class Cronos(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0L,
    @ColumnInfo(name = "title")
    val title: String,
    @ColumnInfo(name = "crono")
    val crono: Long
)
