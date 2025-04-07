package com.daniel.roomapp.repositories

import com.daniel.roomapp.models.Cronos
import com.daniel.roomapp.room.CronosDatabaseDao
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.conflate
import kotlinx.coroutines.flow.flowOn
import javax.inject.Inject

/***
 * Project: Room App
 * Package: com.daniel.roomapp.repositories
 * Created by Kevin Daniel Flores Nataren
 * File created at 03/04/2025 - 23:45
 * All rights reserved 2025.
 **/


class CronosRepository @Inject constructor(private val cronosDatabaseDao: CronosDatabaseDao) {
    // Get all cronos
    fun  getAllCronos(): Flow<List<Cronos>> = cronosDatabaseDao.getCronos()
        .flowOn(Dispatchers.IO)
        .conflate()

    // Get a single crono by id
    fun getCronoById(key: Long): Flow<Cronos> = cronosDatabaseDao.getCronosById(key)
        .flowOn(Dispatchers.IO)
        .conflate()

    // Insert a crono
    suspend fun insert(cronos: Cronos) = cronosDatabaseDao.insert(cronos)

    // Update a crono
    suspend fun update(cronos: Cronos) = cronosDatabaseDao.update(cronos)

    // Delete a crono
    suspend fun delete(cronos: Cronos) = cronosDatabaseDao.delete(cronos)
}