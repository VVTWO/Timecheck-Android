package com.example.timecheck.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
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
import com.example.timecheck.models.QuickAccessItem
import com.example.timecheck.models.TileItem
import com.example.timecheck.ui.theme.AppTheme

private val quickAccess = listOf(
    QuickAccessItem("Registro", "Entrada y salida", "clock", AppTheme.purplePrimary),
    QuickAccessItem("Herramientas", "Utilidades", "settings", AppTheme.purpleLight),
    QuickAccessItem("Perfil", "Mi información", "person", AppTheme.purpleDark),
    QuickAccessItem("Reportes", "Historial", "chart", AppTheme.orangePrimary),
)

private val tiles = listOf(
    TileItem("Herramientas", "build"),
    TileItem("Compensación", "dollar"),
    TileItem("Mis talentos", "star"),
    TileItem("Funciones", "list"),
    TileItem("Tareas", "check"),
    TileItem("Formador", "book"),
    TileItem("Reclutalia", "personAdd"),
    TileItem("Principios", "lightbulb"),
    TileItem("Indicadores", "trending"),
)

@Composable
fun HomeScreen(onShowQR: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AppTheme.background)
            .verticalScroll(rememberScrollState())
    ) {
        HeaderSection(onShowQR)
        QuickAccessSection()
        ModulesSection()
        Spacer(Modifier.height(28.dp))
    }
}

@Composable
private fun HeaderSection(onShowQR: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                Brush.linearGradient(
                    colors = listOf(AppTheme.purpleDark, AppTheme.purplePrimary, AppTheme.purpleLight)
                )
            )
    ) {
        Column(modifier = Modifier.padding(horizontal = 24.dp, vertical = 20.dp)) {
            Row(verticalAlignment = Alignment.Top) {
                Column(modifier = Modifier.weight(1f)) {
                    Text("Buenos días,", fontSize = 15.sp, color = Color.White.copy(alpha = 0.75f))
                    Text("Marlen", fontSize = 26.sp, fontWeight = FontWeight.Bold, color = Color.White)
                }
                IconButton(
                    onClick = onShowQR,
                    modifier = Modifier
                        .size(44.dp)
                        .clip(CircleShape)
                        .background(Color.White.copy(alpha = 0.15f))
                ) {
                    Icon(Icons.Default.QrCode, contentDescription = "QR", tint = Color.White, modifier = Modifier.size(18.dp))
                }
            }
            Spacer(Modifier.height(24.dp))
            // Stats
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .background(Color.White.copy(alpha = 0.12f))
                    .padding(vertical = 16.dp, horizontal = 16.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                QuickStat("22", "Asistencias", Icons.Default.CheckCircle, Color(0xFFA5D6A7))
                StatDivider()
                QuickStat("2", "Retardos", Icons.Default.Warning, Color(0xFFFFCC80))
                StatDivider()
                QuickStat("0", "Faltas", Icons.Default.Cancel, Color(0xFFEF9A9A))
            }
        }
    }
}

@Composable
private fun QuickStat(value: String, label: String, icon: ImageVector, color: Color) {
    Row(horizontalArrangement = Arrangement.Center, verticalAlignment = Alignment.CenterVertically) {
        Icon(icon, contentDescription = null, tint = color, modifier = Modifier.size(18.dp))
        Spacer(Modifier.width(8.dp))
        Column {
            Text(value, fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color.White)
            Text(label, fontSize = 10.sp, color = Color.White.copy(alpha = 0.7f))
        }
    }
}

@Composable
private fun StatDivider() {
    Box(
        modifier = Modifier
            .width(1.dp)
            .height(36.dp)
            .background(Color.White.copy(alpha = 0.3f))
    )
}

@Composable
private fun QuickAccessSection() {
    Column(modifier = Modifier.padding(top = 24.dp)) {
        Text(
            "Accesos Rápidos",
            fontSize = 17.sp,
            fontWeight = FontWeight.Bold,
            color = AppTheme.textPrimary,
            modifier = Modifier.padding(horizontal = 20.dp)
        )
        Spacer(Modifier.height(14.dp))
        LazyRow(contentPadding = PaddingValues(horizontal = 20.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            items(quickAccess) { item ->
                QuickAccessCard(item)
            }
        }
    }
}

@Composable
private fun QuickAccessCard(item: QuickAccessItem) {
    val icon = when (item.icon) {
        "clock" -> Icons.Default.Schedule
        "settings" -> Icons.Default.Settings
        "person" -> Icons.Default.Person
        "chart" -> Icons.Default.BarChart
        else -> Icons.Default.Apps
    }
    Column(
        modifier = Modifier
            .width(140.dp)
            .shadow(4.dp, RoundedCornerShape(18.dp))
            .clip(RoundedCornerShape(18.dp))
            .background(Color.White)
            .clickable { }
            .padding(16.dp)
    ) {
        Box(
            modifier = Modifier
                .size(44.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(item.backgroundColor.copy(alpha = 0.15f)),
            contentAlignment = Alignment.Center
        ) {
            Icon(icon, contentDescription = null, tint = item.backgroundColor, modifier = Modifier.size(20.dp))
        }
        Spacer(Modifier.height(12.dp))
        Text(item.title, fontSize = 14.sp, fontWeight = FontWeight.SemiBold, color = AppTheme.textPrimary)
        Text(item.description, fontSize = 11.sp, color = AppTheme.textSecondary)
    }
}

@Composable
private fun ModulesSection() {
    Column(modifier = Modifier.padding(top = 24.dp)) {
        Text(
            "Módulos",
            fontSize = 17.sp,
            fontWeight = FontWeight.Bold,
            color = AppTheme.textPrimary,
            modifier = Modifier.padding(horizontal = 20.dp)
        )
        Spacer(Modifier.height(14.dp))
        // Use Column with Rows instead of LazyVerticalGrid to avoid nested scrolling
        val rows = tiles.chunked(3)
        Column(
            modifier = Modifier.padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            rows.forEach { rowItems ->
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    rowItems.forEach { tile ->
                        Box(modifier = Modifier.weight(1f)) {
                            TileCard(tile)
                        }
                    }
                    // Fill remaining space if row is not complete
                    repeat(3 - rowItems.size) {
                        Spacer(Modifier.weight(1f))
                    }
                }
            }
        }
    }
}

@Composable
private fun TileCard(tile: TileItem) {
    val icon = when (tile.icon) {
        "build" -> Icons.Default.Build
        "dollar" -> Icons.Default.AttachMoney
        "star" -> Icons.Default.Star
        "list" -> Icons.Default.List
        "check" -> Icons.Default.CheckBox
        "book" -> Icons.Default.Book
        "personAdd" -> Icons.Default.PersonAdd
        "lightbulb" -> Icons.Default.Lightbulb
        "trending" -> Icons.Default.TrendingUp
        else -> Icons.Default.Apps
    }
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(3.dp, RoundedCornerShape(16.dp))
            .clip(RoundedCornerShape(16.dp))
            .background(Color.White)
            .clickable { }
            .padding(vertical = 16.dp, horizontal = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .size(48.dp)
                .clip(RoundedCornerShape(14.dp))
                .background(AppTheme.purplePrimary.copy(alpha = 0.1f)),
            contentAlignment = Alignment.Center
        ) {
            Icon(icon, contentDescription = null, tint = AppTheme.purplePrimary, modifier = Modifier.size(20.dp))
        }
        Spacer(Modifier.height(10.dp))
        Text(
            tile.title,
            fontSize = 11.sp,
            fontWeight = FontWeight.SemiBold,
            color = AppTheme.textPrimary,
            maxLines = 2
        )
    }
}
