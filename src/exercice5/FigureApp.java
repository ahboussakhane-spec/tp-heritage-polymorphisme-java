package exercice5;

public class FigureApp {
    public static void main(String[] args) {
        Figure[] figures = {
            new Cercle("Cercle", 5),
            new Rectangle("Rectangle", 8, 3),
            new Triangle("Triangle", 3, 4, 5)
        };

        for (Figure figure : figures) {
            figure.afficherDetails();
        }
    }
}
