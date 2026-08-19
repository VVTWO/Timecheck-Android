package com.example.timecheck.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import com.example.timecheck.models.Category
import com.example.timecheck.ui.theme.AppTheme

private val tags = listOf("Todos", "Reportes", "Asistencia", "Solicitudes", "Herramientas")

private val categories = listOf(
    Category("Reporte Mensual", "chartBar", AppTheme.purplePrimary, "Reportes", "Estadísticas del mes"),
    Category("Reporte Semanal", "chartLine", AppTheme.purpleLight, "Reportes", "Estadísticas de la semana"),
    Category("Reporte Anual", "chartPie", AppTheme.purpleDark, "Reportes", "Resumen del año"),
    Category("Horarios", "clock", AppTheme.orangePrimary, "Asistencia", "Configurar horarios"),
    Category("Permisos", "lock", Color(0xFFE53E3E), "Asistencia", "Gestionar accesos"),
    Category("Registro QR", "qr", Color(0xFF4CAF50), "Asistencia", "Marcar asistencia"),
    Category("Vacaciones", "beach", Color(0xFF26C6DA), "Solicitudes", "Solicitar días libres"),
    Category("Incapacidad", "medical", Color(0xFFFF9800), "Solicitudes", "Reportar incapacidad"),
    Category("Home Office", "home", AppTheme.purplePrimary, "Solicitudes", "Trabajo remoto"),
    Category("Exportar", "upload", AppTheme.purpleLight, "Herramientas", "Exportar datos"),
    Category("Respaldo", "backup", Color(0xFF4CAF50), "Herramientas", "Crear respaldo"),
    Category("Configuración", "settings", AppTheme.textSecondary, "Herramientas", "Ajustes del sistema"),
)

@Composable
fun CategoriesScreen() {
    var searchText by remember { mutableStateOf("") }
    var selectedTag by remember { mutableStateOf("Todos") }

    val filtered = categories.filter { cat ->
        val matchesTag = selectedTag == "Todos" || cat.tag == selectedTag
        val matchesSearch = searchText.isEmpty() || cat.title.contains(searchText, ignoreCase = true)
        matchesTag && matchesSearch
    }

    Column(modifier = Modifier.fillMaxSize().background(AppTheme.background)) {
        // Header
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Brush.linearGradient(listOf(AppTheme.purpleDark, AppTheme.purplePrimary)))
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Row(verticalAlignment = Alignment.Top) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Categorías", fontSize = 26.sp, fontWeight = FontWeight.Bold, color = Color.White)
                        Text("${categories.size} módulos disponibles", fontSize = 13.sp, color = Color.White.copy(alpha = 0.75f))
                    }
                    Box(
                        modifier = Modifier.size(44.dp).clip(CircleShape).background(Color.White.copy(alpha = 0.15f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Default.GridView, contentDescription = null, tint = Color.White, modifier = Modifier.size(18.dp))
                    }
                }
                Spacer(Modifier.height(16.dp))
                OutlinedTextField(
                    value = searchText,
                    onValueChange = { searchText = it },
                    placeholder = { Text("Buscar categoría...", fontSize = 15.sp) },
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = AppTheme.textSecondary) },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        unfocusedContainerColor = Color.White,
                        focusedContainerColor = Color.White,
                        unfocusedBorderColor = Color.Transparent,
                        focusedBorderColor = AppTheme.purplePrimary
                    ),
                    singleLine = true
                )
            }
        }

        // Filter chips
        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(tags) { tag ->
                val isActive = selectedTag == tag
                Surface(
                    onClick = { selectedTag = tag },
                    shape = CircleShape,
                    color = if (isActive) AppTheme.purplePrimary else Color.White,
                    shadowElevation = 2.dp
                ) {
                    Text(
                        tag,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Medium,
                        color = if (isActive) Color.White else AppTheme.purplePrimary,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                    )
                }
            }
        }

        // Grid
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            filtered.chunked(2).forEach { rowItems ->
                Row(horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                    rowItems.forEach { cat ->
                        Box(modifier = Modifier.weight(1f)) { CategoryCard(cat) }
                    }
                    if (rowItems.size == 1) Spacer(Modifier.weight(1f))
                }
            }
            Spacer(Modifier.height(16.dp))
        }
    }
}

@Composable
private fun CategoryCard(category: Category) {
    val icon = mapCategoryIcon(category.icon)
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(3.dp, RoundedCornerShape(18.dp))
            .clip(RoundedCornerShape(18.dp))
            .background(Color.White)
            .clickable { }
            .padding(14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(52.dp)
                .clip(RoundedCornerShape(14.dp))
                .background(category.color.copy(alpha = 0.12f)),
            contentAlignment = Alignment.Center
        ) {
            Icon(icon, contentDescription = null, tint = category.color, modifier = Modifier.size(22.dp))
        }
        Spacer(Modifier.width(14.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(category.title, fontSize = 13.sp, fontWeight = FontWeight.Bold, color = AppTheme.textPrimary, maxLines = 2)
            Text(category.description, fontSize = 11.sp, color = AppTheme.textSecondary, maxLines = 1)
            Spacer(Modifier.height(4.dp))
            Surface(shape = CircleShape, color = category.color.copy(alpha = 0.1f)) {
                Text(
                    category.tag,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Medium,
                    color = category.color,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                )
            }
        }
    }
}

private fun mapCategoryIcon(icon: String): ImageVector = when (icon) {
    "chartBar" -> Icons.Default.BarChart
    "chartLine" -> Icons.Default.ShowChart
    "chartPie" -> Icons.Default.PieChart
    "clock" -> Icons.Default.Schedule
    "lock" -> Icons.Default.LockOpen
    "qr" -> Icons.Default.QrCodeScanner
    "beach" -> Icons.Default.BeachAccess
    "medical" -> Icons.Default.MedicalServices
    "home" -> Icons.Default.Home
    "upload" -> Icons.Default.Upload
    "backup" -> Icons.Default.Backup
    "settings" -> Icons.Default.Settings
    else -> Icons.Default.Apps
}
