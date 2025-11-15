package com.example.calcul_restSpring.service;

import com.example.calcul_restSpring.metier.Calculatrice;
import com.example.calcul_restSpring.model.Resultat;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/calcul")
public class CalculRest {

    @Autowired
    private Calculatrice calculService;

    @GetMapping(value = "/somme", produces = MediaType.APPLICATION_XML_VALUE)
    public Resultat somme(@RequestParam double a, @RequestParam double b) {
        return calculService.somme(a,b);
    }
}
