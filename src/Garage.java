import java.util.ArrayList;

public class Garage {
    public static void main(String[] args) {
        ArrayList<Veicolo> garage = new ArrayList<>();
        garage.add(new Veicolo("Yamaha"));
        garage.add(new Auto("Toyota", 5));
        garage.add(new Auto("Hyundai", 3));

        for (Veicolo v : garage) {
            v.descrivi();
        }
    }
}
