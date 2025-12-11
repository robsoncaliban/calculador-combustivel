package com.robsoncaliban.primeiroprojeto.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface ViagemDao {

    @Insert
    suspend fun salvar(viagem: Viagem)

    @Query("SELECT * FROM viagens ORDER BY data DESC")
    fun getAll(): Flow<List<Viagem>>
}