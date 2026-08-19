package com.example.timecheck.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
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

enum class DrawerDestination { HOME, PROFILE, SETTINGS }

@Composable
fun DrawerContent(
    onSelect: (DrawerDestination) -> Unit,
    onShare: () -> Unit,
    onLogout: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxHeight()
            .width(280.dp)
            .background(AppTheme.purpleSurface)
    ) {
        // Header
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(240.dp)
                .clip(RoundedCornerShape(bottomEnd = 64.dp))
                .background(
                    Brush.linearGradient(
                        colors = listOf(AppTheme.purplePrimary, AppTheme.purpleDark)
                    )
                ),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Spacer(Modifier.height(32.dp))
                Box(
                    modifier = Modifier
                        .size(80.dp)
                        .shadow(6.dp, CircleShape)
                        .clip(CircleShape)
                        .background(Color.White),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        Icons.Default.Person,
                        contentDescription = null,
                        modifier = Modifier.size(48.dp),
                        tint = AppTheme.purplePrimary
                    )
                }
                Spacer(Modifier.height(10.dp))
                Text("MARLEN MIRANDA", fontSize = 17.sp, fontWeight = FontWeight.Bold, color = Color.White)
                Text("Psicólogo Organizacional", fontSize = 13.sp, color = Color.White.copy(alpha = 0.9f))
                Text("marlen.miranda@empresa.com", fontSize = 12.sp, color = Color.White.copy(alpha = 0.85f))
            }
        }

        Spacer(Modifier.height(8.dp))

        DrawerMenuItem(Icons.Default.Home, "Home", true) { onSelect(DrawerDestination.HOME) }
        DrawerMenuItem(Icons.Default.Face, "Profile", false) { onSelect(DrawerDestination.PROFILE) }
        DrawerMenuItem(Icons.Default.Settings, "Setting", false) { onSelect(DrawerDestination.SETTINGS) }

        HorizontalDivider(
            modifier = Modifier.padding(vertical = 8.dp),
            color = AppTheme.purpleBorder
        )

        DrawerMenuItem(Icons.Default.Share, "Share", false, onShare)
        DrawerMenuItem(Icons.AutoMirrored.Filled.Logout, "Logout", false, onLogout)

        Spacer(Modifier.weight(1f))
    }
}

@Composable
private fun DrawerMenuItem(
    icon: ImageVector,
    title: String,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    val color = if (isSelected) AppTheme.purplePrimary else AppTheme.textPrimary
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .background(if (isSelected) AppTheme.purpleSurface else Color.Transparent)
            .padding(horizontal = 24.dp, vertical = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icon, contentDescription = null, tint = color, modifier = Modifier.size(24.dp))
        Spacer(Modifier.width(20.dp))
        Text(title, fontSize = 17.sp, fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal, color = color)
    }
}
