/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp5_s6;

/**
 *
 * @author hp
 */
public class AbonnementVideo extends Abonnement implements Reducible {
    protected boolean optionHD;
    protected boolean option4K;

    public AbonnementVideo(boolean optionHD, boolean option4K, String n, double pB, int nbP) {
        super(n, pB, nbP);
        this.optionHD = optionHD;
        this.option4K = option4K;
    }
    
    @Override
    public double calculerCoutMensuel() {
        double score = getPrixBase();
        if(optionHD){
            score += 10;
        }
        if (option4K){
            score += 20;
        }
        return score;
    }
    
    @Override
    public int calculerScoreSatisfaction() {
        int score = 60;
         if(optionHD){
            score += 10;
        }
        if (option4K){
            score += 20;
        }
        int np = getNbProfils();
        if (getNbProfils() >=4){
            score += 10;
        }
        if (score >100){
            score = 100 ;
        }
        return score;
    }

    @Override
    public boolean estEligibleReduction(double pourcentage) {
        if(pourcentage <= 30) {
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
            System.out.println("Reduction non acceptee pour Video");
        }
        return cout;
    }

    
}
