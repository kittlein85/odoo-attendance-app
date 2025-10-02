package com.example.odooattendance.api

object OdooConfig {
    // Estas URLs se configurarán desde la pantalla de login
    private var serverUrl = ""
    private var database = ""
    
    fun getXmlRpcUrl() = "$serverUrl/xmlrpc/2/common"
    fun getObjectEndpoint() = "$serverUrl/xmlrpc/2/object"
    fun getDatabase() = database
    
    fun configure(url: String, db: String) {
        serverUrl = url.trimEnd('/')  // Removemos slash final si existe
        database = db
    }
}