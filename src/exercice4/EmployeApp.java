package exercice4;

public class EmployeApp {
    public static void main(String[] args) {
        Ingenieur ingenieur = new Ingenieur("Idrissi", "Omar", "omar@example.com",
                "0600000003", 12000, "Développement Java");
        Manager manager = new Manager("Tazi", "Hajar", "hajar@example.com",
                "0600000004", 18000, "Informatique");

        System.out.println("Ingénieur");
        afficherEmploye(ingenieur);
        System.out.println("Spécialité : " + ingenieur.getSpecialite());

        System.out.println("\nManager");
        afficherEmploye(manager);
        System.out.println("Service : " + manager.getService());
    }

    private static void afficherEmploye(Employe employe) {
        System.out.println("Nom : " + employe.getNom());
        System.out.println("Prénom : " + employe.getPrenom());
        System.out.printf("Salaire normal : %.2f DH%n", employe.getSalaire());
        System.out.printf("Salaire après augmentation : %.2f DH%n", employe.calculerSalire());
    }
}
