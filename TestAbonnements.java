/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp5_s6;

/**
 *
 * @author hp
 */
public class TestAbonnements {
    public static void main(String[] args) {

        Abonnement[] A = new Abonnement[3];

        A[0] = new AbonnementVideo(true, true, "Netflix", 100, 4);
        A[1] = new AbonnementMusique(25, true, "Spotify", 80, 2);
        A[2] = new AbonnementJeux(60, 50, "Game", 120, 1);


        System.out.println("=== Liste des abonnements ===");

        for (int i = 0; i < A.length; i++) {
            A[i].afficherInfos();
            System.out.println("Cout mensuel: " + A[i].calculerCoutMensuel());
            System.out.println("Score satisfaction: " + A[i].calculerScoreSatisfaction());
            System.out.println("----------------------------");
        }

 
        Reducible[] R = new Reducible[2];

        R[0] = (Reducible) A[0];
        R[1] = (Reducible) A[1];

        System.out.println("=== Test Reduction ===");

        for (int i = 0; i < R.length; i++) {
            System.out.println("Reduction 20%: " + R[i].appliquerReduction(20));
            System.out.println("Reduction 50%: " + R[i].appliquerReduction(50));
            System.out.println("----------------------------");
        }
    }
}