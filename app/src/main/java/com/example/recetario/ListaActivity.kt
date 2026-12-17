package com.example.recetario

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class ListaActivity : AppCompatActivity() {

    lateinit var rvRecetas: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_lista)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        rvRecetas = findViewById(R.id.rvRecetas)
        rvRecetas.layoutManager = LinearLayoutManager(this)
    }

    override fun onResume() {
        super.onResume()
        cargarRecetas()
    }

    fun cargarRecetas() {
        val uid = FirebaseAuth.getInstance().currentUser!!.uid
        val db = FirebaseFirestore.getInstance()
        db.collection("usuarios").document(uid).collection("recetas")
            .orderBy("nombre")
            .get()
            .addOnCompleteListener(this) { tarea ->
                if (tarea.isSuccessful) {
                    val recetas = mutableListOf<Receta>()
                    for (documento in tarea.result) {
                        val receta = Receta(
                            documento.id,
                            documento.getString("nombre") ?: "",
                            documento.getString("categoria") ?: "",
                            documento.getString("dificultad") ?: "",
                            (documento.getLong("minutos") ?: 0L).toInt(),
                            documento.getString("ingredientes") ?: "",
                            documento.getString("preparacion") ?: "",
                            (documento.getLong("vecesPreparada") ?: 0L).toInt()
                        )
                        recetas.add(receta)
                    }
                    rvRecetas.adapter = RecetaAdapter(recetas)
                } else {
                    Toast.makeText(this, getString(R.string.toast_error_leer, tarea.exception?.message), Toast.LENGTH_LONG).show()
                }
            }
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
        FirebaseAuth.getInstance().signOut()
        val intent = Intent(this, MainActivity::class.java)
        startActivity(intent)
        finish()
    }
}
