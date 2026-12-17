package com.example.recetario

data class Receta(
    val id: String,
    val nombre: String,
    val categoria: String,
    val dificultad: String,
    val minutos: Int,
    val ingredientes: String,
    val preparacion: String,
    var vecesPreparada: Int
)
