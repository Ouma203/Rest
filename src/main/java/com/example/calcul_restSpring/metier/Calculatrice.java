package com.example.calcul_restSpring.metier;

import com.example.calcul_restSpring.model.Resultat;
import org.springframework.stereotype.Service;

@Service
public class Calculatrice {
    public Resultat somme(double a, double b) {
        return new Resultat(a, b, "somme", a + b);
    }
}
