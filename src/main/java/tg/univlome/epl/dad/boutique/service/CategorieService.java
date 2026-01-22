/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tg.univlome.epl.dad.boutique.service;

import java.util.ArrayList;
import java.util.List;
import tg.univlome.epl.dad.boutique.models.Categorie;

/**
 *
 * @author FESTADO TV
 */
public final class CategorieService {
    private static final CategorieService instance = new CategorieService();
    private List<Categorie> listes = new ArrayList<>();
    
    private CategorieService() {} 
    
    public static CategorieService getInstance() { 
        return instance;
    } 
    
    public void ajouter(Categorie categorie) { 
        if (categorie != null) { 
            listes.add(categorie); 
        } 
    } 
    
    public void modifier(Categorie categorie) {
        int index = listes.indexOf(categorie);
        if (index != -1) { 
            listes.set(index, categorie); 
        } 
    } 
    
    public void supprimer(Categorie categorie) { 
        listes.remove(categorie);
    }
    
     public Categorie trouver(long id) { 
        for (Categorie c : listes) { 
            if (c.getId() == id) { 
                return c; 
            } 
        } 
        return null; 
    } 
    
    public List<Categorie> lister() {
        return listes; 
    } 
    
    public int compter(){
         return listes.size();
    }
}
