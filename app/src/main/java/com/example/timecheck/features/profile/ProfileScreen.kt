package com.example.timecheck.features.profile

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.Badge
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.Business
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.MoreHoriz
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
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
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.timecheck.core.theme.AppTheme
import com.example.timecheck.data.models.AttendanceStats
import com.example.timecheck.data.models.UserProfile

/**
 * Pantalla de perfil del colaborador.
 * Espejo de Features/Profile/ProfileView.swift. Los datos vienen de
 * [ProfileViewModel], que a su vez los pide al UserRepository.
 */
@Composable
fun ProfileScreen(viewModel: ProfileViewModel = viewModel()) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val profile = uiState.profile

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AppTheme.background)
            .verticalScroll(rememberScrollState())
    ) {
        HeaderSection(profile = profile, stats = uiState.stats)

        SectionCard("Información Personal", Icons.Filled.Badge) {
            InfoRow(Icons.Filled.Email, AppTheme.purplePrimary, "Email", profile.email)
            ProfileDivider()
            InfoRow(Icons.Filled.Phone, Color(0xFF4CAF50), "Teléfono", profile.phone)
            ProfileDivider()
            InfoRow(Icons.Filled.Business, AppTheme.orangePrimary, "Departamento", profile.department)
            ProfileDivider()
            InfoRow(Icons.Filled.CalendarMonth, Color(0xFF26C6DA), "Ingreso", uiState.startDateFormatted)
        }

        SectionCard("Estadísticas del Mes", Icons.Filled.BarChart) {
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                StatCard("${uiState.stats.present}", "Asistencias", AppTheme.purplePrimary, Icons.Filled.CheckCircle, Modifier.weight(1f))
                StatCard("${uiState.stats.late}", "Retardos", AppTheme.orangePrimary, Icons.Filled.Warning, Modifier.weight(1f))
                StatCard("${uiState.stats.absent}", "Faltas", AppTheme.dangerRed, Icons.Filled.Cancel, Modifier.weight(1f))
            }
        }

        SectionCard("Acciones", Icons.Filled.MoreHoriz) {
            ActionRow(Icons.Filled.Edit, AppTheme.purplePrimary, "Editar Perfil")
            ProfileDivider()
            ActionRow(Icons.Filled.Lock, AppTheme.purpleLight, "Cambiar Contraseña")
            ProfileDivider()
            ActionRow(Icons.Filled.Notifications, AppTheme.orangePrimary, "Preferencias de Notificación")
            ProfileDivider()
            ActionRow(Icons.AutoMirrored.Filled.Logout, AppTheme.dangerRed, "Cerrar Sesión", isDestructive = true)
        }

        Spacer(Modifier.height(28.dp))
    }
}

@Composable
private fun HeaderSection(profile: UserProfile, stats: AttendanceStats) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                Brush.linearGradient(
                    listOf(AppTheme.purpleDark, AppTheme.purplePrimary, AppTheme.purpleLight)
                )
            )
    ) {
        Column(modifier = Modifier.padding(horizontal = 20.dp, vertical = 20.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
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
                        Icon(
                            Icons.Filled.Person,
                            contentDescription = null,
                            modifier = Modifier.size(48.dp),
                            tint = AppTheme.purplePrimary
                        )
                    }
                }
                Spacer(Modifier.width(18.dp))
                Column {
                    Text(profile.fullName, fontSize = 22.sp, fontWeight = FontWeight.Bold, color = Color.White)
                    Text(profile.position, fontSize = 13.sp, color = Color.White.copy(alpha = 0.85f))
                    Spacer(Modifier.height(4.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            Icons.Filled.Business,
                            contentDescription = null,
                            modifier = Modifier.size(11.dp),
                            tint = Color.White.copy(alpha = 0.7f)
                        )
                        Spacer(Modifier.width(6.dp))
                        Text(
                            "${profile.department} · ${profile.employeeId}",
                            fontSize = 12.sp,
                            color = Color.White.copy(alpha = 0.75f)
                        )
                    }
                }
            }
            Spacer(Modifier.height(16.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(14.dp))
                    .background(Color.White.copy(alpha = 0.12f))
                    .padding(vertical = 14.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                StatPill("${stats.present}", "Asistencias", Icons.Filled.CheckCircle, Color(0xFFA5D6A7), Modifier.weight(1f))
                PillDivider()
                StatPill("${stats.late}", "Retardos", Icons.Filled.Warning, Color(0xFFFFCC80), Modifier.weight(1f))
                PillDivider()
                StatPill("${stats.absent}", "Faltas", Icons.Filled.Cancel, Color(0xFFEF9A9A), Modifier.weight(1f))
            }
        }
    }
}

@Composable
private fun PillDivider() {
    Box(Modifier.width(1.dp).height(36.dp).background(Color.White.copy(alpha = 0.25f)))
}

@Composable
private fun StatPill(
    value: String,
    label: String,
    icon: ImageVector,
    color: Color,
    modifier: Modifier
) {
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
        IconBadge(icon, color)
        Spacer(Modifier.width(14.dp))
        Column {
            Text(label, fontSize = 11.sp, color = AppTheme.textSecondary)
            Text(value, fontSize = 14.sp, fontWeight = FontWeight.Medium, color = AppTheme.textPrimary)
        }
    }
}

@Composable
private fun StatCard(
    value: String,
    label: String,
    color: Color,
    icon: ImageVector,
    modifier: Modifier
) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(14.dp))
            .background(color.copy(alpha = 0.05f))
            .padding(vertical = 14.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .size(44.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(color.copy(alpha = 0.1f)),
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
private fun ActionRow(
    icon: ImageVector,
    color: Color,
    title: String,
    isDestructive: Boolean = false
) {
    Row(modifier = Modifier.padding(vertical = 10.dp), verticalAlignment = Alignment.CenterVertically) {
        IconBadge(icon, color)
        Spacer(Modifier.width(14.dp))
        Text(
            title,
            fontSize = 15.sp,
            fontWeight = if (isDestructive) FontWeight.SemiBold else FontWeight.Normal,
            color = if (isDestructive) AppTheme.dangerRed else AppTheme.textPrimary,
            modifier = Modifier.weight(1f)
        )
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
private fun ProfileDivider() {
    HorizontalDivider(modifier = Modifier.padding(start = 48.dp), color = Color.Black.copy(alpha = 0.05f))
}
