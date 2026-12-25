package exercice4;

public class Ingenieur extends Employe {
    private String specialite;

    public Ingenieur() {
    }

    public Ingenieur(String nom, String prenom, String email, String telephone, double salaire, String specialite) {
        super(nom, prenom, email, telephone, salaire);
        this.specialite = specialite;
    }

    /** Salaire normal augmenté de 15 %. */
    @Override
    public double calculerSalire() {
        return getSalaire() * 1.15;
    }

    public String getSpecialite() {
        return specialite;
    }

    public void setSpecialite(String specialite) {
        this.specialite = specialite;
    }
}
