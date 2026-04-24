/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp5_s6;

/**
 *
 * @author hp
 */
public abstract class Abonnement {
    private String nom;
    private double prixBase;
    private int nbProfils;

    public Abonnement(String n, double pB, int nbP) {
        nom = n;
       if (prixBase <= 0) {
            prixBase = 50; 
        } else {
            prixBase = pB;
        }

        if (nbProfils <= 0) {
            nbProfils = 1;
        } else {
            nbProfils = nbP;
        }
    }

    public String getNom() {
        return nom;
    }

    public double getPrixBase() {
        return prixBase;
    }

    public int getNbProfils() {
        return nbProfils;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setPrixBase(double prixBase) {
        this.prixBase = prixBase;
    }

    public void setNbProfils(int nbProfils) {
        this.nbProfils = nbProfils;
    }
    public boolean estPartageFamilial(){
        if(nbProfils>=3){
            return true;
        }
        return false;
    }
    public void afficherInfos(){
        System.out.println("Nom : "+nom+" ,Prix de Base : "+prixBase+" ,Nombre de profiles : "+nbProfils+" ,Partage Familial : "+estPartageFamilial());
    }
    public abstract double calculerCoutMensuel();
    public abstract int calculerScoreSatisfaction();
}
