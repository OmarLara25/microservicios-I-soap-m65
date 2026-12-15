package com.ebac.m65;

import com.ebac.m65.calculadora.CalculadoraRequest;
import com.ebac.m65.calculadora.CalculadoraResponse;

import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

import java.math.BigDecimal;

@Endpoint
public class CalculadoraEndpoint {

    private static final String NAMESPACE_URI =
            "http://m65.ebac.com/calculadora";

    @PayloadRoot(
            namespace = NAMESPACE_URI,
            localPart = "CalculadoraRequest"
    )
    @ResponsePayload
    public CalculadoraResponse sumar(
            @RequestPayload CalculadoraRequest request) {

        BigDecimal resultado = request.getNumero1()
                .add(request.getNumero2());

        CalculadoraResponse response = new CalculadoraResponse();
        response.setResultado(resultado);

        return response;
    }
}
