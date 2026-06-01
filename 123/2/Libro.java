public class Libro extends MaterialBiblioteca{

    private String autor;

    public final int MAX_DIAS = 30;

    public Libro(String codigo, String titulo, String autor) {
        super(codigo, titulo);
        this.autor = autor;
    }

    public String getAutor(){
        return autor;
    }


    @Override
    public boolean prestar (int dias) throws FinPrestamoException {
        if (dias > MAX_DIAS){
            throw new FinPrestamoException("Error, un libro no se puede prestar más de 30 días");
        }
        return super.prestar(dias);
    }
}
