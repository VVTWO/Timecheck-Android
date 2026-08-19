package com.example.timecheck.ui.screens

import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.timecheck.models.AttendanceRecord
import com.example.timecheck.models.AttendanceType
import com.example.timecheck.ui.theme.AppTheme
import java.text.SimpleDateFormat
import java.util.*

private val attendanceData = mapOf(
    1 to AttendanceRecord(AttendanceType.PRESENT, "8:00 AM", "5:00 PM"),
    2 to AttendanceRecord(AttendanceType.PRESENT, "7:58 AM", "5:02 PM"),
    3 to AttendanceRecord(AttendanceType.LATE, "8:15 AM", "5:00 PM"),
    4 to AttendanceRecord(AttendanceType.PRESENT, "8:02 AM", "5:05 PM"),
    5 to AttendanceRecord(AttendanceType.PRESENT, "7:55 AM", "4:58 PM"),
    8 to AttendanceRecord(AttendanceType.PRESENT, "8:00 AM", "5:00 PM"),
    9 to AttendanceRecord(AttendanceType.PRESENT, "7:59 AM", "5:01 PM"),
    10 to AttendanceRecord(AttendanceType.LATE, "8:12 AM", "5:00 PM"),
    11 to AttendanceRecord(AttendanceType.PRESENT, "8:00 AM", "5:00 PM"),
    12 to AttendanceRecord(AttendanceType.PRESENT, "7:57 AM", "4:59 PM"),
    15 to AttendanceRecord(AttendanceType.PRESENT, "8:03 AM", "5:02 PM"),
    16 to AttendanceRecord(AttendanceType.ABSENT, "", ""),
    17 to AttendanceRecord(AttendanceType.PRESENT, "8:00 AM", "5:00 PM"),
    18 to AttendanceRecord(AttendanceType.PRESENT, "7:58 AM", "5:01 PM"),
    19 to AttendanceRecord(AttendanceType.PRESENT, "8:01 AM", "5:00 PM"),
    22 to AttendanceRecord(AttendanceType.PRESENT, "7:59 AM", "5:02 PM"),
    23 to AttendanceRecord(AttendanceType.LATE, "8:18 AM", "5:00 PM"),
    24 to AttendanceRecord(AttendanceType.PRESENT, "8:00 AM", "5:00 PM"),
    26 to AttendanceRecord(AttendanceType.PRESENT, "8:02 AM", "5:01 PM"),
    29 to AttendanceRecord(AttendanceType.PRESENT, "8:00 AM", "5:00 PM"),
    30 to AttendanceRecord(AttendanceType.PRESENT, "7:58 AM", "5:02 PM"),
    31 to AttendanceRecord(AttendanceType.PRESENT, "8:01 AM", "5:00 PM"),
)

