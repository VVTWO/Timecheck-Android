package com.example.timecheck.ui.screens

import android.graphics.Bitmap
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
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
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.timecheck.ui.theme.AppTheme
import com.google.zxing.BarcodeFormat
import com.google.zxing.qrcode.QRCodeWriter

private fun generateQRBitmap(content: String, size: Int = 512): Bitmap? {
    return try {
        val writer = QRCodeWriter()
        val bitMatrix = writer.encode(content, BarcodeFormat.QR_CODE, size, size)
        val bitmap = Bitmap.createBitmap(size, size, Bitmap.Config.RGB_565)
        for (x in 0 until size) {
            for (y in 0 until size) {
                bitmap.setPixel(x, y, if (bitMatrix[x, y]) android.graphics.Color.BLACK else android.graphics.Color.WHITE)
            }
        }
        bitmap
    } catch (_: Exception) { null }
}

@Composable
fun QRCardScreen(onDismiss: () -> Unit) {
    val name = "MARLEN"
    val lastName = "Miranda Landa"
    val position = "Psicólogo Organizacional"
    val empId = "1151396"
    val validUntil = "17/09/2025"

    val qrBitmap = remember {
        generateQRBitmap("ID:$empId|NOMBRE:$name $lastName|PUESTO:$position|VIGENCIA:$validUntil")
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black.copy(alpha = 0.7f))
            .clickable(onClick = onDismiss),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .padding(horizontal = 24.dp)
                .clickable(enabled = false) {},
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Avatar on top
            Box(
                modifier = Modifier
                    .size(116.dp)
                    .border(3.dp, Brush.linearGradient(listOf(AppTheme.purpleLight, AppTheme.purpleDark)), CircleShape)
                    .padding(4.dp)
                    .clip(CircleShape)
                    .shadow(12.dp, CircleShape)
                    .background(Color.White),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Default.Person, contentDescription = null, modifier = Modifier.size(60.dp), tint = AppTheme.purplePrimary)
            }

            Spacer(Modifier.height(-55.dp)) // overlap

            Column(
                modifier = Modifier
                    .offset(y = (-5).dp)
                    .shadow(24.dp, RoundedCornerShape(24.dp))
                    .clip(RoundedCornerShape(24.dp))
            ) {
                // Purple header
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(220.dp)
                        .background(Brush.linearGradient(listOf(AppTheme.purpleDark, AppTheme.purplePrimary))),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Spacer(Modifier.height(64.dp))
                        Text(name, fontSize = 32.sp, fontWeight = FontWeight.Bold, color = Color.White, letterSpacing = 2.sp)
                        Text(lastName, fontSize = 16.sp, color = Color.White.copy(alpha = 0.85f))
                        Spacer(Modifier.height(8.dp))
                        Surface(shape = CircleShape, color = Color.White) {
                            Text(position, fontSize = 12.sp, fontWeight = FontWeight.Medium, color = AppTheme.purplePrimary, modifier = Modifier.padding(horizontal = 14.dp, vertical = 5.dp))
                        }
                    }
                }

                // White body
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color.White)
                        .padding(horizontal = 20.dp, vertical = 20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    // QR
                    if (qrBitmap != null) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .aspectRatio(1f)
                                .padding(horizontal = 8.dp)
                                .clip(RoundedCornerShape(16.dp))
                                .border(1.5.dp, AppTheme.purpleBorder, RoundedCornerShape(16.dp))
                                .background(AppTheme.purpleSurface.copy(alpha = 0.4f))
                                .padding(16.dp)
                        ) {
                            Image(
                                bitmap = qrBitmap.asImageBitmap(),
                                contentDescription = "QR Code",
                                modifier = Modifier.fillMaxSize(),
                                contentScale = ContentScale.Fit
                            )
                        }
                    }
                    Spacer(Modifier.height(12.dp))
                    Text("Escanea para verificar identidad", fontSize = 11.sp, color = AppTheme.textSecondary)
                    Spacer(Modifier.height(20.dp))

                    // Info chips
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        InfoChip(Icons.Default.Badge, "ID: $empId", AppTheme.purplePrimary, Modifier.weight(1f))
                        InfoChip(Icons.Default.CalendarMonth, validUntil, Color(0xFF4CAF50), Modifier.weight(1f))
                    }
                    Spacer(Modifier.height(20.dp))

                    // Close button
                    Surface(
                        onClick = onDismiss,
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        color = Color(0xFFF0EBF8)
                    ) {
                        Row(
                            modifier = Modifier.padding(vertical = 12.dp),
                            horizontalArrangement = Arrangement.Center,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(Icons.Default.Close, contentDescription = null, tint = AppTheme.textSecondary, modifier = Modifier.size(13.dp))
                            Spacer(Modifier.width(8.dp))
                            Text("Cerrar", fontSize = 14.sp, fontWeight = FontWeight.SemiBold, color = AppTheme.textSecondary)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun InfoChip(icon: ImageVector, value: String, color: Color, modifier: Modifier) {
    Row(
        modifier = modifier
            .clip(RoundedCornerShape(10.dp))
            .background(color.copy(alpha = 0.08f))
            .border(1.dp, color.copy(alpha = 0.2f), RoundedCornerShape(10.dp))
            .padding(horizontal = 12.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icon, contentDescription = null, tint = color, modifier = Modifier.size(13.dp))
        Spacer(Modifier.width(6.dp))
        Text(value, fontSize = 12.sp, fontWeight = FontWeight.SemiBold, color = AppTheme.textPrimary)
    }
}
