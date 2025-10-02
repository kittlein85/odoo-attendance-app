package com.example.odooattendance.login

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class LoginViewModel : ViewModel() {
    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    private val _loginError = MutableLiveData<String?>()
    val loginError: LiveData<String?> = _loginError

    var serverUrl = MutableLiveData<String>()
    var database = MutableLiveData<String>()
    var username = MutableLiveData<String>()
    var password = MutableLiveData<String>()

    private val _loginSuccess = MutableLiveData<Boolean>()
    val loginSuccess: LiveData<Boolean> = _loginSuccess

    private val odooApiClient = OdooApiClient.getInstance()

    fun onLoginClick() {
        if (validateInputs()) {
            _isLoading.value = true
            viewModelScope.launch {
                try {
                    val response = odooApiClient.authenticate(
                        serverUrl = serverUrl.value!!,
                        database = database.value!!,
                        username = username.value!!,
                        password = password.value!!
                    )
                    
                    if (response.uid != null) {
                        _loginSuccess.value = true
                    } else {
                        _loginError.value = response.error ?: "Authentication failed"
                    }
                } catch (e: Exception) {
                    _loginError.value = e.message ?: "Connection error"
                } finally {
                    _isLoading.value = false
                }
            }
        }
    }

    private fun validateInputs(): Boolean {
        if (serverUrl.value.isNullOrEmpty() ||
            database.value.isNullOrEmpty() || 
            username.value.isNullOrEmpty() || 
            password.value.isNullOrEmpty()) {
            _loginError.value = "Please fill all fields"
            return false
        }
        
        // Validar formato de URL
        if (!serverUrl.value!!.startsWith("http://") && !serverUrl.value!!.startsWith("https://")) {
            _loginError.value = "Server URL must start with http:// or https://"
            return false
        }
        
        return true
    }
}