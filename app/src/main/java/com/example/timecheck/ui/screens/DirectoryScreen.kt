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
import com.example.timecheck.models.Employee
import com.example.timecheck.ui.theme.AppTheme

private val departments = listOf("Todos", "Tecnología", "RRHH", "Marketing", "Finanzas", "Operaciones")

private val employees = listOf(
    Employee("Ana García", "Desarrolladora iOS", "Tecnología", true, "A", AppTheme.purplePrimary),
    Employee("Carlos Ruiz", "Diseñador UX", "Tecnología", true, "C", AppTheme.purpleLight),
    Employee("María López", "Psicólogo Organizacional", "RRHH", false, "M", AppTheme.orangePrimary),
    Employee("Luis Martín", "Gerente de Marketing", "Marketing", true, "L", Color(0xFFE53E3E)),
    Employee("Sofia Chen", "Analista Financiero", "Finanzas", false, "S", Color(0xFF4CAF50)),
    Employee("Pedro Sánchez", "Director de Operaciones", "Operaciones", true, "P", AppTheme.purpleDark),
    Employee("Elena Vega", "Reclutadora Senior", "RRHH", true, "E", Color(0xFFFF9800)),
    Employee("Roberto Kim", "Backend Developer", "Tecnología", false, "R", AppTheme.purplePrimary),
    Employee("Laura Torres", "Contadora", "Finanzas", false, "L", Color(0xFF4CAF50)),
    Employee("Diego Flores", "Especialista en Marketing", "Marketing", true, "D", Color(0xFFE53E3E)),
    Employee("Valeria Mora", "Coordinadora de RRHH", "RRHH", true, "V", AppTheme.orangePrimary),
    Employee("Andrés Núñez", "Supervisor de Operaciones", "Operaciones", false, "A", AppTheme.purpleDark),
)

@Composable
fun DirectoryScreen() {
    var searchText by remember { mutableStateOf("") }
    var selectedDept by remember { mutableStateOf("Todos") }

    val filtered = employees.filter { emp ->
        val matchesDept = selectedDept == "Todos" || emp.department == selectedDept
        val matchesSearch = searchText.isEmpty() || emp.name.contains(searchText, true) || emp.position.contains(searchText, true)
        matchesDept && matchesSearch
    }
    val onlineCount = employees.count { it.isOnline }

    Column(modifier = Modifier.fillMaxSize().background(AppTheme.background)) {
        // Header
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Brush.linearGradient(listOf(AppTheme.purpleDark, AppTheme.purplePrimary, AppTheme.purpleLight)))
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Row(verticalAlignment = Alignment.Top) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Directorio", fontSize = 26.sp, fontWeight = FontWeight.Bold, color = Color.White)
                        Text("${employees.size} colaboradores", fontSize = 13.sp, color = Color.White.copy(alpha = 0.75f))
                    }
                    Box(
                        modifier = Modifier.size(44.dp).clip(CircleShape).background(Color.White.copy(alpha = 0.2f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Default.PersonAdd, contentDescription = null, tint = Color.White, modifier = Modifier.size(18.dp))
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
                    DirStatPill("$onlineCount", "En línea", Icons.Default.Circle, Color(0xFFA5D6A7), Modifier.weight(1f))
                    Box(Modifier.width(1.dp).height(36.dp).background(Color.White.copy(alpha = 0.25f)))
                    DirStatPill("${employees.size - onlineCount}", "Desconectados", Icons.Default.Circle, Color(0xFFEF9A9A), Modifier.weight(1f))
                    Box(Modifier.width(1.dp).height(36.dp).background(Color.White.copy(alpha = 0.25f)))
                    DirStatPill("${departments.size - 1}", "Departamentos", Icons.Default.Business, Color(0xFFFFCC80), Modifier.weight(1f))
                }
                Spacer(Modifier.height(16.dp))
                // Search
                OutlinedTextField(
                    value = searchText,
                    onValueChange = { searchText = it },
                    placeholder = { Text("Buscar por nombre o puesto...", fontSize = 15.sp) },
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = AppTheme.textSecondary) },
                    trailingIcon = {
                        if (searchText.isNotEmpty()) {
                            IconButton(onClick = { searchText = "" }) {
                                Icon(Icons.Default.Close, contentDescription = null, tint = AppTheme.textSecondary)
                            }
                        }
                    },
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
            items(departments) { dept ->
                val isActive = selectedDept == dept
                val count = if (dept == "Todos") employees.size else employees.count { it.department == dept }
                Surface(
                    onClick = { selectedDept = dept },
                    shape = CircleShape,
                    color = if (isActive) AppTheme.purplePrimary else Color.White,
                    shadowElevation = 2.dp
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(dept, fontSize = 13.sp, fontWeight = FontWeight.Medium, color = if (isActive) Color.White else AppTheme.purplePrimary)
                        Spacer(Modifier.width(6.dp))
                        Box(
                            modifier = Modifier.size(18.dp).clip(CircleShape).background(if (isActive) Color.White else AppTheme.purplePrimary.copy(alpha = 0.5f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Text("$count", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = if (isActive) AppTheme.purplePrimary else Color.White)
                        }
                    }
                }
            }
        }

        // List
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp)
        ) {
            if (filtered.isEmpty()) {
                Column(
                    modifier = Modifier.fillMaxWidth().padding(vertical = 60.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(Icons.Default.PersonOff, contentDescription = null, modifier = Modifier.size(48.dp), tint = AppTheme.purplePrimary.copy(alpha = 0.3f))
                    Spacer(Modifier.height(16.dp))
                    Text("Sin resultados", fontSize = 16.sp, fontWeight = FontWeight.SemiBold, color = AppTheme.textSecondary)
                    Text("Intenta con otro nombre o departamento", fontSize = 13.sp, color = AppTheme.textSecondary.copy(alpha = 0.7f))
                }
            } else {
                filtered.forEach { emp ->
                    EmployeeCard(emp)
                    Spacer(Modifier.height(10.dp))
                }
            }
            Spacer(Modifier.height(16.dp))
        }
    }
}