@Composable
fun AttendanceScreen() {
    var currentMonth by remember { mutableStateOf(Calendar.getInstance()) }
    var selectedDay by remember { mutableIntStateOf(-1) }

    val stats = attendanceData.values.let { records ->
        Triple(
            records.count { it.type == AttendanceType.PRESENT },
            records.count { it.type == AttendanceType.LATE },
            records.count { it.type == AttendanceType.ABSENT }
        )
    }

    val monthName = remember(currentMonth.timeInMillis) {
        val sdf = SimpleDateFormat("MMMM yyyy", Locale("es", "MX"))
        sdf.format(currentMonth.time).replaceFirstChar { it.uppercase() }
    }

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
            Column(modifier = Modifier.padding(20.dp)) {
                Row(verticalAlignment = Alignment.Top) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Asistencia", fontSize = 26.sp, fontWeight = FontWeight.Bold, color = Color.White)
                        Text("Registro mensual", fontSize = 13.sp, color = Color.White.copy(alpha = 0.75f))
                    }
                    Box(
                        modifier = Modifier.size(44.dp).clip(CircleShape).background(Color.White.copy(alpha = 0.15f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Default.CalendarMonth, contentDescription = null, tint = Color.White, modifier = Modifier.size(18.dp))
                    }
                }
                Spacer(Modifier.height(20.dp))
                // Stats
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(14.dp))
                        .background(Color.White.copy(alpha = 0.12f))
                        .padding(vertical = 14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    AttStatPill("${stats.first}", "Asistencias", Icons.Default.CheckCircle, Color(0xFFA5D6A7), Modifier.weight(1f))
                    Box(Modifier.width(1.dp).height(36.dp).background(Color.White.copy(alpha = 0.25f)))
                    AttStatPill("${stats.second}", "Retardos", Icons.Default.Warning, Color(0xFFFFCC80), Modifier.weight(1f))
                    Box(Modifier.width(1.dp).height(36.dp).background(Color.White.copy(alpha = 0.25f)))
                    AttStatPill("${stats.third}", "Faltas", Icons.Default.Cancel, Color(0xFFEF9A9A), Modifier.weight(1f))
                }
                Spacer(Modifier.height(20.dp))
                // Month navigation
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(
                        onClick = {
                            currentMonth = (currentMonth.clone() as Calendar).apply { add(Calendar.MONTH, -1) }
                            selectedDay = -1
                        },
                        modifier = Modifier.size(36.dp).clip(CircleShape).background(Color.White.copy(alpha = 0.2f))
                    ) {
                        Icon(Icons.Default.ChevronLeft, contentDescription = null, tint = Color.White, modifier = Modifier.size(14.dp))
                    }
                    Text(monthName, fontSize = 17.sp, fontWeight = FontWeight.Bold, color = Color.White, modifier = Modifier.weight(1f), textAlign = TextAlign.Center)
                    IconButton(
                        onClick = {
                            currentMonth = (currentMonth.clone() as Calendar).apply { add(Calendar.MONTH, 1) }
                            selectedDay = -1
                        },
                        modifier = Modifier.size(36.dp).clip(CircleShape).background(Color.White.copy(alpha = 0.2f))
                    ) {
                        Icon(Icons.Default.ChevronRight, contentDescription = null, tint = Color.White, modifier = Modifier.size(14.dp))
                    }
                }
            }
        }

        Spacer(Modifier.height(20.dp))

        // Today banner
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
            ScheduleItem(Icons.Default.Login, "Entrada", "08:30 AM", AppTheme.purplePrimary, Modifier.weight(1f))
            Box(Modifier.width(1.dp).height(44.dp).background(AppTheme.purpleBorder))
            ScheduleItem(Icons.Default.Logout, "Salida", "--:-- --", AppTheme.textSecondary, Modifier.weight(1f))
        }

        Spacer(Modifier.height(20.dp))

        // Calendar card
        CalendarCard(currentMonth, selectedDay, attendanceData) { day ->
            selectedDay = if (selectedDay == day) -1 else day
        }

        // Day detail
        AnimatedVisibility(
            visible = selectedDay > 0,
            enter = fadeIn() + expandVertically(),
            exit = fadeOut() + shrinkVertically()
        ) {
            if (selectedDay > 0) {
                DayDetailCard(selectedDay, monthName, attendanceData[selectedDay]) {
                    selectedDay = -1
                }
            }
        }

        Spacer(Modifier.height(28.dp))
    }
}

