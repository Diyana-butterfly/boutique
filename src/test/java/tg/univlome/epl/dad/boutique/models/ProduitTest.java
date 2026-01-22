/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package tg.univlome.epl.dad.boutique.models;

import java.time.LocalDate;
import java.time.Month;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;

/**
 *
 * @author FESTADO TV
 */
public class ProduitTest {
    
    private Produit instance;
    
    public ProduitTest() {
    }

    @BeforeAll
    public static void setUpClass() throws Exception {
        
    }

    @AfterAll
    public static void tearDownClass() throws Exception {
    }

    @BeforeEach
    public void setUp() throws Exception {
    }

    @AfterEach
    public void tearDown() throws Exception {
    }
    

    /**
     * Test of estperime method, of class Produit.
     */
    @Test
    public void testEstperime_0args() {
        System.out.println("estperime");
        Produit instance = new Produit();
        boolean expResult = false;
        boolean result = instance.estperime();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of estperime method, of class Produit.
     */
    @Test
    public void testEstperime_LocalDate() {
        System.out.println("estperime");
        LocalDate datereference = LocalDate.now();
        Produit instance = new Produit();
        instance.setDatePeremption(LocalDate.of(2023, Month.APRIL, 31));
        boolean expResult = true;
        boolean result = instance.estperime(datereference);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of getId method, of class Produit.
     */
    
    
}
