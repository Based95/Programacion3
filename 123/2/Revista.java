public class Revista extends MaterialBiblioteca{

    private int numeroEdicion;

    public final int MAX_DIAS = 7;

    public Revista(String codigo, String titulo, int numeroEdicion) {
        super(codigo, titulo);
        this.numeroEdicion = numeroEdicion;
    }

    public int getNumeroEdicion() {
        return numeroEdicion;
    }

    @Override
    public boolean prestar (int dias) throws FinPrestamoException{
        if(dias > MAX_DIAS){
            throw new FinPrestamoException("Error, una revista no se puede prestar más de 10 días");
        }
        return super.prestar(dias);
    }
}
