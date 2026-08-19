package com.example.timecheck.core.persistence

import com.example.timecheck.data.models.AttendanceRecord

/**
 * Cache local de la app.
 * Espejo de Core/Persistence/PersistenceController.swift, donde iOS usa CoreData
 * como respaldo offline de los repositorios.
 *
 * Aqui la implementacion es en memoria: cubre el mismo contrato que consumen los
 * repositorios, de modo que sustituirla por Room o DataStore mas adelante no
 * obliga a tocar la capa de features.
 */
class PersistenceController private constructor() {

    private val attendanceByEmployee = mutableMapOf<String, Map<Int, AttendanceRecord>>()

    /** Guarda la asistencia mensual de un empleado para consultarla sin red. */
    fun saveAttendance(employeeId: String, monthKey: String, records: Map<Int, AttendanceRecord>) {
        attendanceByEmployee[cacheKey(employeeId, monthKey)] = records
    }

    /** Devuelve la asistencia cacheada, o un mapa vacio si no hay nada guardado. */
    fun attendance(employeeId: String, monthKey: String): Map<Int, AttendanceRecord> =
        attendanceByEmployee[cacheKey(employeeId, monthKey)].orEmpty()

    fun clear() = attendanceByEmployee.clear()

    private fun cacheKey(employeeId: String, monthKey: String) = "$employeeId@$monthKey"

    companion object {
        val shared: PersistenceController by lazy { PersistenceController() }

        /** Instancia aislada, util para tests. Equivale al `inMemory` de iOS. */
        fun inMemory(): PersistenceController = PersistenceController()
    }
}
