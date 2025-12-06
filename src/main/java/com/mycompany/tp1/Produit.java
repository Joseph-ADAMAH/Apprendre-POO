/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tp1;

/**
 *
 * @author USER
 */
public class Produit {

    private String nom;
    private double prix;
    private int quantite;
    public static int nbProduit = 0;
    public final static double TVA = 0.18d;
//Les constructeurs 

    public Produit() {
        nbProduit++;
        this.nom = "";
        this.prix = 0.0d;
        this.quantite = 0;
    }

    public Produit(String nom, double prix, int quantite) {
        nbProduit++;
        this.nom = nom;
        this.prix = prix;
        this.quantite = quantite;
    }
    //Les accesseurs

    // Les getters
    public String getNom() {
        return this.nom;
    }

    public double getprix() {
        return this.prix;
    }

    public int getquantite() {
        return this.quantite;
    }

// Les setters
    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setPrix(double prix) {
        this.prix = prix;
    }

    public void setQuantite(int quantite) {
        this.quantite = quantite;
    }

    //CalculerMotant
    public double calculerMontantTTC() {
        double PrixTTC = prix * (1 + TVA);
        return PrixTTC;
    }

    public void AjouterStock(int quantite) {
        this.quantite += quantite;
    }

    public void retirerStock(int quantite) {
        if (this.quantite<quantite){
            System.out.println("Stock insuffisant");
        }
        else{
            this.quantite -= quantite;
        }
    }

    public void afficher() {
        System.out.println("Résumé textuel");
        System.out.println("Nom du produit : " + this.nom);
        System.out.println("Prix du produit : " + this.prix);
        System.out.println("Quantité du produit : " + this.quantite);
        System.out.println("\n\n");
    }

    public static void nbreObjet() {
        System.out.println("\nLe nombres de prouit créé est : " + nbProduit);
    }

}
