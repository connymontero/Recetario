package com.example.recetario

import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.view.View
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.firebase.auth.FirebaseAuth

class MainActivity : AppCompatActivity() {

    lateinit var edtCorreo: EditText
    lateinit var edtClave: EditText
    lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        auth = FirebaseAuth.getInstance()
        if (auth.currentUser != null) {
            val intent = Intent(this, ListaActivity::class.java)
            startActivity(intent)
            finish()
            return
        }

        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        edtCorreo = findViewById(R.id.edtCorreo)
        edtClave = findViewById(R.id.edtClave)
    }

    fun ingresar(view: View) {
        val correo = edtCorreo.text.toString().trim()
        val clave = edtClave.text.toString()

        if (correo.isEmpty()) {
            edtCorreo.error = getString(R.string.error_correo_vacio)
            edtCorreo.requestFocus()
            return
        }
        if (!Patterns.EMAIL_ADDRESS.matcher(correo).matches()) {
            edtCorreo.error = getString(R.string.error_correo_invalido)
            edtCorreo.requestFocus()
            return
        }
        if (clave.length < 6) {
            edtClave.error = getString(R.string.error_clave_corta)
            edtClave.requestFocus()
            return
        }

        auth.signInWithEmailAndPassword(correo, clave)
            .addOnCompleteListener { tarea ->
                if (tarea.isSuccessful) {
                    Toast.makeText(this, getString(R.string.toast_bienvenida, correo), Toast.LENGTH_SHORT).show()
                    val intent = Intent(this, ListaActivity::class.java)
                    startActivity(intent)
                    finish()
                } else {
                    Toast.makeText(this, getString(R.string.toast_login_incorrecto), Toast.LENGTH_LONG).show()
                }
            }
    }

    fun irRegistro(view: View) {
        val intent = Intent(this, RegistroActivity::class.java)
        startActivity(intent)
    }
}
