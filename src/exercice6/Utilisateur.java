package exercice6;

public class Utilisateur {
    private String nom;

    public Utilisateur(String nom) {
        this.nom = nom;
    }

    public String getNom() {
        return nom;
    }

    /** Accepte tout objet qui implémente Empruntable (Livre, DVD...). */
    public void emprunterObjet(Empruntable objet) {
        System.out.print(nom + " -> ");
        objet.emprunter();
    }
}
