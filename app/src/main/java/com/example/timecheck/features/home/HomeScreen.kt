package com.example.timecheck.features.home

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.QrCode
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import com.example.timecheck.data.models.AppModule
import com.example.timecheck.data.models.AttendanceStats
import com.example.timecheck.shared.components.moduleIcon

/**
 * Pantalla de inicio.
 * Espejo de Features/Home/HomeView.swift. Todo el estado vive en [HomeViewModel];
 * este composable solo renderiza y delega los eventos.
 */
@Composable
fun HomeScreen(
    onShowQR: () -> Unit,
    viewModel: HomeViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AppTheme.background)
            .verticalScroll(rememberScrollState())
    ) {
        HeaderSection(
            userFirstName = uiState.userFirstName,
            stats = uiState.stats,
            onShowQR = onShowQR
        )
        QuickAccessSection(modules = uiState.favoriteModules)
        ModulesSection(modules = uiState.tiles)
        Spacer(Modifier.height(28.dp))
    }
}

@Composable
private fun HeaderSection(
    userFirstName: String,
    stats: AttendanceStats,
    onShowQR: () -> Unit
) {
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
                    Text(userFirstName, fontSize = 26.sp, fontWeight = FontWeight.Bold, color = Color.White)
                }
                IconButton(
                    onClick = onShowQR,
                    modifier = Modifier
                        .size(44.dp)
                        .clip(CircleShape)
                        .background(Color.White.copy(alpha = 0.15f))
                ) {
                    Icon(
                        Icons.Filled.QrCode,
                        contentDescription = "Mostrar credencial QR",
                        tint = Color.White,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
            Spacer(Modifier.height(24.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .background(Color.White.copy(alpha = 0.12f))
                    .padding(vertical = 16.dp, horizontal = 16.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                QuickStat("${stats.present}", "Asistencias", Icons.Filled.CheckCircle, Color(0xFFA5D6A7))
                StatDivider()
                QuickStat("${stats.late}", "Retardos", Icons.Filled.Warning, Color(0xFFFFCC80))
                StatDivider()
                QuickStat("${stats.absent}", "Faltas", Icons.Filled.Cancel, Color(0xFFEF9A9A))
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
private fun QuickAccessSection(modules: List<AppModule>) {
    Column(modifier = Modifier.padding(top = 24.dp)) {
        SectionTitle("Accesos Rápidos")
        Spacer(Modifier.height(14.dp))
        LazyRow(
            contentPadding = PaddingValues(horizontal = 20.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(modules, key = { it.id }) { module ->
                QuickAccessCard(module)
            }
        }
    }
}

@Composable
private fun QuickAccessCard(module: AppModule) {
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
                .background(module.color.copy(alpha = 0.15f)),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                moduleIcon(module.icon),
                contentDescription = null,
                tint = module.color,
                modifier = Modifier.size(20.dp)
            )
        }
        Spacer(Modifier.height(12.dp))
        Text(module.title, fontSize = 14.sp, fontWeight = FontWeight.SemiBold, color = AppTheme.textPrimary)
        Text(module.description, fontSize = 11.sp, color = AppTheme.textSecondary, maxLines = 2)
    }
}

@Composable
private fun ModulesSection(modules: List<AppModule>) {
    Column(modifier = Modifier.padding(top = 24.dp)) {
        SectionTitle("Módulos")
        Spacer(Modifier.height(14.dp))
        // Filas manuales en lugar de LazyVerticalGrid: la pantalla ya scrollea
        // verticalmente y anidar dos scrolls verticales lanza excepcion en Compose.
        Column(
            modifier = Modifier.padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            modules.chunked(3).forEach { rowItems ->
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    rowItems.forEach { module ->
                        Box(modifier = Modifier.weight(1f)) {
                            TileCard(module)
                        }
                    }
                    repeat(3 - rowItems.size) {
                        Spacer(Modifier.weight(1f))
                    }
                }
            }
        }
    }
}

@Composable
private fun TileCard(module: AppModule) {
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
            Icon(
                moduleIcon(module.icon),
                contentDescription = null,
                tint = AppTheme.purplePrimary,
                modifier = Modifier.size(20.dp)
            )
        }
        Spacer(Modifier.height(10.dp))
        Text(
            module.title,
            fontSize = 11.sp,
            fontWeight = FontWeight.SemiBold,
            color = AppTheme.textPrimary,
            maxLines = 2
        )
    }
}

@Composable
private fun SectionTitle(title: String) {
    Text(
        title,
        fontSize = 17.sp,
        fontWeight = FontWeight.Bold,
        color = AppTheme.textPrimary,
        modifier = Modifier.padding(horizontal = 20.dp)
    )
}
