public class ContaPositivi {
    public static void main(String[] args) {
        int[] numeri = {4, -2, 10, -5, 7, 0};
        int contatore = 0;

        for (int n : numeri) {
            if (n > 0) {
                contatore++;
            }
        }
        System.out.println("Numeri positivi trovati: " + contatore);
    }
}
