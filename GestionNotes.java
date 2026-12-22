import java.util.Scanner;
import java.util.ArrayList;

public class GestionNotes {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        ArrayList<Double> notes = new ArrayList<>();

        System.out.println("Gestion des notes");

        System.out.print("Combien de notes voulez-vous entrer ? ");

        int nombre = scanner.nextInt();

        for (int i = 0; i < nombre; i++) {

            System.out.print("Entrez la note " + (i + 1) + " : ");

            double note = scanner.nextDouble();

            notes.add(note);
        }

        System.out.println("Liste des notes :");

        for (double note : notes) {

            System.out.println(note);
        }

        double somme = 0;

        for (double note : notes) {

            somme += note;
        }

        if (!notes.isEmpty()) {

            double moyenne = somme / notes.size();

            System.out.println("Moyenne : " + moyenne);

        } else {

            System.out.println("Aucune note saisie.");
}

        
        scanner.close();
    }
}
