
package com.ferreteria.cliente.gen;

import jakarta.xml.bind.annotation.XmlRegistry;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the com.ferreteria.cliente.gen package. 
 * <p>An ObjectFactory allows you to programatically 
 * construct new instances of the Java representation 
 * for XML content. The Java representation of XML 
 * content can consist of schema derived interfaces 
 * and classes representing the binding of schema 
 * type definitions, element declarations and model 
 * groups.  Factory methods for each of these are 
 * provided in this class.
 * 
 */
@XmlRegistry
public class ObjectFactory {


    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: com.ferreteria.cliente.gen
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link ConsultarArticuloRequest }
     * 
     * @return
     *     the new instance of {@link ConsultarArticuloRequest }
     */
    public ConsultarArticuloRequest createConsultarArticuloRequest() {
        return new ConsultarArticuloRequest();
    }

    /**
     * Create an instance of {@link ConsultarArticuloResponse }
     * 
     * @return
     *     the new instance of {@link ConsultarArticuloResponse }
     */
    public ConsultarArticuloResponse createConsultarArticuloResponse() {
        return new ConsultarArticuloResponse();
    }

    /**
     * Create an instance of {@link ArticuloType }
     * 
     * @return
     *     the new instance of {@link ArticuloType }
     */
    public ArticuloType createArticuloType() {
        return new ArticuloType();
    }

    /**
     * Create an instance of {@link InsertarArticuloRequest }
     * 
     * @return
     *     the new instance of {@link InsertarArticuloRequest }
     */
    public InsertarArticuloRequest createInsertarArticuloRequest() {
        return new InsertarArticuloRequest();
    }

    /**
     * Create an instance of {@link InsertarArticuloResponse }
     * 
     * @return
     *     the new instance of {@link InsertarArticuloResponse }
     */
    public InsertarArticuloResponse createInsertarArticuloResponse() {
        return new InsertarArticuloResponse();
    }

}
