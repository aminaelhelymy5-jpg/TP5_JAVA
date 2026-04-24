/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp5_s6;

/**
 *
 * @author hp
 */
public class AbonnementMusique extends Abonnement implements Reducible{
    protected int nbPlaylists;
    protected boolean optionOffline;

    public AbonnementMusique(int nbPlaylists, boolean optionOffline, String n, double pB, int nbP) {
        super(n, pB, nbP);
        this.nbPlaylists = nbPlaylists;
        this.optionOffline = optionOffline;
    }

    @Override
    public double calculerCoutMensuel() {
        double cout = getPrixBase();
        if(optionOffline){
            cout += 15;
        }
        return cout ;
    }

    @Override
    public int calculerScoreSatisfaction() {
        int score = 50;
        if(nbPlaylists > 20){
            score += 20;
        }
        if(optionOffline){
            score += 20;
        }
        int np = getNbProfils();
        if (getNbProfils()>1){
             score += 10;
        }
        if(score > 100){
            score = 100;
        }
        return score;
    }
    @Override
    public boolean estEligibleReduction(double pourcentage) {
        if (pourcentage <= 30) {
            return true;
        } else {
            return false;
        }
    }
    @Override
    public double appliquerReduction(double pourcentage) {
        double cout = calculerCoutMensuel();

        if (pourcentage <= 30) {
            cout = cout - (cout * pourcentage / 100);
        } else {
            System.out.println("Reduction non acceptee pour Musique");
        }

        return cout;
}
}
