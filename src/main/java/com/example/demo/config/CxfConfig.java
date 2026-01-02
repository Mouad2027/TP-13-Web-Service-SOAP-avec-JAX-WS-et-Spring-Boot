package com.example.demo.config;

import com.example.demo.ws.CompteSoapService;
import lombok.AllArgsConstructor;
import org.apache.cxf.Bus;
import org.apache.cxf.jaxws.EndpointImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configuration Apache CXF pour le service SOAP.
 * Cette classe configure le bus CXF et publie le service SOAP sur l'endpoint /services/ws.
 * Apache CXF est intégré avec Spring Boot pour faciliter la création et
 * la publication de services web SOAP conformes aux standards JAX-WS.
 *
 * @author Goaichi Mouad
 * @version 1.0.0
 * @since 2026-01-02
 */
@Configuration
@AllArgsConstructor
public class CxfConfig {

    private CompteSoapService compteSoapService;
    private Bus bus;

    /**
     * Crée et publie l'endpoint SOAP.
     *
     * @return L'endpoint configuré
     */
    @Bean
    public EndpointImpl endpoint() {
        EndpointImpl endpoint = new EndpointImpl(bus, compteSoapService);
        endpoint.publish("/ws");
        return endpoint;
    }
}
