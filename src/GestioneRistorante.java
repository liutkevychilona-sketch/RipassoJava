import java.util.ArrayList;
import java.util.Locale;
import java.util.Scanner;

public class GestioneRistorante {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        input.useLocale(Locale.ITALY);
        ArrayList<Piatto> menu = new ArrayList<>();
        menu.add(new Pizza("Margherita", 7.5, false));
        menu.add(new Bevanda("Acqua", 2.0, 500));
        int scelta;

        do {
            System.out.println("\n--- MENU RISTORANTE ---");
            System.out.println("1. Aggiungi una Pizza");
            System.out.println("2. Aggiungi una Bevanda");
            System.out.println("3. Mostra tutto il menu");
            System.out.println("4. Cerca per nome");
            System.out.println("5. Mostra il piatto più caro");
            System.out.println("0. Esci");
            System.out.print("Scelta: ");
            scelta = input.nextInt();
            input.nextLine();

            switch (scelta) {
                case 1: {
                    System.out.print("Nome pizza: ");
                    String nome = input.nextLine().trim();
                    System.out.print("Prezzo (es. 7,50): ");
                    double prezzo = input.nextDouble();
                    input.nextLine();
                    System.out.print("Senza glutine (s/n)? ");
                    String risposta = input.nextLine().trim();
                    boolean senzaGlutine = risposta.equalsIgnoreCase("s");
                    if (prezzo > 0) {
                        menu.add(new Pizza(nome, prezzo, senzaGlutine));
                    } else {
                        System.out.println("Prezzo non valido!");
                    }
                    break;
                }
                case 2: {
                    System.out.print("Nome bevanda: ");
                    String nome = input.nextLine().trim();
                    System.out.print("Prezzo (es. 2,50): ");
                    double prezzo = input.nextDouble();
                    input.nextLine();
                    System.out.print("Millilitri: ");
                    int ml = input.nextInt();
                    input.nextLine();
                    if (prezzo > 0) {
                        menu.add(new Bevanda(nome, prezzo, ml));
                    } else {
                        System.out.println("Prezzo non valido!");
                    }
                    break;
                }
                case 3: {
                    double somma = 0;
                    int numeroPizze = 0;
                    for (Piatto p : menu) {
                        p.stampaDettagli();
                        somma += p.getPrezzo();
                        if (p instanceof Pizza) {
                            numeroPizze++;
                        }
                    }
                    System.out.println("Numero di elementi: " + menu.size());
                    if (!menu.isEmpty()) {
                        System.out.printf("Prezzo medio: %.2f euro%n", somma / menu.size());
                    }
                    System.out.println("Numero di pizze: " + numeroPizze);
                    break;
                }
                case 4: {
                    System.out.print("Parola da cercare: ");
                    String parola = input.nextLine().trim();
                    boolean trovato = false;
                    for (Piatto p : menu) {
                        if (p.getNome().toLowerCase().contains(parola.toLowerCase())) {
                            p.stampaDettagli();
                            trovato = true;
                        }
                    }
                    if (!trovato) {
                        System.out.println("Nessun piatto trovato.");
                    }
                    break;
                }
                case 5: {
                    if (menu.isEmpty()) {
                        System.out.println("Il menu è vuoto.");
                    } else {
                        Piatto piuCaro = menu.get(0);
                        for (Piatto p : menu) {
                            if (p.getPrezzo() > piuCaro.getPrezzo()) {
                                piuCaro = p;
                            }
                        }
                        piuCaro.stampaDettagli();
                    }
                    break;
                }
                case 0:
                    System.out.println("Arrivederci!");
                    break;
                default:
                    System.out.println("Scelta non valida!");
            }
        } while (scelta != 0);
        input.close();
    }
}
