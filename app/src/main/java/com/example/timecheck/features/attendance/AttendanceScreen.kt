package com.example.timecheck.features.attendance

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.material.icons.automirrored.filled.Login
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ChevronLeft
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.HorizontalDivider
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.timecheck.core.theme.AppTheme
import com.example.timecheck.data.models.AttendanceRecord
import com.example.timecheck.data.models.AttendanceStats
import com.example.timecheck.data.models.AttendanceType
import java.time.LocalDate
import java.time.YearMonth

/**
 * Pantalla de asistencia con calendario mensual.
 * Espejo de Features/Attendance/AttendanceView.swift. El mes visible, el dia
 * seleccionado y el resumen los gobierna [AttendanceViewModel].
 */
@Composable
fun AttendanceScreen(viewModel: AttendanceViewModel = viewModel()) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AppTheme.background)
            .verticalScroll(rememberScrollState())
    ) {
        HeaderSection(
            monthName = uiState.monthName,
            stats = uiState.stats,
            onPreviousMonth = { viewModel.changeMonth(-1) },
            onNextMonth = { viewModel.changeMonth(1) }
        )

        Spacer(Modifier.height(20.dp))
        TodayBanner()
        Spacer(Modifier.height(20.dp))

        CalendarCard(
            month = uiState.currentMonth,
            selectedDay = uiState.selectedDay,
            data = uiState.attendanceData,
            onDayClick = viewModel::selectDay
        )

        AnimatedVisibility(
            visible = uiState.selectedDay != null,
            enter = fadeIn() + expandVertically(),
            exit = fadeOut() + shrinkVertically()
        ) {
            uiState.selectedDay?.let { day ->
                DayDetailCard(
                    day = day,
                    monthName = uiState.monthName,
                    record = uiState.selectedRecord,
                    onClose = viewModel::clearSelection
                )
            }
        }

        Spacer(Modifier.height(28.dp))
    }
}

@Composable
private fun HeaderSection(
    monthName: String,
    stats: AttendanceStats,
    onPreviousMonth: () -> Unit,
    onNextMonth: () -> Unit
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
        Column(modifier = Modifier.padding(20.dp)) {
            Row(verticalAlignment = Alignment.Top) {
                Column(modifier = Modifier.weight(1f)) {
                    Text("Asistencia", fontSize = 26.sp, fontWeight = FontWeight.Bold, color = Color.White)
                    Text("Registro mensual", fontSize = 13.sp, color = Color.White.copy(alpha = 0.75f))
                }
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .clip(CircleShape)
                        .background(Color.White.copy(alpha = 0.15f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        Icons.Filled.CalendarMonth,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
            Spacer(Modifier.height(20.dp))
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
            Spacer(Modifier.height(20.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                MonthNavButton(Icons.Filled.ChevronLeft, "Mes anterior", onPreviousMonth)
                Text(
                    monthName,
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    modifier = Modifier.weight(1f),
                    textAlign = TextAlign.Center
                )
                MonthNavButton(Icons.Filled.ChevronRight, "Mes siguiente", onNextMonth)
            }
        }
    }
}

@Composable
private fun MonthNavButton(icon: ImageVector, description: String, onClick: () -> Unit) {
    IconButton(
        onClick = onClick,
        modifier = Modifier
            .size(36.dp)
            .clip(CircleShape)
            .background(Color.White.copy(alpha = 0.2f))
    ) {
        Icon(icon, contentDescription = description, tint = Color.White, modifier = Modifier.size(14.dp))
    }
}

@Composable
private fun PillDivider() {
    Box(Modifier.width(1.dp).height(36.dp).background(Color.White.copy(alpha = 0.25f)))
}

@Composable
private fun TodayBanner() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .shadow(4.dp, RoundedCornerShape(18.dp))
            .clip(RoundedCornerShape(18.dp))
            .background(Color.White)
            .padding(vertical = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        ScheduleItem(Icons.AutoMirrored.Filled.Login, "Entrada", "08:30 AM", AppTheme.purplePrimary, Modifier.weight(1f))
        Box(Modifier.width(1.dp).height(44.dp).background(AppTheme.purpleBorder))
        ScheduleItem(Icons.AutoMirrored.Filled.Logout, "Salida", "--:-- --", AppTheme.textSecondary, Modifier.weight(1f))
    }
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
private fun ScheduleItem(
    icon: ImageVector,
    label: String,
    time: String,
    color: Color,
    modifier: Modifier
) {
    Row(modifier = modifier, horizontalArrangement = Arrangement.Center, verticalAlignment = Alignment.CenterVertically) {
        Icon(icon, contentDescription = null, tint = color, modifier = Modifier.size(28.dp))
        Spacer(Modifier.width(12.dp))
        Column {
            Text(label, fontSize = 11.sp, color = AppTheme.textSecondary)
            Text(time, fontSize = 17.sp, fontWeight = FontWeight.Bold, color = color)
        }
    }
}

@Composable
private fun CalendarCard(
    month: YearMonth,
    selectedDay: Int?,
    data: Map<Int, AttendanceRecord>,
    onDayClick: (Int) -> Unit
) {
    val daysInMonth = month.lengthOfMonth()
    // Domingo = 0 para alinear con la cabecera D L M X J V S.
    val startWeekday = month.atDay(1).dayOfWeek.value % 7
    val today = LocalDate.now()
    val isCurrentMonth = YearMonth.from(today) == month

    Column(
        modifier = Modifier
            .padding(horizontal = 16.dp)
            .shadow(4.dp, RoundedCornerShape(20.dp))
            .clip(RoundedCornerShape(20.dp))
            .background(Color.White)
            .padding(16.dp)
    ) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
            LegendDot(AttendanceType.PRESENT.color, "Asistencia")
            LegendDot(AttendanceType.LATE.color, "Retardo")
            LegendDot(AttendanceType.ABSENT.color, "Falta")
        }
        Spacer(Modifier.height(12.dp))
        HorizontalDivider()
        Spacer(Modifier.height(8.dp))

        Row(modifier = Modifier.fillMaxWidth()) {
            listOf("D", "L", "M", "X", "J", "V", "S").forEach { dayName ->
                Text(
                    dayName,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = AppTheme.textSecondary,
                    modifier = Modifier.weight(1f),
                    textAlign = TextAlign.Center
                )
            }
        }
        Spacer(Modifier.height(4.dp))

        val rows = (startWeekday + daysInMonth + 6) / 7
        for (row in 0 until rows) {
            Row(modifier = Modifier.fillMaxWidth()) {
                for (col in 0..6) {
                    val dayNum = row * 7 + col - startWeekday + 1
                    if (dayNum in 1..daysInMonth) {
                        DayCell(
                            day = dayNum,
                            record = data[dayNum],
                            isSelected = selectedDay == dayNum,
                            isToday = isCurrentMonth && dayNum == today.dayOfMonth,
                            onClick = { onDayClick(dayNum) },
                            modifier = Modifier.weight(1f)
                        )
                    } else {
                        Spacer(Modifier.weight(1f).height(52.dp))
                    }
                }
            }
        }
    }
}

@Composable
private fun DayCell(
    day: Int,
    record: AttendanceRecord?,
    isSelected: Boolean,
    isToday: Boolean,
    onClick: () -> Unit,
    modifier: Modifier
) {
    Box(
        modifier = modifier
            .height(52.dp)
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        // Fondo relleno si esta seleccionado; solo contorno si es hoy.
        val indicator = Modifier.size(40.dp).clip(CircleShape)
        when {
            isSelected -> Box(indicator.background(AppTheme.purplePrimary))
            isToday -> Box(indicator.border(2.dp, AppTheme.purplePrimary, CircleShape))
        }

        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                "$day",
                fontSize = 14.sp,
                fontWeight = if (isToday || isSelected) FontWeight.Bold else FontWeight.Normal,
                color = when {
                    isSelected -> Color.White
                    isToday -> AppTheme.purplePrimary
                    else -> AppTheme.textPrimary
                }
            )
            if (record != null) {
                Box(
                    modifier = Modifier
                        .size(5.dp)
                        .clip(CircleShape)
                        .background(if (isSelected) Color.White else record.type.color)
                )
            } else {
                Spacer(Modifier.size(5.dp))
            }
        }
    }
}

