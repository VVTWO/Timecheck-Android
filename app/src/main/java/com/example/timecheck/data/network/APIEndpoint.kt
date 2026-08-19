package com.example.timecheck.data.network

/**
 * Endpoints del backend de TimeCheck.
 * Espejo de Data/Network/APIEndpoint.swift.
 */
sealed class APIEndpoint(val path: String) {
    class Attendance(employeeId: String) : APIEndpoint("/attendance/$employeeId")
    data object AttendanceCheckIn : APIEndpoint("/attendance/checkin")
    data object AttendanceCheckOut : APIEndpoint("/attendance/checkout")
    class UserProfile(id: String) : APIEndpoint("/users/$id")
    class Notifications(userId: String) : APIEndpoint("/notifications/$userId")
}
