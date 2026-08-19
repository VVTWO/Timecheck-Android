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
import androidx.compose.runtime.Composable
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
fun ProfileScreen() {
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
            Column(modifier = Modifier.padding(horizontal = 20.dp, vertical = 20.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    // Avatar
                    Box(
                        modifier = Modifier
                            .size(86.dp)
                            .clip(CircleShape)
                            .background(Color.White.copy(alpha = 0.2f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Box(
                            modifier = Modifier
                                .size(80.dp)
                                .clip(CircleShape)
                                .background(Color.White),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(Icons.Default.Person, contentDescription = null, modifier = Modifier.size(48.dp), tint = AppTheme.purplePrimary)
                        }
                    }
                    Spacer(Modifier.width(18.dp))
                    Column {
                        Text("Marlen Miranda", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = Color.White)
                        Text("Psicólogo Organizacional", fontSize = 13.sp, color = Color.White.copy(alpha = 0.85f))
                        Spacer(Modifier.height(4.dp))
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Business, contentDescription = null, modifier = Modifier.size(11.dp), tint = Color.White.copy(alpha = 0.7f))
                            Spacer(Modifier.width(6.dp))
                            Text("Tecnología · EMP001234", fontSize = 12.sp, color = Color.White.copy(alpha = 0.75f))
                        }
                    }
                }
                Spacer(Modifier.height(16.dp))
                // Stats
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(14.dp))
                        .background(Color.White.copy(alpha = 0.12f))
                        .padding(vertical = 14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    ProfileStatPill("22", "Asistencias", Icons.Default.CheckCircle, Color(0xFFA5D6A7), Modifier.weight(1f))
                    Box(Modifier.width(1.dp).height(36.dp).background(Color.White.copy(alpha = 0.25f)))
                    ProfileStatPill("2", "Retardos", Icons.Default.Warning, Color(0xFFFFCC80), Modifier.weight(1f))
                    Box(Modifier.width(1.dp).height(36.dp).background(Color.White.copy(alpha = 0.25f)))
                    ProfileStatPill("0", "Faltas", Icons.Default.Cancel, Color(0xFFEF9A9A), Modifier.weight(1f))
                }
            }
        }

        // Info Personal
        SectionCard("Información Personal", Icons.Default.Badge) {
            InfoRow(Icons.Default.Email, AppTheme.purplePrimary, "Email", "marlene.garcia@empresa.com")
            ProfileDivider()
            InfoRow(Icons.Default.Phone, Color(0xFF4CAF50), "Teléfono", "+52 55 1234 5678")
            ProfileDivider()
            InfoRow(Icons.Default.Business, AppTheme.orangePrimary, "Departamento", "Tecnología")
            ProfileDivider()
            InfoRow(Icons.Default.CalendarMonth, Color(0xFF26C6DA), "Ingreso", "15 Enero 2022")
        }

        // Stats del mes
        SectionCard("Estadísticas del Mes", Icons.Default.BarChart) {
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                StatCard("22", "Asistencias", AppTheme.purplePrimary, Icons.Default.CheckCircle, Modifier.weight(1f))
                StatCard("2", "Retardos", AppTheme.orangePrimary, Icons.Default.Warning, Modifier.weight(1f))
                StatCard("0", "Faltas", AppTheme.dangerRed, Icons.Default.Cancel, Modifier.weight(1f))
            }
        }

        // Acciones
        SectionCard("Acciones", Icons.Default.MoreHoriz) {
            ActionRow(Icons.Default.Edit, AppTheme.purplePrimary, "Editar Perfil")
            ProfileDivider()
            ActionRow(Icons.Default.Lock, AppTheme.purpleLight, "Cambiar Contraseña")
            ProfileDivider()
            ActionRow(Icons.Default.Notifications, AppTheme.orangePrimary, "Preferencias de Notificación")
            ProfileDivider()
            ActionRow(Icons.AutoMirrored.Filled.Logout, AppTheme.dangerRed, "Cerrar Sesión", isDestructive = true)
        }

        Spacer(Modifier.height(28.dp))
    }
}

