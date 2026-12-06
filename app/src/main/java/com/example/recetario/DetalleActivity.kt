package com.example.recetario

import android.os.Bundle
import android.view.View
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class DetalleActivity : AppCompatActivity() {

    lateinit var txtTitulo: TextView
    lateinit var txtCategoria: TextView
    lateinit var txtTiempo: TextView
    lateinit var txtDificultad: TextView
    lateinit var txtVeces: TextView
    lateinit var txtIngredientes: TextView
    lateinit var txtPreparacion: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_detalle)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        txtTitulo = findViewById(R.id.txtTituloDetalle)
        txtCategoria = findViewById(R.id.txtCategoriaDetalle)
        txtTiempo = findViewById(R.id.txtTiempoDetalle)
        txtDificultad = findViewById(R.id.txtDificultadDetalle)
        txtVeces = findViewById(R.id.txtVecesDetalle)
        txtIngredientes = findViewById(R.id.txtIngredientesDetalle)
        txtPreparacion = findViewById(R.id.txtPreparacionDetalle)

        val nombre = intent.getStringExtra("nombre")
        val categoria = intent.getStringExtra("categoria")
        val dificultad = intent.getStringExtra("dificultad")
        val minutos = intent.getIntExtra("minutos", 0)
        val ingredientes = intent.getStringExtra("ingredientes")
        val preparacion = intent.getStringExtra("preparacion")
        val vecesPreparada = intent.getIntExtra("vecesPreparada", 0)

        txtTitulo.text = nombre
        txtCategoria.text = getString(R.string.detalle_categoria_fmt, categoria)
        txtTiempo.text = getString(R.string.detalle_tiempo_fmt, minutos)
        txtDificultad.text = getString(R.string.detalle_dificultad_fmt, dificultad)
        txtVeces.text = getString(R.string.fila_veces_fmt, vecesPreparada)
        txtIngredientes.text = ingredientes
        txtPreparacion.text = preparacion
    }

    fun editarReceta(view: View) {
        Toast.makeText(this, getString(R.string.toast_editar), Toast.LENGTH_SHORT).show()
    }

    fun eliminarReceta(view: View) {
        Toast.makeText(this, getString(R.string.toast_receta_eliminada), Toast.LENGTH_SHORT).show()
        finish()
    }
}
