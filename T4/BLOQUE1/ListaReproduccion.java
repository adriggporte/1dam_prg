import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ListaReproduccion {
    Scanner scanner = new Scanner(System.in);
    List<String> listaCanciones= new ArrayList<>(List.of("Imagine", "Halo", "Believer","Yellow", "Numb"));
    static void main() {

    }

    static void menu() {
        System.out.println("""
                MENÚ LISTA REPRODUCCIONES
                -------------------------
                1. Añadir canción al final
                2. Añadir canción indicando posición
                3. Eliminar canción por título
                4. Sustituir canción por otra
                5. Buscar canción
                6. Mostrar lista
                7. Salir
                """);

    }
}