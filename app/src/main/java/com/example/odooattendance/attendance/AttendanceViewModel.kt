package com.example.odooattendance.attendance

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.odooattendance.api.OdooAttendanceService
import com.example.odooattendance.api.model.Employee
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Locale
import java.util.TimeZone

class AttendanceViewModel : ViewModel() {
    private val attendanceService = OdooAttendanceService.getInstance()
    
    private val _employee = MutableLiveData<Employee>()
    val employee: LiveData<Employee> = _employee
    
    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading
    
    private val _error = MutableLiveData<String?>()
    val error: LiveData<String?> = _error
    
    private val _lastCheckIn = MutableLiveData<String>()
    val lastCheckIn: LiveData<String> = _lastCheckIn
    
    private val _lastCheckOut = MutableLiveData<String>()
    val lastCheckOut: LiveData<String> = _lastCheckOut
    
    private val _workedHours = MutableLiveData<String>()
    val workedHours: LiveData<String> = _workedHours
    
    val isCheckedIn: Boolean
        get() = _employee.value?.attendance_state == "checked_in"
    
    init {
        loadEmployeeData()
    }
    
    fun loadEmployeeData() {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val employee = attendanceService.getCurrentEmployee()
                _employee.value = employee
                updateAttendanceInfo(employee)
            } catch (e: Exception) {
                _error.value = e.message
            } finally {
                _isLoading.value = false
            }
        }
    }
    
    fun onCheckInOutClick() {
        _employee.value?.let { employee ->
            viewModelScope.launch {
                _isLoading.value = true
                try {
                    if (isCheckedIn) {
                        // Check out
                        employee.last_attendance_id?.let { attendanceId ->
                            val record = attendanceService.checkOut(employee.id, attendanceId)
                            _lastCheckOut.value = formatDateTime(record.check_out)
                            _workedHours.value = String.format("%.2f", record.worked_hours ?: 0.0)
                        }
                    } else {
                        // Check in
                        val record = attendanceService.checkIn(employee.id)
                        _lastCheckIn.value = formatDateTime(record.check_in)
                    }
                    // Recargar datos del empleado
                    loadEmployeeData()
                } catch (e: Exception) {
                    _error.value = e.message
                } finally {
                    _isLoading.value = false
                }
            }
        }
    }
    
    private fun updateAttendanceInfo(employee: Employee) {
        _lastCheckIn.value = formatDateTime(employee.last_check_in)
        _lastCheckOut.value = formatDateTime(employee.last_check_out)
        // Las horas trabajadas se actualizarán con el check out
    }
    
    private fun formatDateTime(dateTime: String?): String {
        if (dateTime == null) return "--:--"
        try {
            val utcFormat = SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault())
            utcFormat.timeZone = TimeZone.getTimeZone("UTC")
            
            val localFormat = SimpleDateFormat("HH:mm", Locale.getDefault())
            localFormat.timeZone = TimeZone.getDefault()
            
            val date = utcFormat.parse(dateTime) ?: return "--:--"
            return localFormat.format(date)
        } catch (e: Exception) {
            return "--:--"
        }
    }
}