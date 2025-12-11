package com.robsoncaliban.primeiroprojeto.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [Viagem::class], version = 1)
abstract class AppDatabase : RoomDatabase() {

    abstract fun viagemDao(): ViagemDao

    companion object {
        @Volatile private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "combustivel.db"
                ).build().also { INSTANCE = it }
            }
        }
    }
}
