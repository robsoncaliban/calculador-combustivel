package com.robsoncaliban.primeiroprojeto.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "viagens")
data class Viagem(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val nome: String,
    val distancia: Double,
    val consumo: Double,
    val valorGasolina: Double,
    val litros: Double,
    val custo: Double,
    val data: Long = System.currentTimeMillis()
)
