package com.example.odooattendance.login

import org.apache.xmlrpc.client.XmlRpcClient
import org.apache.xmlrpc.client.XmlRpcClientConfigImpl
import java.net.URL

// Una clase de datos para manejar la respuesta de Odoo de forma limpia
data class OdooLoginResponse(val uid: Int?, val error: String? = null)

class OdooApiClient {

    private lateinit var xmlRpcClient: XmlRpcClient

    /**
     * Autentica un usuario contra una instancia de Odoo.
     *
     * @param serverUrl La URL base del servidor Odoo (ej. "https://demo.odoo.com").
     * @param database El nombre de la base de datos a la que conectarse.
     * @param username El email o usuario.
     * @param password La contraseña del usuario.
     * @return OdooLoginResponse que contiene el ID de usuario (uid) si es exitoso, o un mensaje de error.
     */
    fun authenticate(serverUrl: String, database: String, username: String, password: String): OdooLoginResponse {
        return try {
            // 1. Configurar la conexión al endpoint 'common' para autenticación
            val config = XmlRpcClientConfigImpl().apply {
                serverURL = URL("$serverUrl/xmlrpc/2/common")
            }

            // 2. Crear el cliente XML-RPC
            xmlRpcClient = XmlRpcClient().apply {
                setConfig(config)
            }

            // 3. Preparar los parámetros y ejecutar la llamada al método 'authenticate'
            val params = listOf(database, username, password, emptyMap<String, String>())
            val result = xmlRpcClient.execute("authenticate", params)

            // 4. Procesar la respuesta
            if (result is Int && result > 0) {
                // Si Odoo devuelve un entero mayor a 0, es el ID de usuario (uid)
                OdooLoginResponse(uid = result)
            } else {
                // Si Odoo devuelve 'false' o cualquier otra cosa, la autenticación falló
                OdooLoginResponse(uid = null, error = "Credenciales o base de datos inválida.")
            }
        } catch (e: Exception) {
            // Captura errores de red (URL incorrecta, no hay conexión, etc.)
            e.printStackTrace()
            OdooLoginResponse(uid = null, error = e.message ?: "Ocurrió un error de conexión.")
        }
    }

    companion object {
        @Volatile
        private var instance: OdooApiClient? = null

        /**
         * Obtiene la instancia única (singleton) de OdooApiClient.
         * Esto evita crear un nuevo objeto cada vez que se necesita.
         */
        fun getInstance(): OdooApiClient {
            return instance ?: synchronized(this) {
                instance ?: OdooApiClient().also { instance = it }
            }
        }
    }
}
    