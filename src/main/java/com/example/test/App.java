package com.example.test;

import com.example.entities.Salle;
import com.example.entities.Utilisateur;
import com.example.services.SalleService;
import com.example.services.UtilisateurService;

import java.util.List;

public class App {
    public static void main(String[] args) {
        UtilisateurService us = new UtilisateurService();
        SalleService ss = new SalleService();

        // 1. Sauvegarde
        System.out.println("--- Sauvegarde ---");
        us.save(new Utilisateur("Alami", "Ahmed"));
        us.save(new Utilisateur("Safi", "Said"));
        ss.save(new Salle("A1", 30));

        // 2. Affichage
        System.out.println("--- Liste des Utilisateurs ---");
        List<Utilisateur> users = us.findAll();
        for (Utilisateur u : users) {
            System.out.println(u.getId() + " : " + u.getNom() + " " + u.getPrenom());
        }

        System.out.println("--- Liste des Salles ---");
        for (Salle s : ss.findAll()) {
            System.out.println(s.getId() + " : " + s.getNom() + " (" + s.getCapacite() + ")");
        }
    }
}
