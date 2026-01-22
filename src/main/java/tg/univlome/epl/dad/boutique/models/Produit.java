/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tg.univlome.epl.dad.boutique.models;

import java.time.LocalDate;
import java.util.List;
import java.util.Objects;

/**
 * Représente un produit en vente dans la boutique.
 *
 * @author: GANDA Diyana
 */
public class Produit {
    private Long id;
    private String libelle;
    private double prixUnitaire;
    private LocalDate datePeremption;
    private List<Categorie> categorie;
    
    /**
     * Instancie un objet <code>Produit</code> vierge.
     */
    public Produit(){}

    /**
     * Instancie un objet <code>Produit</code> avec les valeurs entrées en paramètre.
     * @param id L'identifiant du produit.
     * @param libelle le libellé.
     * @param prixUnitaire le prix unitaire.
     * @param datePeremption
     * @param categorie 
     */
    public Produit(Long id, String libelle, double prixUnitaire, LocalDate datePeremption, List<Categorie> categorie) {
        this.id = id;
        this.libelle = libelle;
        this.prixUnitaire = prixUnitaire;
        this.datePeremption = datePeremption;
        this.categorie = categorie;
    }
    
    /**
     * Vérifie si le produit est périmé.
     * @return <code>true</code> si le produit est périmé, <code>false</code> sinon
     */
    public boolean estperime(){
        return datePeremption.isBefore(LocalDate.now());
    }
    
    /**
     * Vérifie si le produit est périmé par rapport a une date de référence.
     * @return <code>true</code> si la date de réference est périmé, <code>false</code> sinon
     */
    public boolean estperime(LocalDate datereference){
        return datePeremption.isBefore(datereference);
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public double getPrixUnitaire() {
        return prixUnitaire;
    }

    public void setPrixUnitaire(double prixUnitaire) {
        this.prixUnitaire = prixUnitaire;
    }

    public LocalDate getDatePeremption() {
        return datePeremption;
    }

    public void setDatePeremption(LocalDate datePeremption) {
        this.datePeremption = datePeremption;
    }

    public List<Categorie> getCategorie() {
        return categorie;
    }

    public void setCategorie(List<Categorie> categorie) {
        this.categorie = categorie;
    }

    @Override
    public int hashCode() {
        int hash = 3;
        hash = 53 * hash + Objects.hashCode(this.id);
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Produit other = (Produit) obj;
        return Objects.equals(this.id, other.id);
    }
    
    
    
    
}
