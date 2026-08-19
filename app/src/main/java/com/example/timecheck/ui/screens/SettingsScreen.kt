package com.example.timecheck.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Logout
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
import com.example.timecheck.ui.theme.AppTheme

@Composable
fun SettingsScreen() {
    var notificationsOn by remember { mutableStateOf(true) }
    var biometricOn by remember { mutableStateOf(false) }
    var locationOn by remember { mutableStateOf(true) }
    var darkModeOn by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AppTheme.background)
            .verticalScroll(rememberScrollState())
    ) {
        // Header
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Brush.linearGradient(listOf(AppTheme.purpleDark, AppTheme.purplePrimary, AppTheme.purpleLight)))
        ) {
            Row(modifier = Modifier.padding(20.dp), verticalAlignment = Alignment.Top) {
                Column(modifier = Modifier.weight(1f)) {
                    Text("Configuración", fontSize = 26.sp, fontWeight = FontWeight.Bold, color = Color.White)
                    Text("Personaliza tu experiencia", fontSize = 13.sp, color = Color.White.copy(alpha = 0.75f))
                }
                Box(
                    modifier = Modifier.size(44.dp).clip(CircleShape).background(Color.White.copy(alpha = 0.2f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Default.Settings, contentDescription = null, tint = Color.White, modifier = Modifier.size(18.dp))
                }
            }
        }

        // Cuenta
        SettingsSectionCard("Cuenta", Icons.Default.AccountCircle, AppTheme.purplePrimary) {
            ToggleRow(Icons.Default.Notifications, AppTheme.purplePrimary, "Notificaciones", "Recordatorios de entrada y salida", notificationsOn) { notificationsOn = it }
            SettingsDivider()
            ToggleRow(Icons.Default.Fingerprint, Color(0xFF26C6DA), "Autenticación Biométrica", "Usar Face ID o huella dactilar", biometricOn) { biometricOn = it }
            SettingsDivider()
            ToggleRow(Icons.Default.DarkMode, AppTheme.purpleDark, "Modo Oscuro", "Cambiar apariencia de la app", darkModeOn) { darkModeOn = it }
        }

        // Asistencia
        SettingsSectionCard("Asistencia", Icons.Default.Schedule, AppTheme.orangePrimary) {
            ScheduleInfoRow(Icons.Default.Login, AppTheme.purplePrimary, "Horario de Entrada", "09:00 AM")
            SettingsDivider()
            ScheduleInfoRow(Icons.Default.Logout, AppTheme.purpleDark, "Horario de Salida", "06:00 PM")
            SettingsDivider()
            ScheduleInfoRow(Icons.Default.Timer, AppTheme.orangePrimary, "Tolerancia", "15 minutos")
            SettingsDivider()
            ToggleRow(Icons.Default.LocationOn, Color(0xFF4CAF50), "Seguimiento de Ubicación", "Verificar ubicación al registrar asistencia", locationOn) { locationOn = it }
        }

        // General
        SettingsSectionCard("General", Icons.Default.Tune, AppTheme.purpleLight) {
            SettingsActionRow(Icons.Default.Language, Color(0xFF26C6DA), "Idioma", "Español")
            SettingsDivider()
            SettingsActionRow(Icons.Default.Help, AppTheme.purpleLight, "Ayuda y Soporte", null)
            SettingsDivider()
            SettingsActionRow(Icons.Default.Info, AppTheme.textSecondary, "Acerca de", "v1.2.0")
        }

        // Logout
        Surface(
            onClick = {},
            modifier = Modifier
                .padding(horizontal = 16.dp, vertical = 8.dp)
                .fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            color = Color.White,
            shadowElevation = 4.dp
        ) {
            Row(modifier = Modifier.padding(18.dp), verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier.size(34.dp).clip(RoundedCornerShape(8.dp)).background(AppTheme.dangerRed.copy(alpha = 0.12f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.AutoMirrored.Filled.Logout, contentDescription = null, tint = AppTheme.dangerRed, modifier = Modifier.size(14.dp))
                }
                Spacer(Modifier.width(14.dp))
                Text("Cerrar Sesión", fontSize = 15.sp, fontWeight = FontWeight.SemiBold, color = AppTheme.dangerRed, modifier = Modifier.weight(1f))
                Icon(Icons.Default.ChevronRight, contentDescription = null, tint = AppTheme.dangerRed.copy(alpha = 0.4f), modifier = Modifier.size(12.dp))
            }
        }

        Spacer(Modifier.height(28.dp))
    }
}

