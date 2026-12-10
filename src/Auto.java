public class Auto extends Veicolo {
    private int porte;

    public Auto(String marca, int porte) {
        super(marca);
        this.porte = porte;
    }

    @Override
    public void descrivi() {
        System.out.println("Auto " + marca + " con " + porte + " porte");
    }
}
