package tn.esprit.calculatrice.service;

import jakarta.jws.WebService;
import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;

@WebService(endpointInterface = "tn.esprit.calculatrice.service.ICalculatrice")
public class Calculatrice implements ICalculatrice {

    @Override
    @WebMethod
    public double somme(@WebParam(name = "a") double a, @WebParam(name = "b") double b) {
        return a + b;
    }

    @Override
    @WebMethod
    public double multiplication(@WebParam(name = "a") double a, @WebParam(name = "b") double b) {
        return a * b;
    }

    @Override
    @WebMethod
    public double soustraction(@WebParam(name = "a") double a, @WebParam(name = "b") double b) {
        return a - b;
    }

    @Override
    @WebMethod
    public double division(@WebParam(name = "a") double a, @WebParam(name = "b") double b) {
        if (b == 0) {
            throw new ArithmeticException("impossible !");
        }
        return a / b;
    }
}