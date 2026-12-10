import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class GestioneRistoranteV2 {
    private static final int USCITA = 0;

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        try {
            input.useLocale(Locale.ITALY);
            ArrayList<Piatto> menu = new ArrayList<>();
            menu.add(new Pizza("Margherita", 7.5, false));
            menu.add(new Bevanda("Acqua", 2.0, 500));
            int scelta;

            do {
                stampaOpzioni();
                scelta = leggiIntero(input, "Scelta: ");
                switch (scelta) {
                    case 1:
                        aggiungiPizza(input, menu);
                        break;
                    case 2:
                        aggiungiBevanda(input, menu);
                        break;
                    case 3:
                        mostraMenu(menu);
                        break;
                    case 4:
                        cercaPiatto(input, menu);
                        break;
                    case 5:
                        mostraPiuCaro(menu);
                        break;
                    case USCITA:
                        System.out.println("Arrivederci!");
                        break;
                    default:
                        System.out.println("Scelta non valida!");
                }
            } while (scelta != USCITA);
        } catch (NoSuchElementException e) {
            System.out.println("Input terminato.");
        } finally {
            input.close();
        }
    }

    private static void stampaOpzioni() {
        System.out.println("\n--- MENU RISTORANTE ---");
        System.out.println("1. Aggiungi una Pizza");
        System.out.println("2. Aggiungi una Bevanda");
        System.out.println("3. Mostra tutto il menu");
        System.out.println("4. Cerca per nome");
        System.out.println("5. Mostra il piatto più caro");
        System.out.println("0. Esci");
    }

    private static String leggiTesto(Scanner input, String messaggio) {
        System.out.print(messaggio);
        return input.nextLine().trim();
    }

    private static int leggiIntero(Scanner input, String messaggio) {
        while (true) {
            System.out.print(messaggio);
            try {
                int valore = input.nextInt();
                input.nextLine();
                return valore;
            } catch (InputMismatchException e) {
                System.out.println("Inserisci un numero intero!");
                input.nextLine();
            }
        }
    }

    private static double leggiPrezzo(Scanner input) {
        while (true) {
            System.out.print("Prezzo (es. 7,50): ");
            try {
                double prezzo = input.nextDouble();
                input.nextLine();
                if (Double.isFinite(prezzo) && prezzo > 0) {
                    return prezzo;
                }
                System.out.println("Prezzo non valido!");
            } catch (InputMismatchException e) {
                System.out.println("Inserisci un numero valido!");
                input.nextLine();
            }
        }
    }

    private static void aggiungiPizza(Scanner input, ArrayList<Piatto> menu) {
        String nome = leggiTesto(input, "Nome pizza: ");
        double prezzo = leggiPrezzo(input);
        String risposta = leggiTesto(input, "Senza glutine (s/n)? ");
        while (!risposta.equalsIgnoreCase("s") && !risposta.equalsIgnoreCase("n")) {
            risposta = leggiTesto(input, "Inserisci s oppure n: ");
        }
        boolean senzaGlutine = risposta.equalsIgnoreCase("s");
        menu.add(new Pizza(nome, prezzo, senzaGlutine));
    }

    private static void aggiungiBevanda(Scanner input, ArrayList<Piatto> menu) {
        String nome = leggiTesto(input, "Nome bevanda: ");
        double prezzo = leggiPrezzo(input);
        int ml = leggiIntero(input, "Millilitri: ");
        while (ml <= 0) {
            ml = leggiIntero(input, "Inserisci millilitri maggiori di zero: ");
        }
        menu.add(new Bevanda(nome, prezzo, ml));
    }

    private static void mostraMenu(ArrayList<Piatto> menu) {
        // Polimorfismo tramite interfaccia
        for (Descrivibile elemento : menu) {
            elemento.stampaDettagli();
        }
        System.out.println("Numero di elementi: " + menu.size());
        System.out.printf("Prezzo medio: %.2f euro%n", calcolaPrezzoMedio(menu));
        System.out.println("Numero di pizze: " + contaPizze(menu));
    }

    private static double calcolaPrezzoMedio(ArrayList<Piatto> menu) {
        if (menu.isEmpty()) {
            return 0;
        }
        double somma = 0;
        for (Piatto p : menu) {
            somma += p.getPrezzo();
        }
        return somma / menu.size();
    }

    private static int contaPizze(ArrayList<Piatto> menu) {
        int contatore = 0;
        for (Piatto p : menu) {
            if (p instanceof Pizza) {
                contatore++;
            }
        }
        return contatore;
    }

    private static void cercaPiatto(Scanner input, ArrayList<Piatto> menu) {
        String parola = leggiTesto(input, "Parola da cercare: ").toLowerCase(Locale.ROOT);
        boolean trovato = false;
        for (Piatto p : menu) {
            if (p.getNome().toLowerCase(Locale.ROOT).contains(parola)) {
                p.stampaDettagli();
                trovato = true;
            }
        }
        if (!trovato) {
            System.out.println("Nessun piatto trovato.");
        }
    }

    private static void mostraPiuCaro(ArrayList<Piatto> menu) {
        if (menu.isEmpty()) {
            System.out.println("Il menu è vuoto.");
            return;
        }
        Piatto piuCaro = menu.get(0);
        for (Piatto p : menu) {
            if (p.getPrezzo() > piuCaro.getPrezzo()) {
                piuCaro = p;
            }
        }
        piuCaro.stampaDettagli();
    }
}
