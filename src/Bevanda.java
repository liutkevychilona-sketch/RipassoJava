public class Bevanda extends Piatto {
    private int ml;

    public Bevanda(String nome, double prezzo, int ml) {
        super(nome, prezzo);
        this.ml = ml;
    }

    @Override
    public void stampaDettagli() {
        System.out.println("[Bevanda] " + nome + " - " + prezzo + " euro (" + ml + " ml)");
    }
}
