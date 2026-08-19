package com.example.timecheck.shared.views

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.timecheck.core.theme.AppTheme
import com.example.timecheck.features.attendance.AttendanceScreen
import com.example.timecheck.features.categories.CategoriesScreen
import com.example.timecheck.features.home.HomeScreen
import com.example.timecheck.features.profile.ProfileScreen

/**
 * Pestanas de la barra inferior.
 * Espejo exacto del enum BottomTab de iOS (MainTabView.swift): cuatro destinos.
 * REPORTS reutiliza CategoriesScreen, igual que en iOS apunta a CategoriesView.
 */
enum class BottomTab(val title: String, val icon: ImageVector) {
    HOME("Inicio", Icons.Filled.Home),
    ATTENDANCE("Asistencia", Icons.Filled.CalendarMonth),
    REPORTS("Reportes", Icons.Filled.BarChart),
    PROFILE("Perfil", Icons.Filled.AccountCircle)
}

/**
 * Contenedor principal: toolbar, contenido, barra inferior y drawer.
 * Espejo de Shared/Views/MainTabView.swift.
 */
@Composable
fun MainScreen() {
    var selectedTab by remember { mutableStateOf(BottomTab.HOME) }
    var isDrawerOpen by remember { mutableStateOf(false) }
    var drawerDestination by remember { mutableStateOf<DrawerDestination?>(null) }
    var showQR by remember { mutableStateOf(false) }

    Box(modifier = Modifier.fillMaxSize()) {
        Column(modifier = Modifier.fillMaxSize()) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(AppTheme.purplePrimary)
                    .statusBarsPadding()
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = { isDrawerOpen = true }) {
                    Icon(Icons.Filled.Menu, contentDescription = "Abrir menú", tint = Color.White)
                }
                Spacer(Modifier.weight(1f))
                Text(
                    "TIMECHECK",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    letterSpacing = 2.sp
                )
                Spacer(Modifier.weight(1f))
                // Hueco simetrico al boton de menu para centrar el titulo.
                Spacer(Modifier.size(48.dp))
            }

            Box(modifier = Modifier.weight(1f)) {
                when (drawerDestination) {
                    DrawerDestination.PROFILE -> ProfileScreen()
                    DrawerDestination.SETTINGS -> SettingsScreen()
                    else -> when (selectedTab) {
                        BottomTab.HOME -> HomeScreen(onShowQR = { showQR = true })
                        BottomTab.ATTENDANCE -> AttendanceScreen()
                        BottomTab.REPORTS -> CategoriesScreen()
                        BottomTab.PROFILE -> ProfileScreen()
                    }
                }
            }

            if (drawerDestination == null || drawerDestination == DrawerDestination.HOME) {
                BottomBar(selectedTab, drawerDestination) { tab ->
                    selectedTab = tab
                    drawerDestination = null
                }
            }
        }

        if (isDrawerOpen) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.5f))
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null
                    ) { isDrawerOpen = false }
            )
            DrawerContent(
                onSelect = { destination ->
                    drawerDestination = if (destination == DrawerDestination.HOME) null else destination
                    isDrawerOpen = false
                },
                onShare = { isDrawerOpen = false },
                onLogout = { isDrawerOpen = false }
            )
        }

        if (showQR) {
            QRCardScreen(onDismiss = { showQR = false })
        }
    }
}

@Composable
private fun BottomBar(
    selectedTab: BottomTab,
    drawerDestination: DrawerDestination?,
    onTabSelected: (BottomTab) -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = Color.White,
        shadowElevation = 8.dp
    ) {
        Row(modifier = Modifier.navigationBarsPadding()) {
            BottomTab.entries.forEach { tab ->
                val isActive = selectedTab == tab && drawerDestination == null
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = null
                        ) { onTabSelected(tab) }
                        .padding(vertical = 8.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        if (isActive) {
                            Box(
                                modifier = Modifier
                                    .width(48.dp)
                                    .height(32.dp)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(AppTheme.purplePrimary.copy(alpha = 0.12f))
                            )
                        }
                        Icon(
                            tab.icon,
                            contentDescription = tab.title,
                            tint = if (isActive) AppTheme.purplePrimary else AppTheme.textSecondary,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                    Text(
                        tab.title,
                        fontSize = 10.sp,
                        fontWeight = if (isActive) FontWeight.SemiBold else FontWeight.Normal,
                        color = if (isActive) AppTheme.purplePrimary else AppTheme.textSecondary
                    )
                }
            }
        }
    }
}
