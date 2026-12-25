package exercice7;

public class CarteCredit extends Paiement {
    private String numeroCarte;

    public CarteCredit(String numeroTransaction, String numeroCarte) {
        super(numeroTransaction);
        this.numeroCarte = numeroCarte;
    }

    @Override
    public void effectuerPaiement(double montant) {
        this.montant = montant;
        // On n'affiche que les 4 derniers chiffres de la carte.
        String fin = numeroCarte.substring(Math.max(0, numeroCarte.length() - 4));
        System.out.printf("[%s] Paiement de %.2f DH par carte de crédit **** %s%n",
                numeroTransaction, montant, fin);
    }
}
