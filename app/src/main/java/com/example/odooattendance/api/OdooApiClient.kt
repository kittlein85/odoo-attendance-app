package com.example.odooattendance.api

import android.util.Log
import com.example.odooattendance.api.model.AuthResponse
import com.example.odooattendance.api.model.OdooSession
import org.apache.xmlrpc.client.XmlRpcClient
import org.apache.xmlrpc.client.XmlRpcClientConfigImpl
import java.net.URL
import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException
import kotlin.coroutines.suspendCoroutine

class OdooApiClient {
    private var session: OdooSession? = null
    
    suspend fun authenticate(serverUrl: String, database: String, username: String, password: String): AuthResponse {
        return suspendCoroutine { continuation ->
            try {
                OdooConfig.configure(serverUrl, database)
                
                val client = XmlRpcClient()
                val config = XmlRpcClientConfigImpl()
                config.serverURL = URL(OdooConfig.getXmlRpcUrl())
                client.setConfig(config)
                
                val params = arrayOf<Any>(
                    database,
                    username,
                    password,
                    emptyMap<String, Any>()
                )
                
                val result = client.execute("authenticate", params)
                
                when (result) {
                    is Boolean -> {
                        if (!result) {
                            continuation.resume(AuthResponse(null, "Authentication failed"))
                        } else {
                            continuation.resume(AuthResponse(null, "Unexpected response"))
                        }
                    }
                    is Int -> {
                        session = OdooSession(result, username, password, database, serverUrl)
                        continuation.resume(AuthResponse(result))
                    }
                    else -> {
                        continuation.resume(AuthResponse(null, "Invalid response type"))
                    }
                }
            } catch (e: Exception) {
                Log.e("OdooApiClient", "Authentication error", e)
                continuation.resumeWithException(e)
            }
        }
    }
    
    fun getSession(): OdooSession? = session
    
    fun clearSession() {
        session = null
    }
    
    companion object {
        @Volatile
        private var instance: OdooApiClient? = null
        
        fun getInstance(): OdooApiClient {
            return instance ?: synchronized(this) {
                instance ?: OdooApiClient().also { instance = it }
            }
        }
    }
}