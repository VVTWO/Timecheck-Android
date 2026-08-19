package com.example.timecheck.core.theme

import com.example.timecheck.core.extensions.colorFromHex

/**
 * Paleta de la aplicacion.
 * Espejo de Core/Theme/AppTheme.swift en iOS: mismos nombres y mismos hex,
 * para que ambas plataformas compartan una sola fuente de verdad visual.
 */
object AppTheme {
    val purplePrimary = colorFromHex("#7B1FA2")
    val purpleLight = colorFromHex("#9C4DCC")
    val purpleDark = colorFromHex("#4A148C")
    val purpleSurface = colorFromHex("#F3E5F5")
    val purpleBorder = colorFromHex("#E1BEE7")
    val orangePrimary = colorFromHex("#FF6B35")
    val orangeSurface = colorFromHex("#FFF3E0")
    val orangeBorder = colorFromHex("#FFB74D")
    val textPrimary = colorFromHex("#2D2D2D")
    val textSecondary = colorFromHex("#757575")
    val surfaceLight = colorFromHex("#FAFAFA")
    val dangerRed = colorFromHex("#E53E3E")

    /** Fondo general de las pantallas. Especifico de Android. */
    val background = colorFromHex("#F8F5FC")
}
