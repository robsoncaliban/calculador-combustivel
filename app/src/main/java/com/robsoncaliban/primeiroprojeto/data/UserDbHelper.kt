package com.robsoncaliban.primeiroprojeto.data

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class UserDbHelper(context: Context) : SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL(SQL_CREATE_USER_TABLE)
        db.execSQL(SQL_CREATE_CALCULATION_TABLE)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL(SQL_DELETE_USER_TABLE)
        db.execSQL(SQL_DELETE_CALCULATION_TABLE)
        onCreate(db)
    }

    fun insertUser(name: String): Long {
        val db = writableDatabase
        val values = ContentValues().apply {
            put(UserEntry.COLUMN_NAME_TITLE, name)
        }
        return db.insert(UserEntry.TABLE_NAME, null, values)
    }

    fun getAllUsers(): List<String> {
        val db = readableDatabase
        val projection = arrayOf(UserEntry.COLUMN_NAME_TITLE)
        val cursor = db.query(
            UserEntry.TABLE_NAME,
            projection,
            null,
            null,
            null,
            null,
            null
        )
        val users = mutableListOf<String>()
        with(cursor) {
            while (moveToNext()) {
                val name = getString(getColumnIndexOrThrow(UserEntry.COLUMN_NAME_TITLE))
                users.add(name)
            }
        }
        cursor.close()
        return users
    }

    fun insertCalculation(userId: Long, distancia: Double, consumo: Double, valorGasolina: Double, litros: Double, custo: Double) {
        val db = writableDatabase
        val values = ContentValues().apply {
            put(CalculationEntry.COLUMN_NAME_USER_ID, userId)
            put(CalculationEntry.COLUMN_NAME_DISTANCIA, distancia)
            put(CalculationEntry.COLUMN_NAME_CONSUMO, consumo)
            put(CalculationEntry.COLUMN_NAME_VALOR_GASOLINA, valorGasolina)
            put(CalculationEntry.COLUMN_NAME_LITROS, litros)
            put(CalculationEntry.COLUMN_NAME_CUSTO, custo)
        }
        db.insert(CalculationEntry.TABLE_NAME, null, values)
    }

    fun getCalculationsForUser(userId: Long): List<String> {
        val db = readableDatabase
        val projection = arrayOf(
            CalculationEntry.COLUMN_NAME_DISTANCIA,
            CalculationEntry.COLUMN_NAME_CUSTO
        )
        val selection = "${CalculationEntry.COLUMN_NAME_USER_ID} = ?"
        val selectionArgs = arrayOf(userId.toString())
        val cursor = db.query(
            CalculationEntry.TABLE_NAME,
            projection,
            selection,
            selectionArgs,
            null,
            null,
            null
        )
        val calculations = mutableListOf<String>()
        with(cursor) {
            while (moveToNext()) {
                val distancia = getDouble(getColumnIndexOrThrow(CalculationEntry.COLUMN_NAME_DISTANCIA))
                val custo = getDouble(getColumnIndexOrThrow(CalculationEntry.COLUMN_NAME_CUSTO))
                calculations.add("Distância: $distancia km, Custo: R$%.2f".format(custo))
            }
        }
        cursor.close()
        return calculations
    }

    companion object {
        const val DATABASE_VERSION = 2
        const val DATABASE_NAME = "User.db"

        private const val SQL_CREATE_USER_TABLE =
            "CREATE TABLE ${UserEntry.TABLE_NAME} (" +
                    "${UserEntry.COLUMN_NAME_ID} INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "${UserEntry.COLUMN_NAME_TITLE} TEXT)"

        private const val SQL_DELETE_USER_TABLE = "DROP TABLE IF EXISTS ${UserEntry.TABLE_NAME}"

        private const val SQL_CREATE_CALCULATION_TABLE =
            "CREATE TABLE ${CalculationEntry.TABLE_NAME} (" +
                    "${CalculationEntry.COLUMN_NAME_ID} INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "${CalculationEntry.COLUMN_NAME_USER_ID} INTEGER," +
                    "${CalculationEntry.COLUMN_NAME_DISTANCIA} REAL," +
                    "${CalculationEntry.COLUMN_NAME_CONSUMO} REAL," +
                    "${CalculationEntry.COLUMN_NAME_VALOR_GASOLINA} REAL," +
                    "${CalculationEntry.COLUMN_NAME_LITROS} REAL," +
                    "${CalculationEntry.COLUMN_NAME_CUSTO} REAL)"

        private const val SQL_DELETE_CALCULATION_TABLE = "DROP TABLE IF EXISTS ${CalculationEntry.TABLE_NAME}"
    }

    object UserEntry {
        const val TABLE_NAME = "usuario"
        const val COLUMN_NAME_ID = "id"
        const val COLUMN_NAME_TITLE = "nome"
    }

    object CalculationEntry {
        const val TABLE_NAME = "calculos"
        const val COLUMN_NAME_ID = "id"
        const val COLUMN_NAME_USER_ID = "user_id"
        const val COLUMN_NAME_DISTANCIA = "distancia"
        const val COLUMN_NAME_CONSUMO = "consumo"
        const val COLUMN_NAME_VALOR_GASOLINA = "valor_gasolina"
        const val COLUMN_NAME_LITROS = "litros"
        const val COLUMN_NAME_CUSTO = "custo"
    }
}
