package com.example.recetario

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ListaActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_lista)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    fun verDetalle(view: View) {
        val intent = Intent(this, DetalleActivity::class.java)
        when (view.id) {
            R.id.btnVer1 -> {
                intent.putExtra("nombre", "Pastel de choclo")
                intent.putExtra("categoria", "Plato de fondo")
                intent.putExtra("minutos", 90)
            }
            R.id.btnVer2 -> {
                intent.putExtra("nombre", "Charquicán")
                intent.putExtra("categoria", "Plato de fondo")
                intent.putExtra("minutos", 45)
            }
            R.id.btnVer3 -> {
                intent.putExtra("nombre", "Sopaipillas")
                intent.putExtra("categoria", "Entrada")
                intent.putExtra("minutos", 40)
            }
            R.id.btnVer4 -> {
                intent.putExtra("nombre", "Leche asada")
                intent.putExtra("categoria", "Postre")
                intent.putExtra("minutos", 60)
            }
        }
        startActivity(intent)
    }

    fun abrirAgregar(view: View) {
        val intent = Intent(this, AgregarActivity::class.java)
        startActivity(intent)
    }

    fun abrirIA(view: View) {
        val intent = Intent(this, IAActivity::class.java)
        startActivity(intent)
    }

    fun cerrarSesion(view: View) {
        val intent = Intent(this, MainActivity::class.java)
        startActivity(intent)
        finish()
    }
}
