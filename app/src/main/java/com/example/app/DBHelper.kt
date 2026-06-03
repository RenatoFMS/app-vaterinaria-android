package com.example.app

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

data class ConsultaModel(val id: Int, val petNome: String, val data: String, val hora: String, val motivo: String)

class DBHelper(context: Context) : SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    companion object {
        private const val DATABASE_NAME = "Veterinario.sqlite"
        private const val DATABASE_VERSION = 3

        const val TABELA_PETS = "Pets"
        const val PET_ID = "id"
        const val PET_DONO = "dono"
        const val PET_NOME = "nome_pet"
        const val PET_ESPECIE = "especie"
        const val PET_FONE = "telefone"

        const val TABELA_CONSULTAS = "Consultas"
        const val CON_ID = "id"
        const val CON_PET_NOME = "pet_nome"
        const val CON_DATA = "data_consulta"
        const val CON_HORA = "hora_consulta"
        const val CON_MOTIVO = "motivo"
    }

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL("CREATE TABLE $TABELA_PETS ($PET_ID INTEGER PRIMARY KEY AUTOINCREMENT, $PET_DONO TEXT, $PET_NOME TEXT, $PET_ESPECIE TEXT, $PET_FONE TEXT)")
        db.execSQL("CREATE TABLE $TABELA_CONSULTAS ($CON_ID INTEGER PRIMARY KEY AUTOINCREMENT, $CON_PET_NOME TEXT, $CON_DATA TEXT, $CON_HORA TEXT, $CON_MOTIVO TEXT)")
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS $TABELA_PETS")
        db.execSQL("DROP TABLE IF EXISTS $TABELA_CONSULTAS")
        onCreate(db)
    }

    fun addPet(dono: String, nomePet: String, especie: String, telefone: String): Long {
        val db = this.writableDatabase
        val values = ContentValues().apply {
            put(PET_DONO, dono)
            put(PET_NOME, nomePet)
            put(PET_ESPECIE, especie)
            put(PET_FONE, telefone)
        }
        val res = db.insert(TABELA_PETS, null, values)
        db.close()
        return res
    }

    fun addConsulta(petNome: String, data: String, hora: String, motivo: String): Long {
        val db = this.writableDatabase
        val values = ContentValues().apply {
            put(CON_PET_NOME, petNome)
            put(CON_DATA, data)
            put(CON_HORA, hora)
            put(CON_MOTIVO, motivo)
        }
        val res = db.insert(TABELA_CONSULTAS, null, values)
        db.close()
        return res
    }

    // Retorna o histórico estruturado de consultas
    fun getConsultasObjetos(): ArrayList<ConsultaModel> {
        val lista = ArrayList<ConsultaModel>()
        val db = this.readableDatabase
        val cursor = db.rawQuery("SELECT * FROM $TABELA_CONSULTAS ORDER BY $CON_ID DESC", null)

        if (cursor.moveToFirst()) {
            do {
                val id = cursor.getInt(cursor.getColumnIndexOrThrow(CON_ID))
                val pet = cursor.getString(cursor.getColumnIndexOrThrow(CON_PET_NOME))
                val data = cursor.getString(cursor.getColumnIndexOrThrow(CON_DATA))
                val hora = cursor.getString(cursor.getColumnIndexOrThrow(CON_HORA))
                val motivo = cursor.getString(cursor.getColumnIndexOrThrow(CON_MOTIVO))
                lista.add(ConsultaModel(id, pet, data, hora, motivo))
            } while (cursor.moveToNext())
        }
        cursor.close()
        db.close()
        return lista
    }

    fun updateConsulta(id: Int, data: String, hora: String, motivo: String): Int {
        val db = this.writableDatabase
        val values = ContentValues().apply {
            put(CON_DATA, data)
            put(CON_HORA, hora)
            put(CON_MOTIVO, motivo)
        }
        val res = db.update(TABELA_CONSULTAS, values, "$CON_ID = ?", arrayOf(id.toString()))
        db.close()
        return res
    }

    fun deleteConsulta(id: Int): Int {
        val db = this.writableDatabase
        val res = db.delete(TABELA_CONSULTAS, "$CON_ID = ?", arrayOf(id.toString()))
        db.close()
        return res
    }

    fun getNomesDosPets(): List<String> {
        val lista = ArrayList<String>()
        val db = this.readableDatabase
        val cursor = db.rawQuery("SELECT $PET_NOME FROM $TABELA_PETS ORDER BY $PET_NOME ASC", null)
        if (cursor.moveToFirst()) {
            do { lista.add(cursor.getString(0)) } while (cursor.moveToNext())
        }
        cursor.close()
        db.close()
        return lista
    }
}