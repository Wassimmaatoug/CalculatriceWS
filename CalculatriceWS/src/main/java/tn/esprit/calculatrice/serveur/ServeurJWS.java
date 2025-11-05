package tn.esprit.calculatrice.serveur;

import jakarta.xml.ws.Endpoint;
import tn.esprit.calculatrice.service.Calculatrice;

public class ServeurJWS {
    public static void main(String[] args) {
        Calculatrice calculatrice = new Calculatrice();

        String url = "http://localhost:8080/calculatrice";
        Endpoint.publish(url, calculatrice);

        System.out.println("WSDL : " + url + "?wsdl");
        try {
            System.in.read();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}