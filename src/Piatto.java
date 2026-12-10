public class Piatto implements Descrivibile {
    protected String nome;
    protected double prezzo;

    public Piatto(String nome, double prezzo) {
        this.nome = nome;
        setPrezzo(prezzo);
    }

    public void setPrezzo(double prezzo) {
        if (prezzo > 0) {
            this.prezzo = prezzo;
        } else {
            System.out.println("Prezzo non valido!");
        }
    }

    public String getNome() {
        return nome;
    }

    public double getPrezzo() {
        return prezzo;
    }

    @Override
    public void stampaDettagli() {
        System.out.println(nome + " - " + prezzo + " euro");
    }
}
