import java.util.Scanner;

public class GestionNotes {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Gestion des notes");

        System.out.print("Entrez une note : ");

        double note = scanner.nextDouble();

        System.out.println("Vous avez entre : " + note);

        scanner.close();
    }
}
