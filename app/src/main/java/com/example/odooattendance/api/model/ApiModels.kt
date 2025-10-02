package com.example.odooattendance.api.model

data class AuthRequest(
    val database: String,
    val username: String,
    val password: String
)

data class AuthResponse(
    val uid: Int?,
    val error: String? = null
)

data class OdooSession(
    val uid: Int,
    val username: String,
    val password: String,
    val database: String,
    val serverUrl: String
)