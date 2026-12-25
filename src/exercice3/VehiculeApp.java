package exercice3;

public class VehiculeApp {
    public static void main(String[] args) {
        Vehicule[] vehicules = {
            new Vehicule("Véhicule générique", 10000),
            new Voiture("Dacia Logan", 140000, "Logan", 2024),
            new Moto("Yamaha MT-07", 95000, "Yamaha", 73),
            new Avion("Boeing 737", 900000000, "Royal Air Maroc", 876)
        };

        // La version de la méthode exécutée dépend du type réel de l'objet.
        for (Vehicule vehicule : vehicules) {
            vehicule.emettreSon();
            vehicule.afficherInformations();
            System.out.println();
        }
    }
}
