package com.example.app

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.*

class AgendarConsultaActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_agendar_consulta)

        val db = DBHelper(this)
        val spinnerPets = findViewById<Spinner>(R.id.spinnerPets)
        val edtData = findViewById<EditText>(R.id.edtData)
        val edtHora = findViewById<EditText>(R.id.edtHora)
        val edtMotivo = findViewById<EditText>(R.id.edtMotivo)
        val btnAgendar = findViewById<Button>(R.id.btnConfirmarConsulta)

        val listaPets = db.getNomesDosPets()

        if (listaPets.isEmpty()) {
            Toast.makeText(this, "Nenhum pet cadastrado! Cadastre um pet primeiro.", Toast.LENGTH_LONG).show()
            finish()
            return
        }

        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, listaPets)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerPets.adapter = adapter

        btnAgendar.setOnClickListener {
            val petSelecionado = spinnerPets.selectedItem.toString()
            val data = edtData.text.toString().trim()
            val hora = edtHora.text.toString().trim()
            val motivo = edtMotivo.text.toString().trim()

            if (data.isEmpty() || hora.isEmpty() || motivo.isEmpty()) {
                Toast.makeText(this, "Preencha todas as informações!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val res = db.addConsulta(petSelecionado, data, hora, motivo)
            if (res > -1) {
                Toast.makeText(this, "Consulta marcada com sucesso!", Toast.LENGTH_SHORT).show()
                finish()
            } else {
                Toast.makeText(this, "Erro ao salvar agendamento.", Toast.LENGTH_SHORT).show()
            }
        }
    }
}