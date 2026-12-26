import java.util.*;

public class GestionTrabajos {
    static Queue<Integer> listaTrabajos;

    static void main() {
        listaTrabajos = new PriorityQueue<>(Comparator.reverseOrder());
        listaTrabajos.addAll(List.of(3, 8, 2, 9, 5, 8, 1));
        boolean menuContinuar = true;
        while (menuContinuar) {
            String op = menu();
            switch (op) {
                case "1" -> {
                    if (!listaTrabajos.isEmpty()) {
                        mostrarPrioritario();
                    } else {
                        System.out.println("La lista de tareas tiene menos de tres elementos.");
                    }
                }
                case "2" -> {
                    if (listaTrabajos.size()>=3) {
                        procesarTres();
                    } else {
                        System.out.println("La lista de tareas está vacia.");
                    }
                }
                case "3" -> nuevaSolicitud();
                case "4" -> mostrarPendientes();
                case "5" -> {
                    if (!listaTrabajos.isEmpty()) {
                        vaciarLista();
                    } else {
                        System.out.println("La lista de tareas está vacia.");
                    }
                }
                case "6" -> menuContinuar = false;
                default -> System.out.println("Debes seleccionar una de las 6 opciones.");
            }
        }

    }
    static void mostrarPrioritario() {
        System.out.println("Documento de mayor prioridad: "+listaTrabajos.peek());
    }
    static void procesarTres() {
        for (int i = 0; i < 3; i++) {
            System.out.println("Documento "+listaTrabajos.poll()+" procesado");
        }
    }
    static void nuevaSolicitud() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce el nivel de prioridad (del 1 al 10): ");
        Integer prioridad = Integer.parseInt(sc.nextLine());
        if (prioridad>=1 && prioridad<=10) {
            listaTrabajos.offer(prioridad);
        } else {
            System.out.println("Debe estar entre el 1 y el 10");
        }
    }
    static void mostrarPendientes() {
        System.out.println("Quedan "+listaTrabajos.size()+" documentos pendientes");
    }
    static void vaciarLista() {
        while (!listaTrabajos.isEmpty()) {
            System.out.println("Documento "+listaTrabajos.poll()+" procesado");
        }
        System.out.println("Lista de trabajos procesada");
    }
    static String menu() {
        Scanner sc = new Scanner(System.in);
        System.out.println("""
                MAIN MENÚ
                ·········
                1. Mostrar documento con mayor prioridad
                2. Procesar tres más urgentes
                3. Nueva impresión
                4. Documentos pendientes
                5. Procesar todas las solicitudes
                6. Salir
                """);
        return sc.nextLine();
    }

}