@Composable
private fun AttStatPill(value: String, label: String, icon: ImageVector, color: Color, modifier: Modifier) {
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
private fun ScheduleItem(icon: ImageVector, label: String, time: String, color: Color, modifier: Modifier) {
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
    currentMonth: Calendar,
    selectedDay: Int,
    data: Map<Int, AttendanceRecord>,
    onDayClick: (Int) -> Unit
) {
    val cal = currentMonth.clone() as Calendar
    cal.set(Calendar.DAY_OF_MONTH, 1)
    val daysInMonth = cal.getActualMaximum(Calendar.DAY_OF_MONTH)
    val startWeekday = (cal.get(Calendar.DAY_OF_WEEK) - 1) % 7 // Sunday = 0
    val today = Calendar.getInstance().get(Calendar.DAY_OF_MONTH)
    val isCurrentMonth = Calendar.getInstance().let {
        it.get(Calendar.MONTH) == currentMonth.get(Calendar.MONTH) && it.get(Calendar.YEAR) == currentMonth.get(Calendar.YEAR)
    }

    Column(
        modifier = Modifier
            .padding(horizontal = 16.dp)
            .shadow(4.dp, RoundedCornerShape(20.dp))
            .clip(RoundedCornerShape(20.dp))
            .background(Color.White)
            .padding(16.dp)
    ) {
        // Legend
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
            LegendDot(Color(0xFF4CAF50), "Asistencia")
            LegendDot(Color(0xFFFF9800), "Retardo")
            LegendDot(Color(0xFFF44336), "Falta")
        }
        Spacer(Modifier.height(12.dp))
        HorizontalDivider()
        Spacer(Modifier.height(8.dp))

        // Day names
        val dayNames = listOf("D", "L", "M", "X", "J", "V", "S")
        Row(modifier = Modifier.fillMaxWidth()) {
            dayNames.forEach { d ->
                Text(d, fontSize = 13.sp, fontWeight = FontWeight.SemiBold, color = AppTheme.textSecondary, modifier = Modifier.weight(1f), textAlign = TextAlign.Center)
            }
        }
        Spacer(Modifier.height(4.dp))

        // Days grid
        val totalCells = startWeekday + daysInMonth
        val rows = (totalCells + 6) / 7
        for (row in 0 until rows) {
            Row(modifier = Modifier.fillMaxWidth()) {
                for (col in 0..6) {
                    val dayNum = row * 7 + col - startWeekday + 1
                    if (dayNum in 1..daysInMonth) {
                        val record = data[dayNum]
                        val isSelected = selectedDay == dayNum
                        val isToday = dayNum == today && isCurrentMonth
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .height(52.dp)
                                .clickable { onDayClick(dayNum) },
                            contentAlignment = Alignment.Center
                        ) {
                            if (isSelected) {
                                Box(modifier = Modifier.size(40.dp).clip(CircleShape).background(AppTheme.purplePrimary))
                            } else if (isToday) {
                                Box(modifier = Modifier.size(40.dp).clip(CircleShape).background(Color.Transparent).then(
                                    Modifier.background(Color.Transparent)
                                )) {
                                    Box(modifier = Modifier.matchParentSize().clip(CircleShape).background(Color.Transparent)) // border
                                }
                                // Draw border
                                Box(
                                    modifier = Modifier
                                        .size(40.dp)
                                        .clip(CircleShape)
                                        .background(Color.Transparent)
                                ) {
                                    Surface(
                                        modifier = Modifier.size(40.dp),
                                        shape = CircleShape,
                                        color = Color.Transparent,
                                        border = androidx.compose.foundation.BorderStroke(2.dp, AppTheme.purplePrimary)
                                    ) {}
                                }
                            }
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text(
                                    "$dayNum",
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
                    } else {
                        Spacer(Modifier.weight(1f).height(52.dp))
                    }
                }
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
private fun DayDetailCard(day: Int, monthName: String, record: AttendanceRecord?, onClose: () -> Unit) {
    val statusColor = record?.type?.color ?: AppTheme.textSecondary
    val statusLabel = record?.type?.label ?: "📅 Sin registro"

    Column(
        modifier = Modifier
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .shadow(4.dp, RoundedCornerShape(18.dp))
            .clip(RoundedCornerShape(18.dp))
    ) {
        // Header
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
                Icon(Icons.Default.Close, contentDescription = null, tint = Color.White.copy(alpha = 0.7f))
            }
        }
        // Times
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.White)
                .padding(vertical = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            val entryTime = if (record?.type == AttendanceType.ABSENT) "--:--" else (record?.entryTime ?: "--:--")
            val exitTime = if (record?.type == AttendanceType.ABSENT) "--:--" else (record?.exitTime ?: "--:--")
            ScheduleItem(Icons.Default.Login, "Entrada", entryTime, AppTheme.purplePrimary, Modifier.weight(1f))
            Box(Modifier.width(1.dp).height(50.dp).background(AppTheme.purpleBorder))
            ScheduleItem(Icons.Default.Logout, "Salida", exitTime, AppTheme.purpleDark, Modifier.weight(1f))
        }
    }
}
