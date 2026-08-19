package com.example.timecheck.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.timecheck.models.NotificationItem
import com.example.timecheck.ui.theme.AppTheme

private val allNotifications = listOf(
    NotificationItem(0, "warning", "Recordatorio de Asistencia", "No olvides registrar tu entrada al llegar a la oficina", "08:00", true),
    NotificationItem(1, "alert", "Retardo Registrado", "Se registró un retardo de 15 minutos hoy", "08:15", true),
    NotificationItem(2, "check", "Asistencia Confirmada", "Tu asistencia del día ha sido confirmada correctamente", "17:00", false),
    NotificationItem(3, "warning", "Recordatorio de Salida", "Recuerda registrar tu salida antes de irte", "16:45", true),
    NotificationItem(4, "chart", "Reporte Mensual Listo", "Tu reporte de asistencia de diciembre está disponible", "Ayer", false),
    NotificationItem(5, "calendar", "Reunión Programada", "Reunión de equipo mañana a las 10:00 AM en sala B", "Ayer", false),
    NotificationItem(6, "person", "Evaluación Pendiente", "Tienes una evaluación de desempeño pendiente esta semana", "Lun", true),
    NotificationItem(7, "settings", "Horario Actualizado", "Se actualizó tu horario de trabajo para el próximo mes", "Lun", false),
    NotificationItem(8, "star", "Meta Cumplida", "¡Felicidades! Lograste 100% de asistencia este mes", "Dom", false),
    NotificationItem(9, "doc", "Política Actualizada", "Nueva política de trabajo remoto disponible en el portal", "Sáb", false),
)

private data class FilterItem(val title: String, val icon: ImageVector, val tag: String)

private val filters = listOf(
    FilterItem("Todas", Icons.Default.Notifications, "Todas"),
    FilterItem("Asistencia", Icons.Default.CheckCircle, "Asistencia"),
    FilterItem("Recordatorios", Icons.Default.Warning, "Recordatorios"),
    FilterItem("Sistema", Icons.Default.Settings, "Sistema"),
)

private fun notifTag(icon: String) = when (icon) {
    "check", "alert", "warning" -> "Asistencia"
    "calendar" -> "Recordatorios"
    else -> "Sistema"
}

@Composable
fun NotificationsScreen() {
    var selectedFilter by remember { mutableStateOf("Todas") }
    var readIds by remember { mutableStateOf(setOf<Int>()) }

    val filtered = if (selectedFilter == "Todas") allNotifications
    else allNotifications.filter { notifTag(it.icon) == selectedFilter }

    val unreadCount = allNotifications.count { it.isUnread && it.id !in readIds }

    val grouped = listOf(
        "Hoy" to filtered.filter { it.time in listOf("08:00", "08:15", "17:00", "16:45") },
        "Ayer" to filtered.filter { it.time == "Ayer" },
        "Esta semana" to filtered.filter { it.time in listOf("Lun", "Dom", "Sáb") }
    ).filter { it.second.isNotEmpty() }

    Column(
        modifier = Modifier.fillMaxSize().background(AppTheme.background)
    ) {
        // Header
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Brush.linearGradient(listOf(AppTheme.purpleDark, AppTheme.purplePrimary, AppTheme.purpleLight)))
        ) {
            Row(
                modifier = Modifier.padding(20.dp),
                verticalAlignment = Alignment.Top
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("Notificaciones", fontSize = 26.sp, fontWeight = FontWeight.Bold, color = Color.White)
                        if (unreadCount > 0) {
                            Spacer(Modifier.width(10.dp))
                            Box(
                                modifier = Modifier.size(22.dp).clip(CircleShape).background(Color.White),
                                contentAlignment = Alignment.Center
                            ) {
                                Text("$unreadCount", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = AppTheme.purplePrimary)
                            }
                        }
                    }
                    Text("Mantente al día con las novedades", fontSize = 13.sp, color = Color.White.copy(alpha = 0.75f))
                }
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    IconButton(
                        onClick = { readIds = allNotifications.map { it.id }.toSet() },
                        modifier = Modifier.size(44.dp).clip(CircleShape).background(Color.White.copy(alpha = 0.2f))
                    ) {
                        Icon(Icons.Default.CheckCircle, contentDescription = null, tint = Color.White, modifier = Modifier.size(20.dp))
                    }
                    Text("Leer todo", fontSize = 10.sp, color = Color.White.copy(alpha = 0.8f))
                }
            }
        }

        // Filter chips
        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(filters) { f ->
                val isActive = selectedFilter == f.title
                val count = if (f.title == "Todas") unreadCount
                else allNotifications.count { notifTag(it.icon) == f.tag && it.isUnread && it.id !in readIds }

                Surface(
                    onClick = { selectedFilter = f.title },
                    shape = CircleShape,
                    color = if (isActive) AppTheme.purplePrimary else Color.White,
                    shadowElevation = 2.dp
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(f.icon, contentDescription = null, modifier = Modifier.size(12.dp), tint = if (isActive) Color.White else AppTheme.purplePrimary)
                        Spacer(Modifier.width(6.dp))
                        Text(f.title, fontSize = 13.sp, fontWeight = FontWeight.Medium, color = if (isActive) Color.White else AppTheme.purplePrimary)
                        if (count > 0) {
                            Spacer(Modifier.width(6.dp))
                            Box(
                                modifier = Modifier.size(18.dp).clip(CircleShape).background(if (isActive) Color.White else AppTheme.purplePrimary),
                                contentAlignment = Alignment.Center
                            ) {
                                Text("$count", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = if (isActive) AppTheme.purplePrimary else Color.White)
                            }
                        }
                    }
                }
            }
        }

        // Grouped list
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 8.dp)
        ) {
            grouped.forEach { (header, items) ->
                Text(header, fontSize = 13.sp, fontWeight = FontWeight.SemiBold, color = AppTheme.textSecondary, modifier = Modifier.padding(start = 4.dp, bottom = 10.dp, top = 12.dp))
                items.forEach { notif ->
                    NotificationRow(notif, notif.isUnread && notif.id !in readIds)
                    Spacer(Modifier.height(10.dp))
                }
            }
            Spacer(Modifier.height(16.dp))
        }
    }
}

