package com.ferreteria.cliente.config; // Asegúrate de que el paquete sea correcto

import org.springframework.ws.client.core.WebServiceTemplate;
import org.springframework.ws.client.support.interceptor.ClientInterceptor;
import org.springframework.ws.context.MessageContext;
import org.springframework.ws.transport.context.TransportContext;
import org.springframework.ws.transport.context.TransportContextHolder;
import org.springframework.ws.transport.http.HttpUrlConnection;

import java.io.IOException;
import java.net.URLConnection;
import java.util.Base64;

/**
 * Este interceptor añade la cabecera de autenticación "Basic"
 * a cada petición SOAP antes de que se envíe.
 */
public class BasicAuthInterceptor implements ClientInterceptor {

    private final String username;
    private final String password;

    public BasicAuthInterceptor(String username, String password) {
        this.username = username;
        this.password = password;
    }

    @Override
    public boolean handleRequest(MessageContext messageContext) {
        // 1. Obtener la conexión HTTP actual
        TransportContext transportContext = TransportContextHolder.getTransportContext();
        if (transportContext != null && transportContext.getConnection() instanceof HttpUrlConnection) {
            HttpUrlConnection connection = (HttpUrlConnection) transportContext.getConnection();

            // 2. Crear la cabecera de autenticación
            String auth = username + ":" + password;
            byte[] encodedAuth = Base64.getEncoder().encode(auth.getBytes());
            String authHeader = "Basic " + new String(encodedAuth);

            try {
                // 3. Añadir la cabecera a la conexión
                connection.addRequestHeader("Authorization", authHeader);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return true; // Continuar con el envío de la petición
    }

    // --- Los otros métodos de la interfaz no los necesitamos ---

    @Override
    public boolean handleResponse(MessageContext messageContext) {
        return true;
    }

    @Override
    public boolean handleFault(MessageContext messageContext) {
        return true;
    }

    @Override
    public void afterCompletion(MessageContext messageContext, Exception ex) {
        // No hacer nada
    }
}