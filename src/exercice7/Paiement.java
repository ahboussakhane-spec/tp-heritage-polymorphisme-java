package exercice7;

public abstract class Paiement {
    protected String numeroTransaction;
    protected double montant;

    public Paiement(String numeroTransaction) {
        this.numeroTransaction = numeroTransaction;
    }

    public abstract void effectuerPaiement(double montant);

    public String getNumeroTransaction() {
        return numeroTransaction;
    }

    public double getMontant() {
        return montant;
    }
}
