package exercice4;

public class Manager extends Employe {
    private String service;

    public Manager() {
    }

    public Manager(String nom, String prenom, String email, String telephone, double salaire, String service) {
        super(nom, prenom, email, telephone, salaire);
        this.service = service;
    }

    /** Salaire normal augmenté de 20 %. */
    @Override
    public double calculerSalire() {
        return getSalaire() * 1.20;
    }

    public String getService() {
        return service;
    }

    public void setService(String service) {
        this.service = service;
    }
}
