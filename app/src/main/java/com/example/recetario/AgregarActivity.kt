package com.example.recetario

import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.Spinner
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class AgregarActivity : AppCompatActivity() {

    lateinit var edtNombreReceta: EditText
    lateinit var spnCategoria: Spinner

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_agregar)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        edtNombreReceta = findViewById(R.id.edtNombreReceta)
        spnCategoria = findViewById(R.id.spnCategoria)
    }

    fun guardarReceta(view: View) {
        val nombre = edtNombreReceta.text.toString().trim()
        val categoria = spnCategoria.selectedItem.toString()

        if (nombre.isEmpty()) {
            edtNombreReceta.error = getString(R.string.error_campo_vacio)
            edtNombreReceta.requestFocus()
            return
        }

        Toast.makeText(this, getString(R.string.toast_receta_guardada, nombre, categoria), Toast.LENGTH_LONG).show()
    }

    fun volver(view: View) {
        finish()
    }
}
