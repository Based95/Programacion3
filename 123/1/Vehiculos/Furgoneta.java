public class Furgoneta extends Vehiculo {

    private double capacidadCarga;

    public Furgoneta(String matricula, String marca, String modelo, double precioBaseDia, double capacidadCarga) {
        super(matricula, marca, modelo, precioBaseDia);
        this.capacidadCarga = capacidadCarga;
    }

    @Override
    public double calcularPrecioAlquiler(int dias) {
        if (isAlquilado()) {
            return 0;
        }

        double precioTotal = getPrecioBaseDia() * dias;

        if (this.capacidadCarga > 1000) {
            precioTotal = precioTotal + (20 * dias);
        }
        return precioTotal;
    }
}
