package exercice7;

public class GestionPaiementApp {
    public static void main(String[] args) {
        Commande[] commandes = {
            new Commande(1500, new CarteCredit("TR-001", "0000000000001234")),
            new Commande(349.90, new PayPal("TR-002", "sara@example.com"))
        };

        // Même appel, comportement différent selon le moyen de paiement.
        for (Commande commande : commandes) {
            commande.processPayment();
        }
    }
}
