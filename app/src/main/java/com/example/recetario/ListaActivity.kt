package com.example.recetario

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.auth.FirebaseAuth

class ListaActivity : AppCompatActivity() {

    lateinit var rvRecetas: RecyclerView

    val recetas = listOf(
        Receta(
            "Pastel de choclo", "Plato de fondo", "Intermedia", 90,
            "• 1 kg de choclo\n• 500 g de carne molida\n• 2 cebollas\n• 3 huevos duros\n• 12 aceitunas\n• Hojas de albahaca",
            "1. Sofreír la cebolla con la carne molida para hacer el pino.\n2. Moler el choclo con la albahaca y cocinarlo hasta que espese.\n3. Poner el pino, los huevos y las aceitunas en una fuente.\n4. Cubrir con la pasta de choclo, espolvorear azúcar y hornear 30 minutos.",
            3
        ),
        Receta(
            "Charquicán", "Plato de fondo", "Fácil", 45,
            "• 4 papas\n• 300 g de zapallo\n• 300 g de carne\n• 1 cebolla\n• 1 taza de choclo y arvejas",
            "1. Dorar la carne y la cebolla picadas.\n2. Agregar las papas y el zapallo, cubrir con agua y cocinar 20 minutos.\n3. Incorporar el choclo y las arvejas.\n4. Moler dejando algunos trozos y servir con un huevo frito.",
            5
        ),
        Receta(
            "Sopaipillas", "Entrada", "Fácil", 40,
            "• 2 tazas de harina\n• 1 taza de zapallo cocido\n• 3 cucharadas de manteca\n• 1 cucharadita de polvos de hornear\n• Sal",
            "1. Moler el zapallo y mezclarlo con la manteca derretida.\n2. Agregar la harina, la sal y los polvos de hornear, y amasar.\n3. Uslerear, cortar en círculos y pinchar con un tenedor.\n4. Freír en aceite caliente hasta que estén doradas.",
            2
        ),
        Receta(
            "Leche asada", "Postre", "Fácil", 60,
            "• 1 litro de leche\n• 6 huevos\n• 1 taza de azúcar\n• Esencia de vainilla",
            "1. Hacer caramelo con un poco de azúcar en una budinera.\n2. Batir los huevos con el resto del azúcar y la vainilla.\n3. Agregar la leche y verter en la budinera.\n4. Hornear a baño maría unos 45 minutos.",
            1
        ),
        Receta(
            "Empanadas de pino", "Plato de fondo", "Difícil", 120,
            "• 1 kg de harina\n• 500 g de carne picada\n• 4 cebollas\n• 3 huevos duros\n• Aceitunas y pasas",
            "1. Preparar el pino con la carne y la cebolla, y dejarlo enfriar.\n2. Hacer la masa con harina, manteca, salmuera tibia y amasar.\n3. Rellenar cada disco con pino, huevo, aceituna y pasas.\n4. Cerrar, pintar con huevo y hornear 25 minutos.",
            0
        ),
        Receta(
            "Mote con huesillo", "Bebestible", "Fácil", 30,
            "• 12 huesillos\n• 1 taza de mote de trigo\n• 1 taza de chancaca o azúcar\n• 1 rama de canela",
            "1. Remojar los huesillos la noche anterior.\n2. Cocinarlos con la chancaca y la canela hasta que estén blandos.\n3. Cocer el mote aparte.\n4. Servir frío con mote y jugo en un vaso.",
            4
        )
    )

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
        rvRecetas.adapter = RecetaAdapter(recetas)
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
