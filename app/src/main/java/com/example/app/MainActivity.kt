package com.example.app

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        findViewById<Button>(R.id.btnMenuCadastrar).setOnClickListener {
            startActivity(Intent(this, CadastroPetActivity::class.java))
        }

        findViewById<Button>(R.id.btnMenuAgendar).setOnClickListener {
            startActivity(Intent(this, AgendarConsultaActivity::class.java))
        }

        findViewById<Button>(R.id.btnMenuVerConsultas).setOnClickListener {
            startActivity(Intent(this, ListaConsultasActivity::class.java))
        }
    }
}