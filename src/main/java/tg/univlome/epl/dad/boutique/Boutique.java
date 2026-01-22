/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package tg.univlome.epl.dad.boutique;

import java.time.LocalDate;
import tg.univlome.epl.dad.boutique.models.Client;
import tg.univlome.epl.dad.boutique.models.Employe;


/**
 *
 * @author FESTADO TV
 */
public class Boutique {

    public static void main(String[] args) {
        
        Client client1 = new Client(1, "abalo", "didi"); 
        Client client2 = new Client(2, "abla", "bibi");
        
        Employe employe1= new Employe(LocalDate.of(2010,10,10), 01, "akakpo",  "toto");
        Employe employe2= new Employe(LocalDate.of(2012,12,12), 02, "attikpo",  "popo");
        
        System.out.println("ID : " + client1.getId());
        System.out.println("Nom : " + client1.getNom());
        System.out.println("Prenom : " + client1.getPrenom());
                
    }
}
