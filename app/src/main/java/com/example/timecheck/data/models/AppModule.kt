package com.example.timecheck.data.models

import androidx.compose.ui.graphics.Color
import com.example.timecheck.core.extensions.colorFromHex
import com.example.timecheck.core.theme.AppTheme

/**
 * Modulo de la app mostrado como tile en Home.
 * Espejo de Data/Models/AppModule.swift.
 */
data class AppModule(
    val id: Int,
    val title: String,
    val description: String,
    val icon: String,
    val color: Color
) {
    override fun equals(other: Any?): Boolean = other is AppModule && other.id == id
    override fun hashCode(): Int = id

    companion object {
        val all: List<AppModule> = listOf(
            AppModule(0, "Registro", "Check-in y check-out", "clockCheck", AppTheme.purplePrimary),
            AppModule(1, "Asistencia", "Calendario mensual", "calendarClock", AppTheme.purpleLight),
            AppModule(2, "Reportes", "Estadísticas y resúmenes", "chartBar", AppTheme.orangePrimary),
            AppModule(3, "Perfil", "Mi información", "person", AppTheme.purpleDark),
            AppModule(4, "Notificaciones", "Avisos y recordatorios", "bell", colorFromHex("#E53E3E")),
            AppModule(5, "Vacaciones", "Solicitar días libres", "beach", colorFromHex("#26C6DA")),
            AppModule(6, "Indicadores", "KPIs de asistencia", "trending", colorFromHex("#4CAF50")),
            AppModule(7, "Directorio", "Colaboradores", "people", AppTheme.purpleDark),
            AppModule(8, "Tareas", "Pendientes del día", "check", AppTheme.purplePrimary),
            AppModule(9, "Principios", "Valores corporativos", "lightbulb", colorFromHex("#FF9800")),
        )
    }
}
