package com.example.timecheck.data.models

import androidx.compose.ui.graphics.Color
import com.example.timecheck.core.extensions.colorFromHex

/**
 * Registro de asistencia de un dia.
 * Espejo de Data/Models/AttendanceRecord.swift.
 */
data class AttendanceRecord(
    val type: AttendanceType,
    val entryTime: String,
    val exitTime: String
)

/**
 * Resumen de asistencia del mes.
 * En iOS esto es la tupla `(present:late:absent:)` que devuelven los ViewModels;
 * aqui se modela como tipo con nombre para que la UI no dependa del orden.
 */
data class AttendanceStats(
    val present: Int = 0,
    val late: Int = 0,
    val absent: Int = 0
) {
    companion object {
        /** Calcula el resumen a partir de los registros del mes. */
        fun from(records: Collection<AttendanceRecord>): AttendanceStats = AttendanceStats(
            present = records.count { it.type == AttendanceType.PRESENT },
            late = records.count { it.type == AttendanceType.LATE },
            absent = records.count { it.type == AttendanceType.ABSENT }
        )
    }
}

enum class AttendanceType {
    PRESENT,
    LATE,
    ABSENT;

    val color: Color
        get() = when (this) {
            PRESENT -> colorFromHex("#4CAF50")
            LATE -> colorFromHex("#FF9800")
            ABSENT -> colorFromHex("#F44336")
        }

    val label: String
        get() = when (this) {
            PRESENT -> "✅ Asistencia correcta"
            LATE -> "⚠️ Retardo"
            ABSENT -> "❌ Falta"
        }
}
