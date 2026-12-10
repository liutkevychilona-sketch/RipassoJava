import java.util.ArrayList;
import java.util.Scanner;

public class CercaCitta {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<String> citta = new ArrayList<>();
        citta.add("Gorizia");
        citta.add("Trieste");
        citta.add("Udine");
        citta.add("Venezia");

        System.out.println("Numero di città: " + citta.size());
        System.out.print("Quale città vuoi cercare? ");
        String ricerca = input.nextLine().trim();
        boolean trovato = false;

        for (String nome : citta) {
            if (nome.equalsIgnoreCase(ricerca)) {
                trovato = true;
                break;
            }
        }
        if (trovato) {
            System.out.println("Città trovata!");
        } else {
            System.out.println("Città non presente.");
        }
        input.close();
    }
}
