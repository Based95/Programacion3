import java.util.ArrayList;

public class Principal {

    static void main(String[] args) {

        ArrayList<Vehiculo> flota = new ArrayList<>();

        flota.add(new Coche("123ASD", "Toyota", "Corolla", 30.0, 5));
        flota.add(new Coche("656756ASDF", "Seat", "ibiza", 25.0, 3));
        flota.add(new Furgoneta("89456JS", "Ford", "transit", 50.0, 1200));

        for (Vehiculo v : flota){

            System.out.println("Matricula: " +v.getMatricula() + " Tipo: " + v.getClass().getSimpleName() +
                    " Precio por 3 días: " +v.calcularPrecioAlquiler(3) + " €");
        }


    }
}
