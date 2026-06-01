public class MaterialBiblioteca {

    private String codigo;
    private String titulo;
    private boolean prestado;
    private int diasPrestamo;

    public MaterialBiblioteca(String codigo, String titulo) {
        this.codigo = codigo;
        this.titulo = titulo;
        this.prestado = false;
        this.diasPrestamo = 0;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getTitulo() {
        return titulo;
    }

    public boolean isPrestado() {
        return prestado;
    }

    public int getDiasPrestamo() {
        return diasPrestamo;
    }

    public boolean prestar(int dias) throws FinPrestamoException {
        if (!this.prestado) {
            this.prestado = true;
            this.diasPrestamo = dias;
            return true;
        }
        return false;
    }
}