@Composable
private fun NotificationRow(notif: NotificationItem, isUnread: Boolean) {
    val iconColor = when (notif.icon) {
        "check" -> Color(0xFF4CAF50)
        "alert" -> AppTheme.orangePrimary
        "warning" -> AppTheme.purplePrimary
        "star" -> Color(0xFFFF9800)
        "chart" -> AppTheme.purpleLight
        "person" -> AppTheme.purpleDark
        "calendar" -> Color(0xFF26C6DA)
        else -> AppTheme.textSecondary
    }
    val iconVector = when (notif.icon) {
        "check" -> Icons.Default.CheckCircle
        "alert" -> Icons.Default.Warning
        "warning" -> Icons.Default.Schedule
        "star" -> Icons.Default.Star
        "chart" -> Icons.Default.BarChart
        "person" -> Icons.Default.PersonAdd
        "calendar" -> Icons.Default.CalendarMonth
        "settings" -> Icons.Default.Settings
        "doc" -> Icons.Default.Description
        else -> Icons.Default.Notifications
    }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(if (isUnread) 3.dp else 0.dp, RoundedCornerShape(16.dp))
            .clip(RoundedCornerShape(16.dp))
            .background(if (isUnread) Color.White else AppTheme.background)
            .then(if (isUnread) Modifier.border(1.dp, AppTheme.purpleBorder, RoundedCornerShape(16.dp)) else Modifier)
            .padding(14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(48.dp)
                .clip(RoundedCornerShape(14.dp))
                .background(iconColor.copy(alpha = if (isUnread) 0.15f else 0.07f)),
            contentAlignment = Alignment.Center
        ) {
            Icon(iconVector, contentDescription = null, tint = iconColor.copy(alpha = if (isUnread) 1f else 0.5f), modifier = Modifier.size(20.dp))
        }
        Spacer(Modifier.width(14.dp))
        Column(modifier = Modifier.weight(1f)) {
            Row(verticalAlignment = Alignment.Top) {
                Text(
                    notif.title,
                    fontSize = 14.sp,
                    fontWeight = if (isUnread) FontWeight.Bold else FontWeight.Medium,
                    color = if (isUnread) AppTheme.textPrimary else AppTheme.textSecondary,
                    maxLines = 1,
                    modifier = Modifier.weight(1f)
                )
                Text(notif.time, fontSize = 11.sp, color = AppTheme.textSecondary)
            }
            Text(notif.message, fontSize = 12.sp, color = AppTheme.textSecondary, maxLines = 2)
        }
        if (isUnread) {
            Spacer(Modifier.width(8.dp))
            Box(modifier = Modifier.size(8.dp).clip(CircleShape).background(AppTheme.purplePrimary))
        }
    }
}
