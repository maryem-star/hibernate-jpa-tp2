package com.example;

import com.example.entities.Utilisateur;
import com.example.services.UtilisateurService;
import org.junit.Assert;
import org.junit.Test;

import java.util.List;

public class UtilisateurServiceTest {
    
    @Test
    public void testCrud() {
        UtilisateurService us = new UtilisateurService();
        Utilisateur u = new Utilisateur("Test", "User");
        
        // Save
        us.save(u);
        Assert.assertNotNull(u.getId());
        
        // Find
        Utilisateur found = us.findById(u.getId());
        Assert.assertEquals("Test", found.getNom());
        
        // FindAll
        List<Utilisateur> list = us.findAll();
        Assert.assertFalse(list.isEmpty());
        
        System.out.println("Test Unitaires CRUD Utilisateur passés avec succès !");
    }
}
