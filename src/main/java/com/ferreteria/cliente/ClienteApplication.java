package com.ferreteria.cliente;

import com.ferreteria.cliente.client.ArticuloSoapClient;
// Importa las clases generadas
import com.ferreteria.cliente.gen.ArticuloType;
import com.ferreteria.cliente.gen.ConsultarArticuloResponse;
import com.ferreteria.cliente.gen.InsertarArticuloResponse;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.ws.soap.client.SoapFaultClientException; // Para capturar SOAP Faults

@SpringBootApplication
public class ClienteApplication {

	public static void main(String[] args) {
		SpringApplication.run(ClienteApplication.class, args);
	}

	/**
	 * Este Bean se ejecuta automáticamente al iniciar la aplicación.
	 * Para probar el cliente SOAP (RNF10).
	 */
	@Bean
	CommandLineRunner run(ArticuloSoapClient soapClient) {
		return args -> {
			System.out.println("--- INICIANDO PRUEBAS DE INTEGRACIÓN SOAP ---");

			// --- PRUEBA 1: Insertar Artículo (RF5) ---
			System.out.println("\n--- PRUEBA 1: Insertar Artículo (RF5) ---");
			ArticuloType art = new ArticuloType();
			art.setCodigo("SKU-CLIENTE-123");
			art.setNombre("Taladro Inalambrico");
			art.setCategoria("Herramientas Eléctricas");
			art.setPrecioCompra(120.0);
			art.setPrecioVenta(190.0);
			art.setStock(30);
			art.setStockMinimo(10);
			art.setProveedor("Proveedor B");

			try {
				InsertarArticuloResponse insertResponse = soapClient.insertarArticulo(art);
				System.out.println("RESPUESTA SERVIDOR: Artículo insertado con ID: " + insertResponse.getArticulo().getId());
			} catch (SoapFaultClientException e) {
				// RF10: Manejo de errores (ej. si el artículo ya existe)
				System.err.println("ERROR SOAP (Insertar): " + e.getFaultStringOrReason());
			}

			// --- PRUEBA 2: Consultar Artículo (RF6) ---
			System.out.println("\n--- PRUEBA 2: Consultar Artículo (RF6) ---");
			try {
				ConsultarArticuloResponse consultaResponse = soapClient.consultarArticulo("SKU-CLIENTE-123");
				ArticuloType articuloEncontrado = consultaResponse.getArticulo();
				System.out.println("RESPUESTA SERVIDOR: Artículo encontrado: " + articuloEncontrado.getNombre());
				System.out.println("Stock disponible: " + articuloEncontrado.getStock());
			} catch (SoapFaultClientException e) {
				System.err.println("ERROR SOAP (Consultar): " + e.getFaultStringOrReason());
			}

			// --- PRUEBA 3: Consultar Artículo Inexistente (RF10) ---
			System.out.println("\n--- PRUEBA 3: Consultar Artículo Inexistente (RF10) ---");
			try {
				soapClient.consultarArticulo("SKU-NO-EXISTE");
			} catch (SoapFaultClientException e) {
				System.out.println("RESPUESTA SERVIDOR (CORRECTA): " + e.getFaultStringOrReason());
			}

			// --- PRUEBA 4: Insertar Artículo Duplicado (RF10) ---
			System.out.println("\n--- PRUEBA 4: Insertar Artículo Duplicado (RF10) ---");
			try {
				// Intentamos insertar el mismo artículo otra vez
				soapClient.insertarArticulo(art);
			} catch (SoapFaultClientException e) {
				System.out.println("RESPUESTA SERVIDOR (CORRECTA): " + e.getFaultStringOrReason());
			}

			System.out.println("\n--- PRUEBAS FINALIZADAS ---");
		};
	}
}