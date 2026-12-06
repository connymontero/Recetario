package com.example.recetario

import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.Spinner
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class IAActivity : AppCompatActivity() {

    lateinit var edtIngredientes: EditText
    lateinit var spnTipo: Spinner
    lateinit var txtRespuesta: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_iaactivity)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        edtIngredientes = findViewById(R.id.edtIngredientesIA)
        spnTipo = findViewById(R.id.spnTipoIA)
        txtRespuesta = findViewById(R.id.txtRespuestaIA)
    }

    fun sugerirReceta(view: View) {
        val ingredientes = edtIngredientes.text.toString().trim()
        val tipo = spnTipo.selectedItem.toString()

        if (ingredientes.isEmpty()) {
            edtIngredientes.error = getString(R.string.error_campo_vacio)
            edtIngredientes.requestFocus()
            return
        }

        val titulo = getString(R.string.respuesta_ia_titulo, tipo, ingredientes)
        txtRespuesta.text = titulo + "\n\n" + getString(R.string.respuesta_ia_ejemplo)
    }

    fun volver(view: View) {
        finish()
    }
}
