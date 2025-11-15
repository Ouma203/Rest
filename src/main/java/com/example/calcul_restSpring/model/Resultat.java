package com.example.calcul_restSpring.model;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "resultat")
public class Resultat {
    private double operande1;
    private double operande2;
    private String operation;
    private double valeur;

    public Resultat() {
    }

    public Resultat(double operande1, double operande2, String operation, double
            valeur) {
        this.operande1 = operande1;
        this.operande2 = operande2;
        this.operation = operation;
        this.valeur = valeur;
    }

    @XmlElement
    public double getOperande1() {
        return operande1;
    }

    @XmlElement
    public double getOperande2() {
        return operande2;
    }

    @XmlElement
    public String getOperation() {
        return operation;
    }

    @XmlElement
    public double getValeur() {
        return valeur;
    }
}
