package exercice7;

public class PayPal extends Paiement {
    private String email;

    public PayPal(String numeroTransaction, String email) {
        super(numeroTransaction);
        this.email = email;
    }

    @Override
    public void effectuerPaiement(double montant) {
        this.montant = montant;
        System.out.printf("[%s] Paiement de %.2f DH par PayPal (%s)%n",
                numeroTransaction, montant, email);
    }
}
