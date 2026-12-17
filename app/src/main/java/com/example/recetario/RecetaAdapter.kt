package com.example.recetario

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class RecetaAdapter(private val recetas: List<Receta>) :
    RecyclerView.Adapter<RecetaAdapter.RecetaViewHolder>() {

    class RecetaViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val txtNombre: TextView = itemView.findViewById(R.id.txtNombreFila)
        val txtInfo: TextView = itemView.findViewById(R.id.txtInfoFila)
        val txtVeces: TextView = itemView.findViewById(R.id.txtVecesFila)
        val btnPreparada: Button = itemView.findViewById(R.id.btnPreparadaFila)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecetaViewHolder {
        val vista = LayoutInflater.from(parent.context).inflate(R.layout.item_receta, parent, false)
        return RecetaViewHolder(vista)
    }

    override fun onBindViewHolder(holder: RecetaViewHolder, position: Int) {
        val receta = recetas[position]
        val contexto = holder.itemView.context

        holder.txtNombre.text = receta.nombre
        holder.txtInfo.text = contexto.getString(R.string.fila_info_fmt, receta.minutos, receta.categoria)
        holder.txtVeces.text = contexto.getString(R.string.fila_veces_fmt, receta.vecesPreparada)

        holder.btnPreparada.setOnClickListener {
            receta.vecesPreparada = receta.vecesPreparada + 1
            holder.txtVeces.text = contexto.getString(R.string.fila_veces_fmt, receta.vecesPreparada)

            val uid = FirebaseAuth.getInstance().currentUser!!.uid
            val db = FirebaseFirestore.getInstance()
            db.collection("usuarios").document(uid).collection("recetas")
                .document(receta.id)
                .update("vecesPreparada", receta.vecesPreparada)
        }

        holder.itemView.setOnClickListener {
            val intent = Intent(contexto, DetalleActivity::class.java)
            intent.putExtra("id", receta.id)
            intent.putExtra("nombre", receta.nombre)
            intent.putExtra("categoria", receta.categoria)
            intent.putExtra("dificultad", receta.dificultad)
            intent.putExtra("minutos", receta.minutos)
            intent.putExtra("ingredientes", receta.ingredientes)
            intent.putExtra("preparacion", receta.preparacion)
            intent.putExtra("vecesPreparada", receta.vecesPreparada)
            contexto.startActivity(intent)
        }
    }

    override fun getItemCount(): Int {
        return recetas.size
    }
}
