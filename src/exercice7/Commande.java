package exercice7;

public class Commande {
    private double montant;
    private Paiement moyenPaiement;

    public Commande(double montant, Paiement moyenPaiement) {
        this.montant = montant;
        this.moyenPaiement = moyenPaiement;
    }

    public double getMontant() {
        return montant;
    }

    public void setMontant(double montant) {
        this.montant = montant;
    }

    public Paiement getMoyenPaiement() {
        return moyenPaiement;
    }

    public void setMoyenPaiement(Paiement moyenPaiement) {
        this.moyenPaiement = moyenPaiement;
    }

    /** Polymorphisme : Commande ne connaît pas le type réel du moyen de paiement. */
    public void processPayment() {
        moyenPaiement.effectuerPaiement(montant);
    }
}
