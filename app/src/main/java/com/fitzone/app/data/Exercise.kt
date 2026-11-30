package com.fitzone.app.data

// Modèle : un exercice affiché dans les listes et dans l'écran de détails
data class Exercise(
    val id: Int,
    val name: String,
    val category: String,
    val level: String,
    val photo: Int,
    val sets: Int,
    val reps: String,
    val rest: String,
    val minutes: Int,
    val muscles: List<String>,
    val steps: List<String>
)
