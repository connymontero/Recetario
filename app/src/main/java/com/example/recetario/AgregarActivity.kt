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
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class AgregarActivity : AppCompatActivity() {

    lateinit var edtNombreReceta: EditText
    lateinit var spnCategoria: Spinner
    lateinit var spnDificultad: Spinner
    lateinit var edtTiempo: EditText
    lateinit var edtIngredientes: EditText
    lateinit var edtPreparacion: EditText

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
        spnDificultad = findViewById(R.id.spnDificultad)
        edtTiempo = findViewById(R.id.edtTiempo)
        edtIngredientes = findViewById(R.id.edtIngredientes)
        edtPreparacion = findViewById(R.id.edtPreparacion)
    }

    fun guardarReceta(view: View) {
        val nombre = edtNombreReceta.text.toString().trim()
        val categoria = spnCategoria.selectedItem.toString()
        val dificultad = spnDificultad.selectedItem.toString()
        val textoTiempo = edtTiempo.text.toString().trim()
        val ingredientes = edtIngredientes.text.toString().trim()
        val preparacion = edtPreparacion.text.toString().trim()

        if (nombre.isEmpty()) {
            edtNombreReceta.error = getString(R.string.error_campo_vacio)
            edtNombreReceta.requestFocus()
            return
        }

        if (textoTiempo.isEmpty()) {
            edtTiempo.error = getString(R.string.error_campo_vacio)
            edtTiempo.requestFocus()
            return
        }

        val minutos = textoTiempo.toIntOrNull()
        if (minutos == null || minutos <= 0) {
            edtTiempo.error = getString(R.string.error_numero_invalido)
            edtTiempo.requestFocus()
            return
        }

        if (ingredientes.isEmpty()) {
            edtIngredientes.error = getString(R.string.error_campo_vacio)
            edtIngredientes.requestFocus()
            return
        }

        if (preparacion.isEmpty()) {
            edtPreparacion.error = getString(R.string.error_campo_vacio)
            edtPreparacion.requestFocus()
            return
        }

        val uid = FirebaseAuth.getInstance().currentUser!!.uid
        val datos = hashMapOf(
            "nombre" to nombre,
            "categoria" to categoria,
            "dificultad" to dificultad,
            "minutos" to minutos,
            "ingredientes" to ingredientes,
            "preparacion" to preparacion,
            "vecesPreparada" to 0
        )

        val db = FirebaseFirestore.getInstance()
        db.collection("usuarios").document(uid).collection("recetas")
            .add(datos)
            .addOnCompleteListener(this) { tarea ->
                if (tarea.isSuccessful) {
                    Toast.makeText(this, getString(R.string.toast_receta_guardada, nombre), Toast.LENGTH_SHORT).show()
                    finish()
                } else {
                    Toast.makeText(this, getString(R.string.toast_error_guardar, tarea.exception?.message), Toast.LENGTH_LONG).show()
                }
            }
    }

    fun volver(view: View) {
        finish()
    }
}
