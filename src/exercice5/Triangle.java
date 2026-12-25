package exercice5;

public class Triangle extends Figure {
    private double cote1;
    private double cote2;
    private double cote3;

    public Triangle(String nom, double cote1, double cote2, double cote3) {
        super(nom);
        // Inégalité triangulaire : sinon le triangle n'existe pas.
        if (cote1 + cote2 <= cote3 || cote1 + cote3 <= cote2 || cote2 + cote3 <= cote1) {
            throw new IllegalArgumentException("Ces trois côtés ne forment pas un triangle.");
        }
        this.cote1 = cote1;
        this.cote2 = cote2;
        this.cote3 = cote3;
    }

    /** Aire calculée avec la formule de Héron. */
    @Override
    public double calculerAire() {
        double p = calculerPerimetre() / 2;
        return Math.sqrt(p * (p - cote1) * (p - cote2) * (p - cote3));
    }

    @Override
    public double calculerPerimetre() {
        return cote1 + cote2 + cote3;
    }
}
