package com.example.timecheck.core.extensions

import androidx.compose.ui.graphics.Color

/**
 * Crea un [Color] desde una cadena hexadecimal.
 * Equivalente de `Color(hex:)` en iOS (Core/Extensions/Color+Hex.swift).
 *
 * Acepta formatos de 6 digitos (RRGGBB) y 8 digitos (AARRGGBB), con o sin '#'.
 * Ante una entrada invalida devuelve negro opaco, igual que la version iOS.
 */
fun colorFromHex(hex: String): Color {
    val cleaned = hex.filter { it.isLetterOrDigit() }
    val value = cleaned.toULongOrNull(radix = 16) ?: return Color(0xFF000000)

    val a: ULong
    val r: ULong
    val g: ULong
    val b: ULong

    when (cleaned.length) {
        6 -> {
            a = 255uL
            r = (value shr 16) and 0xFFuL
            g = (value shr 8) and 0xFFuL
            b = value and 0xFFuL
        }
        8 -> {
            a = (value shr 24) and 0xFFuL
            r = (value shr 16) and 0xFFuL
            g = (value shr 8) and 0xFFuL
            b = value and 0xFFuL
        }
        else -> return Color(0xFF000000)
    }

    return Color(
        red = r.toFloat() / 255f,
        green = g.toFloat() / 255f,
        blue = b.toFloat() / 255f,
        alpha = a.toFloat() / 255f
    )
}
