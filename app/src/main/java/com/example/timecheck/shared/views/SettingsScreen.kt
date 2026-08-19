package com.example.timecheck.shared.views

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Help
import androidx.compose.material.icons.automirrored.filled.Login
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.Fingerprint
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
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
import com.example.timecheck.core.theme.AppTheme

/**
 * Pantalla de configuracion.
 * Espejo de Shared/Views/SettingsView.swift.
 *
 * Nota: los ajustes son preferencias locales de presentacion, por eso el estado
 * vive en el propio composable y no en un ViewModel. Cuando se persistan en
 * DataStore convendra moverlos a uno.
 */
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
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.linearGradient(
                        listOf(AppTheme.purpleDark, AppTheme.purplePrimary, AppTheme.purpleLight)
                    )
                )
        ) {
            Row(modifier = Modifier.padding(20.dp), verticalAlignment = Alignment.Top) {
                Column(modifier = Modifier.weight(1f)) {
                    Text("Configuración", fontSize = 26.sp, fontWeight = FontWeight.Bold, color = Color.White)
                    Text("Personaliza tu experiencia", fontSize = 13.sp, color = Color.White.copy(alpha = 0.75f))
                }
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .clip(CircleShape)
                        .background(Color.White.copy(alpha = 0.2f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        Icons.Filled.Tune,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
        }

        SectionCard("Cuenta", Icons.Filled.AccountCircle, AppTheme.purplePrimary) {
            ToggleRow(
                Icons.Filled.Notifications, AppTheme.purplePrimary,
                "Notificaciones", "Recordatorios de entrada y salida",
                notificationsOn
            ) { notificationsOn = it }
            SettingsDivider()
            ToggleRow(
                Icons.Filled.Fingerprint, Color(0xFF26C6DA),
                "Autenticación Biométrica", "Usar huella dactilar o rostro",
                biometricOn
            ) { biometricOn = it }
            SettingsDivider()
            ToggleRow(
                Icons.Filled.DarkMode, AppTheme.purpleDark,
                "Modo Oscuro", "Cambiar apariencia de la app",
                darkModeOn
            ) { darkModeOn = it }
        }

        SectionCard("Asistencia", Icons.Filled.Schedule, AppTheme.orangePrimary) {
            InfoRow(Icons.AutoMirrored.Filled.Login, AppTheme.purplePrimary, "Horario de Entrada", "09:00 AM")
            SettingsDivider()
            InfoRow(Icons.AutoMirrored.Filled.Logout, AppTheme.purpleDark, "Horario de Salida", "06:00 PM")
            SettingsDivider()
            InfoRow(Icons.Filled.Timer, AppTheme.orangePrimary, "Tolerancia", "15 minutos")
            SettingsDivider()
            ToggleRow(
                Icons.Filled.LocationOn, Color(0xFF4CAF50),
                "Seguimiento de Ubicación", "Verificar ubicación al registrar asistencia",
                locationOn
            ) { locationOn = it }
        }

        SectionCard("General", Icons.Filled.Tune, AppTheme.purpleLight) {
            ActionRow(Icons.Filled.Language, Color(0xFF26C6DA), "Idioma", "Español")
            SettingsDivider()
            ActionRow(Icons.AutoMirrored.Filled.Help, AppTheme.purpleLight, "Ayuda y Soporte", null)
            SettingsDivider()
            ActionRow(Icons.Filled.Info, AppTheme.textSecondary, "Acerca de", "v1.2.0")
        }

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
                IconBadge(Icons.AutoMirrored.Filled.Logout, AppTheme.dangerRed)
                Spacer(Modifier.width(14.dp))
                Text(
                    "Cerrar Sesión",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = AppTheme.dangerRed,
                    modifier = Modifier.weight(1f)
                )
                Icon(
                    Icons.Filled.ChevronRight,
                    contentDescription = null,
                    tint = AppTheme.dangerRed.copy(alpha = 0.4f),
                    modifier = Modifier.size(12.dp)
                )
            }
        }

        Spacer(Modifier.height(28.dp))
    }
}

@Composable
private fun SectionCard(
    title: String,
    icon: ImageVector,
    color: Color,
    content: @Composable ColumnScope.() -> Unit
) {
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
private fun ToggleRow(
    icon: ImageVector,
    color: Color,
    title: String,
    subtitle: String,
    isOn: Boolean,
    onToggle: (Boolean) -> Unit
) {
    Row(modifier = Modifier.padding(vertical = 6.dp), verticalAlignment = Alignment.CenterVertically) {
        IconBadge(icon, color)
        Spacer(Modifier.width(14.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(title, fontSize = 14.sp, fontWeight = FontWeight.Medium, color = AppTheme.textPrimary)
            Text(subtitle, fontSize = 11.sp, color = AppTheme.textSecondary)
        }
        Switch(
            checked = isOn,
            onCheckedChange = onToggle,
            colors = SwitchDefaults.colors(checkedTrackColor = AppTheme.purplePrimary)
        )
    }
}

@Composable
private fun InfoRow(icon: ImageVector, color: Color, label: String, value: String) {
    Row(modifier = Modifier.padding(vertical = 8.dp), verticalAlignment = Alignment.CenterVertically) {
        IconBadge(icon, color)
        Spacer(Modifier.width(14.dp))
        Text(label, fontSize = 14.sp, color = AppTheme.textSecondary, modifier = Modifier.weight(1f))
        Text(value, fontSize = 14.sp, fontWeight = FontWeight.Bold, color = AppTheme.textPrimary)
    }
}

@Composable
private fun ActionRow(icon: ImageVector, color: Color, title: String, detail: String?) {
    Row(modifier = Modifier.padding(vertical = 8.dp), verticalAlignment = Alignment.CenterVertically) {
        IconBadge(icon, color)
        Spacer(Modifier.width(14.dp))
        Text(title, fontSize = 14.sp, color = AppTheme.textPrimary, modifier = Modifier.weight(1f))
        if (detail != null) {
            Text(detail, fontSize = 13.sp, color = AppTheme.textSecondary)
            Spacer(Modifier.width(8.dp))
        }
        Icon(
            Icons.Filled.ChevronRight,
            contentDescription = null,
            tint = AppTheme.textSecondary.copy(alpha = 0.4f),
            modifier = Modifier.size(12.dp)
        )
    }
}

@Composable
private fun IconBadge(icon: ImageVector, color: Color) {
    Box(
        modifier = Modifier
            .size(34.dp)
            .clip(RoundedCornerShape(8.dp))
            .background(color.copy(alpha = 0.12f)),
        contentAlignment = Alignment.Center
    ) {
        Icon(icon, contentDescription = null, tint = color, modifier = Modifier.size(14.dp))
    }
}

@Composable
private fun SettingsDivider() {
    HorizontalDivider(modifier = Modifier.padding(start = 48.dp), color = Color.Black.copy(alpha = 0.05f))
}