@Composable
private fun ProfileStatPill(value: String, label: String, icon: ImageVector, color: Color, modifier: Modifier) {
    Row(modifier = modifier, horizontalArrangement = Arrangement.Center, verticalAlignment = Alignment.CenterVertically) {
        Icon(icon, contentDescription = null, tint = color, modifier = Modifier.size(16.dp))
        Spacer(Modifier.width(8.dp))
        Column {
            Text(value, fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color.White)
            Text(label, fontSize = 10.sp, color = Color.White.copy(alpha = 0.7f))
        }
    }
}

@Composable
private fun SectionCard(title: String, icon: ImageVector, content: @Composable ColumnScope.() -> Unit) {
    Column(
        modifier = Modifier
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .shadow(4.dp, RoundedCornerShape(20.dp))
            .clip(RoundedCornerShape(20.dp))
            .background(Color.White)
            .padding(18.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(icon, contentDescription = null, tint = AppTheme.purplePrimary, modifier = Modifier.size(14.dp))
            Spacer(Modifier.width(8.dp))
            Text(title, fontSize = 15.sp, fontWeight = FontWeight.Bold, color = AppTheme.textPrimary)
        }
        Spacer(Modifier.height(14.dp))
        content()
    }
}

@Composable
private fun InfoRow(icon: ImageVector, color: Color, label: String, value: String) {
    Row(modifier = Modifier.padding(vertical = 8.dp), verticalAlignment = Alignment.CenterVertically) {
        Box(
            modifier = Modifier.size(34.dp).clip(RoundedCornerShape(8.dp)).background(color.copy(alpha = 0.12f)),
            contentAlignment = Alignment.Center
        ) {
            Icon(icon, contentDescription = null, tint = color, modifier = Modifier.size(14.dp))
        }
        Spacer(Modifier.width(14.dp))
        Column {
            Text(label, fontSize = 11.sp, color = AppTheme.textSecondary)
            Text(value, fontSize = 14.sp, fontWeight = FontWeight.Medium, color = AppTheme.textPrimary)
        }
    }
}

@Composable
private fun StatCard(value: String, label: String, color: Color, icon: ImageVector, modifier: Modifier) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(14.dp))
            .background(color.copy(alpha = 0.05f))
            .padding(vertical = 14.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier.size(44.dp).clip(RoundedCornerShape(12.dp)).background(color.copy(alpha = 0.1f)),
            contentAlignment = Alignment.Center
        ) {
            Icon(icon, contentDescription = null, tint = color, modifier = Modifier.size(18.dp))
        }
        Spacer(Modifier.height(8.dp))
        Text(value, fontSize = 22.sp, fontWeight = FontWeight.Bold, color = color)
        Text(label, fontSize = 11.sp, color = AppTheme.textSecondary)
    }
}

@Composable
private fun ActionRow(icon: ImageVector, color: Color, title: String, isDestructive: Boolean = false) {
    Row(modifier = Modifier.padding(vertical = 10.dp), verticalAlignment = Alignment.CenterVertically) {
        Box(
            modifier = Modifier.size(34.dp).clip(RoundedCornerShape(8.dp)).background(color.copy(alpha = 0.12f)),
            contentAlignment = Alignment.Center
        ) {
            Icon(icon, contentDescription = null, tint = color, modifier = Modifier.size(14.dp))
        }
        Spacer(Modifier.width(14.dp))
        Text(
            title,
            fontSize = 15.sp,
            fontWeight = if (isDestructive) FontWeight.SemiBold else FontWeight.Normal,
            color = if (isDestructive) AppTheme.dangerRed else AppTheme.textPrimary,
            modifier = Modifier.weight(1f)
        )
        Icon(Icons.Default.ChevronRight, contentDescription = null, tint = AppTheme.textSecondary.copy(alpha = 0.4f), modifier = Modifier.size(12.dp))
    }
}

@Composable
private fun ProfileDivider() {
    HorizontalDivider(modifier = Modifier.padding(start = 48.dp), color = Color.Black.copy(alpha = 0.05f))
}
