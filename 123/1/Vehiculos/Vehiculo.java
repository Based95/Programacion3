public abstract class Vehiculo {

    private String matricula;
    private String marca;
    private String modelo;
    private double precioBaseDia;
    private boolean alquilado;

    public Vehiculo(String matricula, String marca, String modelo, double precioBaseDia) {
        this.matricula = matricula;
        this.marca = marca;
        this.modelo = modelo;
        this.precioBaseDia = precioBaseDia;
        this.alquilado = false;
    }

    public String getMatricula() {
        return matricula;
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public double getPrecioBaseDia() {
        return precioBaseDia;
    }

    public boolean isAlquilado() {
        return alquilado;
    }

    public abstract double calcularPrecioAlquiler(int dias);

    public boolean alquilar(){
        if (this.alquilado) {
            return false;
        } this.alquilado = true;
        return true;
    }
}