@Composable
private fun LegendDot(color: Color, label: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(modifier = Modifier.size(8.dp).clip(CircleShape).background(color))
        Spacer(Modifier.width(6.dp))
        Text(label, fontSize = 11.sp, color = AppTheme.textSecondary)
    }
}

@Composable
private fun DayDetailCard(
    day: Int,
    monthName: String,
    record: AttendanceRecord?,
    onClose: () -> Unit
) {
    val statusColor = record?.type?.color ?: AppTheme.textSecondary
    val statusLabel = record?.type?.label ?: "📅 Sin registro"
    val isAbsent = record?.type == AttendanceType.ABSENT
    val entryTime = if (isAbsent) "--:--" else record?.entryTime?.takeIf { it.isNotEmpty() } ?: "--:--"
    val exitTime = if (isAbsent) "--:--" else record?.exitTime?.takeIf { it.isNotEmpty() } ?: "--:--"

    Column(
        modifier = Modifier
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .shadow(4.dp, RoundedCornerShape(18.dp))
            .clip(RoundedCornerShape(18.dp))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(statusColor)
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text("Día $day — $monthName", fontSize = 13.sp, color = Color.White.copy(alpha = 0.85f))
                Text(statusLabel, fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Color.White)
            }
            IconButton(onClick = onClose) {
                Icon(
                    Icons.Filled.Close,
                    contentDescription = "Cerrar detalle",
                    tint = Color.White.copy(alpha = 0.7f)
                )
            }
        }
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.White)
                .padding(vertical = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            ScheduleItem(Icons.AutoMirrored.Filled.Login, "Entrada", entryTime, AppTheme.purplePrimary, Modifier.weight(1f))
            Box(Modifier.width(1.dp).height(50.dp).background(AppTheme.purpleBorder))
            ScheduleItem(Icons.AutoMirrored.Filled.Logout, "Salida", exitTime, AppTheme.purpleDark, Modifier.weight(1f))
        }
    }
}
