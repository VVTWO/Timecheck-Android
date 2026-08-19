package com.example.timecheck.shared.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Login
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.automirrored.filled.ShowChart
import androidx.compose.material.icons.automirrored.filled.TrendingUp
import androidx.compose.material.icons.filled.Apps
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.BeachAccess
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.CheckBox
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.People
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PieChart
import androidx.compose.material.icons.filled.QrCodeScanner
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.ui.graphics.vector.ImageVector

/**
 * Traduce las claves de icono que viajan en los modelos a vectores de Material.
 *
 * Los modelos guardan la clave como texto (igual que iOS guarda el nombre del
 * simbolo SF), asi la capa de datos no depende de tipos de UI. Centralizar el
 * mapeo aqui evita duplicar los `when` en cada pantalla.
 *
 * Los iconos direccionales usan la variante AutoMirrored para que se reflejen
 * correctamente en idiomas de derecha a izquierda.
 */
fun moduleIcon(key: String): ImageVector = when (key) {
    "clockCheck", "clock" -> Icons.Filled.Schedule
    "calendarClock", "calendar" -> Icons.Filled.CalendarMonth
    "chartBar", "chart" -> Icons.Filled.BarChart
    "chartLine" -> Icons.AutoMirrored.Filled.ShowChart
    "chartPie" -> Icons.Filled.PieChart
    "person" -> Icons.Filled.Person
    "people" -> Icons.Filled.People
    "bell" -> Icons.Filled.Notifications
    "beach" -> Icons.Filled.BeachAccess
    "trending" -> Icons.AutoMirrored.Filled.TrendingUp
    "check" -> Icons.Filled.CheckBox
    "lightbulb" -> Icons.Filled.Lightbulb
    "book" -> Icons.Filled.Book
    "qr" -> Icons.Filled.QrCodeScanner
    "login" -> Icons.AutoMirrored.Filled.Login
    "logout" -> Icons.AutoMirrored.Filled.Logout
    else -> Icons.Filled.Apps
}
