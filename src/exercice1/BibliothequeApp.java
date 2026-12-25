package exercice1;

public class BibliothequeApp {
    public static void main(String[] args) {
        Adherent adherent = new Adherent("Alami", "Sara", "sara@example.com", "0600000001", 24, 101);

        Auteur auteur = new Auteur("Bennani", "Karim", "karim@example.com", "0600000002", 52, 7);
        Livre livre = new Livre(123456789, "Introduction à Java", auteur);

        System.out.println(adherent);
        System.out.println(livre);
    }
}
