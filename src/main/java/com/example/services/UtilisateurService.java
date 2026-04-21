package com.example.services;

import com.example.entities.Utilisateur;

public class UtilisateurService extends AbstractCrudService<Utilisateur> {
    public UtilisateurService() {
        super(Utilisateur.class);
    }
}
