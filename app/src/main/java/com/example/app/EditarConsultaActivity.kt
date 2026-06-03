package com.example.app

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast

class EditarConsultaActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_editar_consulta)

        val db = DBHelper(this)

        val edtData = findViewById<EditText>(R.id.edtEditarData)
        val edtHora = findViewById<EditText>(R.id.edtEditarHora)
        val edtMotivo = findViewById<EditText>(R.id.edtEditarMotivo)
        val btnSalvar = findViewById<Button>(R.id.btnSalvarEdicao)

        val idConsulta = intent.getIntExtra("ID_CONSULTA", -1)
        edtData.setText(intent.getStringExtra("DATA_CONSULTA"))
        edtHora.setText(intent.getStringExtra("HORA_CONSULTA"))
        edtMotivo.setText(intent.getStringExtra("MOTIVO_CONSULTA"))

        btnSalvar.setOnClickListener {
            val novaData = edtData.text.toString().trim()
            val novaHora = edtHora.text.toString().trim()
            val novoMotivo = edtMotivo.text.toString().trim()

            if (novaData.isEmpty() || novaHora.isEmpty() || novoMotivo.isEmpty()) {
                Toast.makeText(this, "Todos os campos devem ser preenchidos!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val linhasAfetadas = db.updateConsulta(idConsulta, novaData, novaHora, novoMotivo)
            if (linhasAfetadas > 0) {
                Toast.makeText(this, "Registro atualizado com sucesso!", Toast.LENGTH_SHORT).show()
                finish()
            } else {
                Toast.makeText(this, "Erro ao atualizar registro.", Toast.LENGTH_SHORT).show()
            }
        }
    }
}