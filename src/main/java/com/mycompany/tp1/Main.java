/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.tp1;
import java.util.Scanner;

/**
 *
 * @author ADAMAH Kouevi Joseph
 */
public class Main {

    public static void main() {
        Scanner input = new Scanner(System.in);
        String nomProduit;
        int quantite;
        double prixProduit;
        
        System.out.print("Entrer le nom du produit : ");
        nomProduit = input.nextLine();
        System.out.print("Entrer le prix du produit : ");
        prixProduit = input.nextDouble();
        System.out.print("Entrer la quantité du produit : ");
        quantite = input.nextInt();
        
        // Création des Objets

        Produit produit1 = new Produit();
        Produit produit2 = new Produit(nomProduit, prixProduit, quantite);

        System.out.println("\nLes Informations des produits : ");
        System.out.println("\nProduit1");
        System.out.println("--------");
        produit1.afficher();
        System.out.println("\nProduit2");
        System.out.println("--------");
        produit2.afficher();
        // Modifie les Stocks
        
        System.out.print("\nEntrer la quantité à ajouter aux "+produit1.getNom());
        quantite = input.nextInt();
        produit1.AjouterStock(quantite);

        System.out.print("\nEntrer la quantité à ajouter au "+produit2.getNom());
        quantite = input.nextInt();
        produit2.AjouterStock(quantite);

        System.out.println("\nLes nouvelles informations : ");
        System.out.println("\nProduit1");
        System.out.println("--------");
        produit1.afficher();
        System.out.println("\n\nProduit2");
        System.out.println("--------");
        produit2.afficher();
        //Calcul des produits TTC 
        System.out.println("\nCalcul du TTC pour le produit1");
        System.out.println("Produit1 TCC : "+produit1.calculerMontantTTC());
        produit1.afficher();
        System.out.println("Produit1 TCC : "+produit2.calculerMontantTTC());
        produit2.afficher();
        // Afficher le compteurs 
        Produit.nbreObjet();
    }
}