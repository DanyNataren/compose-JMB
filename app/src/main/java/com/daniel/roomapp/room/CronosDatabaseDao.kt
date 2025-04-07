package com.daniel.roomapp.room

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.daniel.roomapp.models.Cronos
import kotlinx.coroutines.flow.Flow

/***
 * Project: Room App
 * Package: com.daniel.roomapp.room
 * Created by Kevin Daniel Flores Nataren
 * File created at 03/04/2025 - 22:38
 * All rights reserved 2025.
 **/
// Interface for the DAO (Data Access Object) that will be used to access the database
@Dao // Data Access Object
interface CronosDatabaseDao {
    // Crud operations
    @Query("SELECT * FROM cronos")
    fun getCronos(): Flow<List<Cronos>>

    @Query("SELECT * FROM cronos WHERE id = :key")
    fun getCronosById(key: Long): Flow<Cronos>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(cronos: Cronos)

    @Update(onConflict = OnConflictStrategy.REPLACE)
    suspend fun update(cronos: Cronos)

    @Delete
    suspend fun delete(crono: Cronos)
}