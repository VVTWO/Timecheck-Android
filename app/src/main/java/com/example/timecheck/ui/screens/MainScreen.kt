package com.example.timecheck.ui.screens

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.timecheck.ui.theme.AppTheme

enum class BottomTab(val title: String, val icon: ImageVector) {
    HOME("Inicio", Icons.Default.Home),
    CATEGORIES("Categoría", Icons.Default.GridView),
    ATTENDANCE("Asistencia", Icons.Default.CheckCircle),
    NOTIFICATIONS("Notificaciones", Icons.Default.Notifications),
    DIRECTORY("Directorio", Icons.Default.People)
}

@Composable
fun MainScreen() {
    var selectedTab by remember { mutableStateOf(BottomTab.HOME) }
    var isDrawerOpen by remember { mutableStateOf(false) }
    var drawerDestination by remember { mutableStateOf<DrawerDestination?>(null) }
    var showQR by remember { mutableStateOf(false) }

    Box(modifier = Modifier.fillMaxSize()) {
        Column(modifier = Modifier.fillMaxSize()) {
            // Toolbar
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(AppTheme.purplePrimary)
                    .statusBarsPadding()
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = { isDrawerOpen = true }) {
                    Icon(Icons.Default.Menu, contentDescription = "Menu", tint = Color.White)
                }
                Spacer(Modifier.weight(1f))
                Text("TIMECHECK", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = Color.White, letterSpacing = 2.sp)
                Spacer(Modifier.weight(1f))
                // Invisible spacer for symmetry
                Spacer(Modifier.size(48.dp))
            }

            // Content
            Box(modifier = Modifier.weight(1f)) {
                when {
                    drawerDestination == DrawerDestination.PROFILE -> ProfileScreen()
                    drawerDestination == DrawerDestination.SETTINGS -> SettingsScreen()
                    else -> when (selectedTab) {
                        BottomTab.HOME -> HomeScreen(onShowQR = { showQR = true })
                        BottomTab.CATEGORIES -> CategoriesScreen()
                        BottomTab.ATTENDANCE -> AttendanceScreen()
                        BottomTab.NOTIFICATIONS -> NotificationsScreen()
                        BottomTab.DIRECTORY -> DirectoryScreen()
                    }
                }
            }

            // Bottom bar (only when showing tab content)
            if (drawerDestination == null || drawerDestination == DrawerDestination.HOME) {
                BottomBar(selectedTab, drawerDestination) { tab ->
                    selectedTab = tab
                    drawerDestination = null
                }
            }
        }

        // Drawer overlay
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
                onSelect = { dest ->
                    drawerDestination = if (dest == DrawerDestination.HOME) null else dest
                    isDrawerOpen = false
                },
                onShare = { isDrawerOpen = false },
                onLogout = { isDrawerOpen = false }
            )
        }

        // QR overlay
        if (showQR) {
            QRCardScreen(onDismiss = { showQR = false })
        }
    }
}

@Composable
private fun BottomBar(selectedTab: BottomTab, drawerDestination: DrawerDestination?, onTabSelected: (BottomTab) -> Unit) {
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
                                    .size(width = 48.dp, height = 32.dp)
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
