/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tg.univlome.epl.dad.boutique.models;

import java.time.LocalDate;
import java.util.List;

/**
 *
 * @author GANDA Diyana
 * 
 */
public class Achat {
    private long id;
    private LocalDate date;
    private double remise;
    private Client client;
    private Employe employe;
    private List<ProduitAchete> produitsAchetes;
    
    public Achat(){}

    public Achat(long id, LocalDate date, double remise, Client client, Employe employe, List<ProduitAchete> produitsAchetes) {
        this.id = id;
        this.date = date;
        this.remise = remise;
        this.client = client;
        this.employe = employe;
        this.produitsAchetes = produitsAchetes;
    }

    public double getRemiseTotale(){
        double total = 0;
        for (ProduitAchete pa : produitsAchetes) {
            total += pa.getRemise();
        }
        return total;
    }
    
    public double getTotaleAPayer() {
        double total = 0;
        for (ProduitAchete pa : produitsAchetes){
            total += pa.getProduit().getPrixUnitaire() * (1 - pa.getRemise());
        }
        return total;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public double getRemise() {
        return remise;
    }

    public void setRemise(double remise) {
        this.remise = remise;
    }

    public Client getClient() {
        return client;
    }

    public void setClient(Client clients) {
        this.client = client;
    }

    public Employe getEmploye() {
        return employe;
    }

    public void setEmploye(Employe employe) {
        this.employe = employe;
    }

    public List<ProduitAchete> getProduitAchetes() {
        return produitsAchetes;
    }

    public void setProduitAchetes(List<ProduitAchete> produitAchetes) {
        this.produitsAchetes = produitAchetes;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 67 * hash + (int) (this.id ^ (this.id >>> 32));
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
        final Achat other = (Achat) obj;
        return this.id == other.id;
    }
    
    
    
}
