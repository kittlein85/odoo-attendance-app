package com.example.odooattendance.api.model

data class Employee(
    val id: Int,
    val name: String,
    val attendance_state: String? = null,
    val last_attendance_id: Int? = null,
    val last_check_in: String? = null,
    val last_check_out: String? = null
)

data class AttendanceRecord(
    val id: Int? = null,
    val employee_id: Int,
    val check_in: String,
    val check_out: String? = null,
    val worked_hours: Double? = null
)