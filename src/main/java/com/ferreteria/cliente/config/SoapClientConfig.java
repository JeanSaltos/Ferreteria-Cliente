package com.ferreteria.cliente.config;

import com.ferreteria.cliente.client.ArticuloSoapClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.oxm.jaxb.Jaxb2Marshaller;

@Configuration
public class SoapClientConfig {

    // Lee la URL del archivo application.properties
    @Value("${ferreteria.soap.uri}")
    private String defaultUri;


    @Bean
    public Jaxb2Marshaller marshaller() {
        Jaxb2Marshaller marshaller = new Jaxb2Marshaller();
        marshaller.setContextPath("com.ferreteria.cliente.gen");
        return marshaller;
    }

    @Bean
    public ArticuloSoapClient articuloClient(Jaxb2Marshaller marshaller) {
        ArticuloSoapClient client = new ArticuloSoapClient();


        client.setDefaultUri(defaultUri);

        // Establece el conversor
        client.setMarshaller(marshaller);
        client.setUnmarshaller(marshaller);

        return client;
    }
}