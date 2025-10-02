package com.example.odooattendance.api

import android.util.Log
import com.example.odooattendance.api.model.AttendanceRecord
import com.example.odooattendance.api.model.Employee
import org.apache.xmlrpc.client.XmlRpcClient
import org.apache.xmlrpc.client.XmlRpcClientConfigImpl
import java.net.URL
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone
import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException
import kotlin.coroutines.suspendCoroutine

class OdooAttendanceService {
    private val client = OdooApiClient.getInstance()
    
    suspend fun getCurrentEmployee(): Employee = suspendCoroutine { continuation ->
        try {
            val session = client.getSession() ?: throw Exception("No active session")
            
            val xmlrpc = XmlRpcClient()
            val config = XmlRpcClientConfigImpl()
            config.serverURL = URL(OdooConfig.getObjectEndpoint())
            xmlrpc.setConfig(config)
            
            // Buscar el empleado asociado al usuario actual
            val params = arrayOf<Any>(
                session.database,
                session.uid,
                session.password,
                "hr.employee",
                "search_read",
                listOf(listOf(arrayOf("user_id", "=", session.uid))),
                mapOf(
                    "fields" to listOf(
                        "id",
                        "name",
                        "attendance_state",
                        "last_attendance_id",
                        "last_check_in",
                        "last_check_out"
                    )
                )
            )
            
            val result = xmlrpc.execute("execute_kw", params)
            
            @Suppress("UNCHECKED_CAST")
            val employees = result as? Array<Map<String, Any>> 
                ?: throw Exception("Invalid response format")
            
            if (employees.isEmpty()) {
                throw Exception("No employee record found for this user")
            }
            
            val employeeData = employees[0]
            continuation.resume(Employee(
                id = employeeData["id"] as Int,
                name = employeeData["name"] as String,
                attendance_state = employeeData["attendance_state"] as? String,
                last_attendance_id = employeeData["last_attendance_id"] as? Int,
                last_check_in = employeeData["last_check_in"] as? String,
                last_check_out = employeeData["last_check_out"] as? String
            ))
            
        } catch (e: Exception) {
            Log.e("OdooAttendanceService", "Error getting employee", e)
            continuation.resumeWithException(e)
        }
    }
    
    suspend fun checkIn(employeeId: Int): AttendanceRecord = suspendCoroutine { continuation ->
        try {
            val session = client.getSession() ?: throw Exception("No active session")
            
            val xmlrpc = XmlRpcClient()
            val config = XmlRpcClientConfigImpl()
            config.serverURL = URL(OdooConfig.getObjectEndpoint())
            xmlrpc.setConfig(config)
            
            val checkInTime = getCurrentDateTime()
            
            val params = arrayOf<Any>(
                session.database,
                session.uid,
                session.password,
                "hr.attendance",
                "create",
                listOf(mapOf(
                    "employee_id" to employeeId,
                    "check_in" to checkInTime
                ))
            )
            
            val result = xmlrpc.execute("execute_kw", params) as Int
            
            continuation.resume(AttendanceRecord(
                id = result,
                employee_id = employeeId,
                check_in = checkInTime
            ))
            
        } catch (e: Exception) {
            Log.e("OdooAttendanceService", "Error during check in", e)
            continuation.resumeWithException(e)
        }
    }
    
    suspend fun checkOut(employeeId: Int, attendanceId: Int): AttendanceRecord = suspendCoroutine { continuation ->
        try {
            val session = client.getSession() ?: throw Exception("No active session")
            
            val xmlrpc = XmlRpcClient()
            val config = XmlRpcClientConfigImpl()
            config.serverURL = URL(OdooConfig.getObjectEndpoint())
            xmlrpc.setConfig(config)
            
            val checkOutTime = getCurrentDateTime()
            
            val params = arrayOf<Any>(
                session.database,
                session.uid,
                session.password,
                "hr.attendance",
                "write",
                listOf(attendanceId),
                mapOf("check_out" to checkOutTime)
            )
            
            xmlrpc.execute("execute_kw", params)
            
            // Obtener el registro actualizado
            val readParams = arrayOf<Any>(
                session.database,
                session.uid,
                session.password,
                "hr.attendance",
                "read",
                listOf(attendanceId),
                mapOf("fields" to listOf("employee_id", "check_in", "check_out", "worked_hours"))
            )
            
            @Suppress("UNCHECKED_CAST")
            val result = xmlrpc.execute("execute_kw", readParams) as Array<Map<String, Any>>
            val record = result[0]
            
            continuation.resume(AttendanceRecord(
                id = attendanceId,
                employee_id = employeeId,
                check_in = record["check_in"] as String,
                check_out = record["check_out"] as String,
                worked_hours = record["worked_hours"] as Double
            ))
            
        } catch (e: Exception) {
            Log.e("OdooAttendanceService", "Error during check out", e)
            continuation.resumeWithException(e)
        }
    }
    
    private fun getCurrentDateTime(): String {
        val sdf = SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault())
        sdf.timeZone = TimeZone.getTimeZone("UTC")
        return sdf.format(Date())
    }
    
    companion object {
        @Volatile
        private var instance: OdooAttendanceService? = null
        
        fun getInstance(): OdooAttendanceService {
            return instance ?: synchronized(this) {
                instance ?: OdooAttendanceService().also { instance = it }
            }
        }
    }
}