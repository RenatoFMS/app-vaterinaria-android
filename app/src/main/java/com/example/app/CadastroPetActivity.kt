package com.example.app

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast

class CadastroPetActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cadastro_pet)

        val db = DBHelper(this)

        val edtDono = findViewById<EditText>(R.id.edtDono)
        val edtNomePet = findViewById<EditText>(R.id.edtNomePet)
        val edtEspecie = findViewById<EditText>(R.id.edtEspecie)
        val edtTelefone = findViewById<EditText>(R.id.edtTelefone)
        val btnSalvar = findViewById<Button>(R.id.btnSalvarPet)

        btnSalvar.setOnClickListener {
            val dono = edtDono.text.toString().trim()
            val pet = edtNomePet.text.toString().trim()
            val especie = edtEspecie.text.toString().trim()
            val fone = edtTelefone.text.toString().trim()

            if(dono.isEmpty() || pet.isEmpty() || especie.isEmpty() || fone.isEmpty()) {
                Toast.makeText(this, "Preencha todos os campos!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val resultado = db.addPet(dono, pet, especie, fone)
            if (resultado > -1) {
                Toast.makeText(this, "Pet cadastrado com sucesso!", Toast.LENGTH_SHORT).show()
                finish()
            } else {
                Toast.makeText(this, "Erro ao salvar no banco.", Toast.LENGTH_SHORT).show()
            }
        }
    }
}