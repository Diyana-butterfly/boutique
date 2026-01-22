/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tg.univlome.epl.dad.boutique.service;

import java.util.ArrayList;
import java.util.List;
import tg.univlome.epl.dad.boutique.models.ProduitAchete;

/**
 *
 * @author FESTADO TV
 */
public class ProduitAcheteService {
    private static final ProduitAcheteService instance = new ProduitAcheteService();
    private List<ProduitAchete> listes = new ArrayList<>();
    
    private ProduitAcheteService() {} 
    
    public static ProduitAcheteService getInstance() { 
        return instance;
    } 
    
    public void ajouter(ProduitAchete produitAcheter) { 
        if (produitAcheter != null) { 
            listes.add(produitAcheter); 
        } 
    } 
    
    public void modifier(ProduitAchete produitAcheter) {
        int index = listes.indexOf(produitAcheter);
        if (index != -1) { 
            listes.set(index, produitAcheter); 
        } 
    } 
    
    public void supprimer(ProduitAchete produitAcheter) { 
        listes.remove(produitAcheter);
    }
    
     public ProduitAchete trouver(long id) { 
        for (ProduitAchete c : listes) { 
            if (c.getId() == id) { 
                return c; 
            } 
        } 
        return null; 
    } 
    
    public List<ProduitAchete> lister() {
        return listes; 
    } 
    
    public int compter(){
         return listes.size();
    }
}