@Composable
private fun SettingsSectionCard(title: String, icon: ImageVector, color: Color, content: @Composable ColumnScope.() -> Unit) {
    Column(
        modifier = Modifier
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .shadow(4.dp, RoundedCornerShape(20.dp))
            .clip(RoundedCornerShape(20.dp))
            .background(Color.White)
            .padding(18.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(icon, contentDescription = null, tint = color, modifier = Modifier.size(14.dp))
            Spacer(Modifier.width(8.dp))
            Text(title, fontSize = 15.sp, fontWeight = FontWeight.Bold, color = AppTheme.textPrimary)
        }
        Spacer(Modifier.height(14.dp))
        content()
    }
}

@Composable
private fun ToggleRow(icon: ImageVector, color: Color, title: String, subtitle: String, isOn: Boolean, onToggle: (Boolean) -> Unit) {
    Row(modifier = Modifier.padding(vertical = 6.dp), verticalAlignment = Alignment.CenterVertically) {
        Box(
            modifier = Modifier.size(34.dp).clip(RoundedCornerShape(8.dp)).background(color.copy(alpha = 0.12f)),
            contentAlignment = Alignment.Center
        ) {
            Icon(icon, contentDescription = null, tint = color, modifier = Modifier.size(14.dp))
        }
        Spacer(Modifier.width(14.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(title, fontSize = 14.sp, fontWeight = FontWeight.Medium, color = AppTheme.textPrimary)
            Text(subtitle, fontSize = 11.sp, color = AppTheme.textSecondary)
        }
        Switch(checked = isOn, onCheckedChange = onToggle, colors = SwitchDefaults.colors(checkedTrackColor = AppTheme.purplePrimary))
    }
}

@Composable
private fun ScheduleInfoRow(icon: ImageVector, color: Color, label: String, value: String) {
    Row(modifier = Modifier.padding(vertical = 8.dp), verticalAlignment = Alignment.CenterVertically) {
        Box(
            modifier = Modifier.size(34.dp).clip(RoundedCornerShape(8.dp)).background(color.copy(alpha = 0.12f)),
            contentAlignment = Alignment.Center
        ) {
            Icon(icon, contentDescription = null, tint = color, modifier = Modifier.size(14.dp))
        }
        Spacer(Modifier.width(14.dp))
        Text(label, fontSize = 14.sp, color = AppTheme.textSecondary, modifier = Modifier.weight(1f))
        Text(value, fontSize = 14.sp, fontWeight = FontWeight.Bold, color = AppTheme.textPrimary)
    }
}

@Composable
private fun SettingsActionRow(icon: ImageVector, color: Color, title: String, detail: String?) {
    Row(modifier = Modifier.padding(vertical = 8.dp), verticalAlignment = Alignment.CenterVertically) {
        Box(
            modifier = Modifier.size(34.dp).clip(RoundedCornerShape(8.dp)).background(color.copy(alpha = 0.12f)),
            contentAlignment = Alignment.Center
        ) {
            Icon(icon, contentDescription = null, tint = color, modifier = Modifier.size(14.dp))
        }
        Spacer(Modifier.width(14.dp))
        Text(title, fontSize = 14.sp, color = AppTheme.textPrimary, modifier = Modifier.weight(1f))
        if (detail != null) {
            Text(detail, fontSize = 13.sp, color = AppTheme.textSecondary)
            Spacer(Modifier.width(8.dp))
        }
        Icon(Icons.Default.ChevronRight, contentDescription = null, tint = AppTheme.textSecondary.copy(alpha = 0.4f), modifier = Modifier.size(12.dp))
    }
}

@Composable
private fun SettingsDivider() {
    HorizontalDivider(modifier = Modifier.padding(start = 48.dp), color = Color.Black.copy(alpha = 0.05f))
}
