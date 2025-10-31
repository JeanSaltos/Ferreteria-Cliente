package com.ferreteria.cliente.client;

// Importa las clases generadas por JAXB
import com.ferreteria.cliente.gen.ArticuloType;
import com.ferreteria.cliente.gen.ConsultarArticuloRequest;
import com.ferreteria.cliente.gen.ConsultarArticuloResponse;
import com.ferreteria.cliente.gen.InsertarArticuloRequest;
import com.ferreteria.cliente.gen.InsertarArticuloResponse;

import org.springframework.ws.client.core.support.WebServiceGatewaySupport;
import org.springframework.ws.soap.client.core.SoapActionCallback;

public class ArticuloSoapClient extends WebServiceGatewaySupport {

    /**
     * Consume el servicio SOAP: Consultar Artículo (RF6)
     */
    public ConsultarArticuloResponse consultarArticulo(String codigo) {
        ConsultarArticuloRequest request = new ConsultarArticuloRequest();
        request.setCodigo(codigo);

        System.out.println("CLIENTE: Solicitando consulta para el código: " + codigo);

        ConsultarArticuloResponse response = (ConsultarArticuloResponse) getWebServiceTemplate()
                .marshalSendAndReceive(request);

        return response;
    }

    /**
     * Consume el servicio SOAP: Insertar Artículo (RF5)
     */
    public InsertarArticuloResponse insertarArticulo(ArticuloType nuevoArticulo) {
        InsertarArticuloRequest request = new InsertarArticuloRequest();
        request.setArticulo(nuevoArticulo);

        System.out.println("CLIENTE: Solicitando inserción para: " + nuevoArticulo.getNombre());

        InsertarArticuloResponse response = (InsertarArticuloResponse) getWebServiceTemplate()
                .marshalSendAndReceive(request);

        return response;
    }
}