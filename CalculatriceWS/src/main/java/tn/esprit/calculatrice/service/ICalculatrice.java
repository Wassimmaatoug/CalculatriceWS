package tn.esprit.calculatrice.service;

import jakarta.jws.WebMethod;
import jakarta.jws.WebService;

@WebService
public interface ICalculatrice {
    @WebMethod
    double somme(double a, double b);

    @WebMethod
    double multiplication(double a, double b);

    @WebMethod
    double soustraction(double a, double b);

    @WebMethod
    double division(double a, double b);
}