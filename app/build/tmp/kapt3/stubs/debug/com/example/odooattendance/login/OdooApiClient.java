package com.example.odooattendance.login;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000e"}, d2 = {"Lcom/example/odooattendance/login/OdooApiClient;", "", "<init>", "()V", "xmlRpcClient", "Lorg/apache/xmlrpc/client/XmlRpcClient;", "authenticate", "Lcom/example/odooattendance/login/OdooLoginResponse;", "serverUrl", "", "database", "username", "password", "Companion", "app_debug"})
public final class OdooApiClient {
    private org.apache.xmlrpc.client.XmlRpcClient xmlRpcClient;
    @kotlin.jvm.Volatile()
    @org.jetbrains.annotations.Nullable()
    private static volatile com.example.odooattendance.login.OdooApiClient instance;
    @org.jetbrains.annotations.NotNull()
    public static final com.example.odooattendance.login.OdooApiClient.Companion Companion = null;
    
    public OdooApiClient() {
        super();
    }
    
    /**
     * Autentica un usuario contra una instancia de Odoo.
     *
     * @param serverUrl La URL base del servidor Odoo (ej. "https://demo.odoo.com").
     * @param database El nombre de la base de datos a la que conectarse.
     * @param username El email o usuario.
     * @param password La contraseña del usuario.
     * @return OdooLoginResponse que contiene el ID de usuario (uid) si es exitoso, o un mensaje de error.
     */
    @org.jetbrains.annotations.NotNull()
    public final com.example.odooattendance.login.OdooLoginResponse authenticate(@org.jetbrains.annotations.NotNull()
    java.lang.String serverUrl, @org.jetbrains.annotations.NotNull()
    java.lang.String database, @org.jetbrains.annotations.NotNull()
    java.lang.String username, @org.jetbrains.annotations.NotNull()
    java.lang.String password) {
        return null;
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0006\u001a\u00020\u0005R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0007"}, d2 = {"Lcom/example/odooattendance/login/OdooApiClient$Companion;", "", "<init>", "()V", "instance", "Lcom/example/odooattendance/login/OdooApiClient;", "getInstance", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
        
        /**
         * Obtiene la instancia única (singleton) de OdooApiClient.
         * Esto evita crear un nuevo objeto cada vez que se necesita.
         */
        @org.jetbrains.annotations.NotNull()
        public final com.example.odooattendance.login.OdooApiClient getInstance() {
            return null;
        }
    }
}