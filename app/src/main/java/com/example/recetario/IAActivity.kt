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
import androidx.lifecycle.lifecycleScope
import com.google.firebase.Firebase
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.GenerativeBackend
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.launch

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

        val pedido = getString(R.string.ia_pedido_fmt, ingredientes, tipo)
        txtRespuesta.text = getString(R.string.ia_leyendo)
        leerRecetas(pedido)
    }

    fun leerRecetas(pedido: String) {
        val uid = FirebaseAuth.getInstance().currentUser!!.uid
        val db = FirebaseFirestore.getInstance()
        db.collection("usuarios").document(uid).collection("recetas")
            .get()
            .addOnCompleteListener(this) { tarea ->
                if (tarea.isSuccessful) {
                    var lista = ""
                    for (documento in tarea.result) {
                        val nombre = documento.getString("nombre") ?: ""
                        val categoria = documento.getString("categoria") ?: ""
                        val ingredientes = documento.getString("ingredientes") ?: ""
                        lista = lista + "- " + nombre + " (" + categoria + "): " + ingredientes.replace("\n", ", ") + "\n"
                    }
                    if (lista.isEmpty()) {
                        txtRespuesta.text = getString(R.string.ia_sin_recetas)
                    } else {
                        pedirSugerencia(pedido, lista)
                    }
                } else {
                    txtRespuesta.text = getString(R.string.ia_error, tarea.exception?.message)
                }
            }
    }

    fun pedirSugerencia(pedido: String, lista: String) {
        txtRespuesta.text = getString(R.string.ia_pensando)
        val modelo = Firebase.ai(backend = GenerativeBackend.googleAI())
            .generativeModel(getString(R.string.ia_modelo))
        val instruccion = getString(R.string.ia_instruccion, pedido, lista)
        lifecycleScope.launch {
            try {
                val respuesta = modelo.generateContent(instruccion)
                txtRespuesta.text = respuesta.text
            } catch (e: Exception) {
                txtRespuesta.text = getString(R.string.ia_error, e.message)
            }
        }
    }

    fun volver(view: View) {
        finish()
    }
}
