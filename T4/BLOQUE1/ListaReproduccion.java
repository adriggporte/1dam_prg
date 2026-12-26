import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ListaReproduccion {
    static List<String> listaCanciones= new ArrayList<>(List.of("Imagine", "Halo", "Believer","Yellow", "Numb"));
    static void main() {
        Scanner scanner = new Scanner(System.in);
        boolean menuContinuar = true;
        while (menuContinuar) {
            String op = menu();
            switch (op) {
                case "1" -> anadirCancion();
                case "2" ->{
                    System.out.println("Introduce la posición de la canción:");
                    int index = scanner.nextInt()-1;
                    anadirCancion(index);
                }
                case "3" -> eliminarCancion();
                case "4" -> sustituirCancion();
                case "5" -> buscarCancion();
                case "6" -> mostrarLista();
                case "7" -> moverCancion();
                case "8" -> menuContinuar = false;
                default -> System.out.println("Debes seleccionar una de las 8 opciones.");
            }
        }
    }

    static String menu() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("""
                MENÚ LISTA REPRODUCCIONES
                -------------------------
                1 - Añadir canción al final
                2 - Añadir canción indicando posición
                3 - Eliminar canción por título
                4 - Sustituir canción por otra
                5 - Buscar canción
                6 - Mostrar lista
                7 - Mover canción de posición
                8 - Salir
                """);
        System.out.println("Selecciona una de las 7 opciones:");
        return scanner.nextLine().trim();
    }

    static void anadirCancion() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Introduce el título de la canción:");
        String cancion = scanner.nextLine().trim();
        listaCanciones.add(cancion);
    }

    static void anadirCancion(int indice) {
        Scanner scanner = new Scanner(System.in);
        if (indice>=listaCanciones.size() || indice < 0) {
            System.out.println("Acción denegada. Índice indicado fuera del rango.");
            return;
        }
        System.out.println("Introduce el título de la canción:");
        String cancion = scanner.nextLine().trim();
        listaCanciones.add(indice, cancion);
    }

    static void eliminarCancion() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Introduce la canción a eliminar:");
        String cancionEliminar = scanner.nextLine().trim();
        if (listaCanciones.remove(cancionEliminar)) {
            System.out.println("Canción "+cancionEliminar+" eliminada correctamente.");
        } else {
            System.out.println("Canción "+cancionEliminar+" no encontrada. No se pudo eliminar.");
        }
    }

    static void sustituirCancion() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Introduce la canción a sustituir:");
        String antigua = scanner.nextLine().trim();
        if (listaCanciones.contains(antigua)) {
            System.out.println("Introduce la nueva canción:");
            String nueva = scanner.nextLine().trim();
            listaCanciones.set(listaCanciones.indexOf(antigua), nueva);
            return;
        }
        System.out.println("Canción "+antigua+" no encontrada. No se pudo sustituir.");
    }

    static void buscarCancion() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Introduce la canción:");
        String cancionBuscar = scanner.nextLine().trim();
        if (listaCanciones.contains(cancionBuscar)) {
            System.out.println("Canción "+ cancionBuscar+" encontrada.");
            System.out.println("Posición en la lista: "+listaCanciones.indexOf(cancionBuscar));
            return;
        }
        System.out.println("canción no encontrada");
    }

    static void mostrarLista() {
        int pos = 0;
        for (String cancion : listaCanciones) {
            System.out.println("Canción: "+cancion);
            System.out.println("Posición: "+pos);
            pos++;
        }
    }

    static void moverCancion() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Introduce la canción: ");
        String cancion = scanner.nextLine().trim();
        if (listaCanciones.contains(cancion)) {
            System.out.println("Introduce la nueva posición: ");
            int index = scanner.nextInt()-1;
            if (index>=listaCanciones.size() || index < 0) {
                System.out.println("Índice inválido.");
            } else {
                listaCanciones.remove(cancion);
                listaCanciones.add(index, cancion);
                System.out.println("Canción añadida correctamente.");
            }
        } else {
            System.out.println("No se ha encontrado la canción.");
        }

    }
}