@Composable
private fun DirStatPill(value: String, label: String, icon: ImageVector, color: Color, modifier: Modifier) {
    Row(modifier = modifier, horizontalArrangement = Arrangement.Center, verticalAlignment = Alignment.CenterVertically) {
        Icon(icon, contentDescription = null, tint = color, modifier = Modifier.size(if (icon == Icons.Default.Circle) 10.dp else 14.dp))
        Spacer(Modifier.width(8.dp))
        Column {
            Text(value, fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color.White)
            Text(label, fontSize = 10.sp, color = Color.White.copy(alpha = 0.7f))
        }
    }
}

@Composable
private fun EmployeeCard(emp: Employee) {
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
        // Avatar
        Box {
            Box(
                modifier = Modifier
                    .size(54.dp)
                    .clip(CircleShape)
                    .background(Brush.linearGradient(listOf(emp.avatarColor, emp.avatarColor.copy(alpha = 0.7f)))),
                contentAlignment = Alignment.Center
            ) {
                Text(emp.initial, fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color.White)
            }
            Box(
                modifier = Modifier
                    .size(13.dp)
                    .align(Alignment.BottomEnd)
                    .clip(CircleShape)
                    .background(Color.White)
                    .padding(2.dp)
                    .clip(CircleShape)
                    .background(if (emp.isOnline) Color(0xFF4CAF50) else Color(0xFFBDBDBD))
            )
        }
        Spacer(Modifier.width(16.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(emp.name, fontSize = 15.sp, fontWeight = FontWeight.Bold, color = AppTheme.textPrimary)
            Text(emp.position, fontSize = 12.sp, color = AppTheme.textSecondary, maxLines = 1)
            Spacer(Modifier.height(4.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Surface(shape = CircleShape, color = emp.avatarColor.copy(alpha = 0.1f)) {
                    Text(emp.department, fontSize = 11.sp, fontWeight = FontWeight.Medium, color = emp.avatarColor, modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp))
                }
                Spacer(Modifier.width(6.dp))
                Box(modifier = Modifier.size(6.dp).clip(CircleShape).background(if (emp.isOnline) Color(0xFF4CAF50) else Color(0xFFBDBDBD)))
                Spacer(Modifier.width(3.dp))
                Text(
                    if (emp.isOnline) "En línea" else "Desconectado",
                    fontSize = 10.sp,
                    color = if (emp.isOnline) Color(0xFF4CAF50) else AppTheme.textSecondary
                )
            }
        }
        Icon(Icons.Default.ChevronRight, contentDescription = null, tint = AppTheme.purplePrimary.copy(alpha = 0.4f), modifier = Modifier.size(12.dp))
    }
}
