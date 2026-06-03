package com.example.app

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.ListView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog

class ListaConsultasActivity : AppCompatActivity() {

    private lateinit var listView: ListView
    private lateinit var db: DBHelper
    private lateinit var listaConsultas: ArrayList<ConsultaModel>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_lista_consultas)

        listView = findViewById(R.id.listViewConsultas)
        db = DBHelper(this)

        carregarLista()

        // Permite clicar na consulta do histórico para Editar (Update) ou Excluir (Delete)
        listView.setOnItemClickListener { _, _, position, _ ->
            val consultaSelecionada = listaConsultas[position]

            val builder = AlertDialog.Builder(this)
            builder.setTitle("Gerenciar Consulta")
            builder.setMessage("Escolha a ação para a consulta de ${consultaSelecionada.petNome}:")

            builder.setPositiveButton("Editar") { _, _ ->
                val intent = Intent(this, EditarConsultaActivity::class.java)
                intent.putExtra("ID_CONSULTA", consultaSelecionada.id)
                intent.putExtra("DATA_CONSULTA", consultaSelecionada.data)
                intent.putExtra("HORA_CONSULTA", consultaSelecionada.hora)
                intent.putExtra("MOTIVO_CONSULTA", consultaSelecionada.motivo)
                startActivity(intent)
            }

            builder.setNegativeButton("Excluir") { _, _ ->
                db.deleteConsulta(consultaSelecionada.id)
                Toast.makeText(this, "Consulta removida do histórico!", Toast.LENGTH_SHORT).show()
                carregarLista()
            }

            builder.setNeutralButton("Cancelar", null)
            builder.show()
        }
    }

    override fun onResume() {
        super.onResume()
        carregarLista() // Atualiza a lista caso volte da tela de edição
    }

    private fun carregarLista() {
        listaConsultas = db.getConsultasObjetos()
        val exibicaoStrings = ArrayList<String>()

        for (item in listaConsultas) {
            exibicaoStrings.add("🐶 Pet: ${item.petNome}\n📅 Data: ${item.data} às ${item.hora}\n🩺 Motivo: ${item.motivo}")
        }

        val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, exibicaoStrings)
        listView.adapter = adapter
    }
}