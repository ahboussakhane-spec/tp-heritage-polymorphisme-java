package exercice6;

public class GestionBibliothequeApp {
    public static void main(String[] args) {
        Livre livre1 = new Livre("Introduction à Java", "Karim Bennani");
        Livre livre2 = new Livre("Les bases de données", "Nadia Fassi");
        DVD dvd = new DVD("Voyage au Maroc", "Youssef Amrani");

        Utilisateur sara = new Utilisateur("Sara");
        Utilisateur ahmed = new Utilisateur("Ahmed");

        sara.emprunterObjet(livre1);
        sara.emprunterObjet(dvd);
        ahmed.emprunterObjet(livre2);
        ahmed.emprunterObjet(dvd); // déjà emprunté par Sara

        dvd.retourner();
        livre1.retourner();
        livre1.retourner(); // déjà retourné

        ahmed.emprunterObjet(dvd); // de nouveau disponible
    }
}
