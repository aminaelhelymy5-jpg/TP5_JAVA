/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp5_s6;

/**
 *
 * @author hp
 */
public class AbonnementJeux extends Abonnement {
    private int nbJeuxInclus;
    private int heuresJeuParMois;
    public AbonnementJeux(int nbJi,int hJPM,String n, double pB, int nbP){
        super(n,pB,nbP);
        nbJeuxInclus=nbJi;
        heuresJeuParMois=hJPM;
    }

    @Override
    public double calculerCoutMensuel() {
        double cout = getPrixBase();

        if (nbJeuxInclus > 50) {
            cout += 25;
        }
        if (heuresJeuParMois > 40) {
            cout += 15;
        }

        return cout;
    }

    @Override
    public int calculerScoreSatisfaction() {
        int score = 40;

        if (nbJeuxInclus >= 30) {
            score += 20;
        }
        if (heuresJeuParMois >= 20) {
            score += 20;
        }
        if (getNbProfils() >= 2) {
            score += 10;
        }
        if(score > 100){
            score = 100;
        }
        return score;
    }

}
