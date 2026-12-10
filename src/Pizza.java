public class Pizza extends Piatto {
    private boolean senzaGlutine;

    public Pizza(String nome, double prezzo, boolean senzaGlutine) {
        super(nome, prezzo);
        this.senzaGlutine = senzaGlutine;
    }

    @Override
    public void stampaDettagli() {
        String tipo;
        if (senzaGlutine) {
            tipo = "(Senza glutine)";
        } else {
            tipo = "(Normale)";
        }
        System.out.println("[Pizza] " + nome + " - " + prezzo + " euro " + tipo);
    }
}
