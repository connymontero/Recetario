package com.example.recetario

import android.os.Bundle
import android.util.Patterns
import android.view.View
import android.widget.CheckBox
import android.widget.EditText
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class RegistroActivity : AppCompatActivity() {

    lateinit var edtNombre: EditText
    lateinit var edtCorreo: EditText
    lateinit var edtClave: EditText
    lateinit var edtRepetirClave: EditText
    lateinit var rgNivel: RadioGroup
    lateinit var chkTerminos: CheckBox

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_registro)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        edtNombre = findViewById(R.id.edtNombreRegistro)
        edtCorreo = findViewById(R.id.edtCorreoRegistro)
        edtClave = findViewById(R.id.edtClaveRegistro)
        edtRepetirClave = findViewById(R.id.edtRepetirClaveRegistro)
        rgNivel = findViewById(R.id.rgNivelCocina)
        chkTerminos = findViewById(R.id.chkTerminosRegistro)
    }

    fun crearCuenta(view: View) {
        val nombre = edtNombre.text.toString().trim()
        val correo = edtCorreo.text.toString().trim()
        val clave = edtClave.text.toString()
        val repetirClave = edtRepetirClave.text.toString()

        if (nombre.isEmpty()) {
            edtNombre.error = getString(R.string.error_nombre_vacio)
            edtNombre.requestFocus()
            return
        }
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
        if (clave != repetirClave) {
            edtRepetirClave.error = getString(R.string.error_claves_distintas)
            edtRepetirClave.requestFocus()
            return
        }
        if (!chkTerminos.isChecked) {
            Toast.makeText(this, getString(R.string.toast_aceptar_terminos), Toast.LENGTH_SHORT).show()
            return
        }

        val rbElegido = findViewById<RadioButton>(rgNivel.checkedRadioButtonId)
        val nivel = rbElegido.text.toString()

        Toast.makeText(this, getString(R.string.toast_cuenta_creada, nombre, nivel), Toast.LENGTH_LONG).show()
        finish()
    }

    fun irLogin(view: View) {
        finish()
    }
}
