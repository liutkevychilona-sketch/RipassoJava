public class Cane {
    private String nome;
    private int eta;

    public Cane(String nome, int eta) {
        this.nome = nome;
        setEta(eta);
    }

    public String getNome() {
        return nome;
    }

    public int getEta() {
        return eta;
    }

    public void setEta(int eta) {
        if (eta >= 0) {
            this.eta = eta;
        } else {
            System.out.println("Età non valida!");
        }
    }

    public void abbaia() {
        System.out.println(nome + " dice: Bau! Ho " + eta + " anni.");
    }
}
