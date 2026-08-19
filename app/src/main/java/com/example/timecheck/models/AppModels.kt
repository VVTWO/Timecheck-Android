package com.example.timecheck.models

import androidx.compose.ui.graphics.Color
import com.example.timecheck.ui.theme.AppTheme

data class AppModule(
    val id: Int,
    val title: String,
    val description: String,
    val icon: String,
    val color: Color
) {
    companion object {
        val all = listOf(
            AppModule(0, "Registro", "Entrada y salida", "clock", AppTheme.purplePrimary),
            AppModule(1, "Herramientas", "Configuración y utilidades", "settings", AppTheme.purpleLight),
            AppModule(2, "Perfil", "Mi información", "person", AppTheme.purpleDark),
            AppModule(3, "Reportes", "Historial de asistencia", "chart", AppTheme.orangePrimary),
            AppModule(4, "Compensación", "Nómina y beneficios", "dollar", Color(0xFF4CAF50)),
            AppModule(5, "Mis talentos", "Desarrollo personal", "star", Color(0xFFFF9800)),
            AppModule(6, "Funciones", "Mis responsabilidades", "list", Color(0xFFE53E3E)),
            AppModule(7, "Tareas", "Pendientes del día", "check", AppTheme.purplePrimary),
            AppModule(8, "Formador", "Cursos y capacitación", "book", AppTheme.purpleLight),
            AppModule(9, "Reclutalia", "Proceso de selección", "personAdd", AppTheme.orangePrimary),
            AppModule(10, "Principios", "Valores corporativos", "lightbulb", Color(0xFFFF9800)),
            AppModule(11, "Indicadores", "KPIs y métricas", "trending", Color(0xFF4CAF50)),
            AppModule(12, "Vacaciones", "Solicitar días libres", "beach", Color(0xFF26C6DA)),
            AppModule(13, "Directorio", "Colaboradores", "people", AppTheme.purpleDark),
            AppModule(14, "Notificaciones", "Avisos y alertas", "bell", Color(0xFFE53E3E)),
        )
    }
}

data class QuickAccessItem(
    val title: String,
    val description: String,
    val icon: String,
    val backgroundColor: Color
)

data class TileItem(
    val title: String,
    val icon: String
)

data class NotificationItem(
    val id: Int,
    val icon: String,
    val title: String,
    val message: String,
    val time: String,
    val isUnread: Boolean
)

data class Category(
    val title: String,
    val icon: String,
    val color: Color,
    val tag: String,
    val description: String
)

data class Employee(
    val name: String,
    val position: String,
    val department: String,
    val isOnline: Boolean,
    val initial: String,
    val avatarColor: Color
)

data class AttendanceRecord(
    val type: AttendanceType,
    val entryTime: String,
    val exitTime: String
)

enum class AttendanceType(val color: Color, val label: String) {
    PRESENT(Color(0xFF4CAF50), "✅ Asistencia correcta"),
    LATE(Color(0xFFFF9800), "⚠️ Retardo"),
    ABSENT(Color(0xFFF44336), "❌ Falta")
}
