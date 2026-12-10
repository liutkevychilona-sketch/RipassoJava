import java.util.Scanner;

public class Ingresso {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Inserisci il nome: ");
        String nome = input.nextLine();
        System.out.print("Inserisci l'età: ");
        int eta = input.nextInt();

        if (eta >= 18) {
            System.out.println("Benvenuto " + nome + ", puoi entrare!");
        } else {
            System.out.println("Mi dispiace " + nome + ", devi avere almeno 18 anni.");
        }
        input.close();
    }
}
