import java.util.ArrayList;

public class PrincipalBiblioteca {

    public static void main(String[] args) {

        ArrayList<MaterialBiblioteca> inventario = new ArrayList<>();

        inventario.add(new Libro("L-001", "Aprende Java", "Un autor cualquiera"));
        inventario.add(new Revista("R-001", "Programadores mensual", 45));

        try {
            System.out.println("Intentando prestar la revista por 10 días...");
            inventario.get(1).prestar(10);
            System.out.println("Prestamo realizado con éxito"); //no se llega a leer
        } catch (FinPrestamoException e){
            System.out.println("Error capturado! Motivo: " +e.getMessage());
        }
        System.out.println("El programa sigue funcionando correctamente.");
    }

}
