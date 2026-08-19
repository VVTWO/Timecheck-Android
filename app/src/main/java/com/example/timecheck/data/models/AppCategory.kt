package com.example.timecheck.data.models

import androidx.compose.ui.graphics.Color

/**
 * Categoria mostrada en la pestana Reportes.
 * Espejo de Data/Models/Category.swift (allí se llama AppCategory para no
 * chocar con el tipo Category del sistema).
 */
data class AppCategory(
    val title: String,
    val icon: String,
    val color: Color,
    val tag: String,
    val description: String
)
