public class Coche extends Vehiculo {
    private int numeroPuertas;

    public Coche(String matricula, String marca, String modelo, double precioBaseDia, int numeroPuertas) {
        super(matricula, marca, modelo, precioBaseDia);
        this.numeroPuertas = numeroPuertas;
    }


    @Override
    public double calcularPrecioAlquiler(int dias) {
        if(isAlquilado()) return 0;

        double precioTotal = getPrecioBaseDia() * dias;

        if (this.numeroPuertas == 5){
            precioTotal = precioTotal + (precioTotal * 0.10);
        }
        return precioTotal;
    }
}