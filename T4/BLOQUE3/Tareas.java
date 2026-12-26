import java.util.List;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Scanner;

public class Tareas {
    static Queue<Integer> listaTareas = new PriorityQueue<>(List.of(5, 2, 8, 1, 4, 2, 7));
    static void tareasPendientes() {
        System.out.println("Quedan "+listaTareas.size()+" tareas pendientes");
    }
    static void insertarTarea() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce el nivel de prioridad (del 1 al 10): ");
        Integer prioridad = Integer.parseInt(sc.nextLine());
        if (prioridad>=1 && prioridad<=10) {
            listaTareas.offer(prioridad);
        } else {
            System.out.println("Debe estar entre el 1 y el 10");
        }
    }
    static void consultarNextTarea() {
        System.out.println("Siguiente tarea: "+listaTareas.peek());
    }
    static void procesarTarea() {
        System.out.println("Tarea "+listaTareas.poll()+" procesada");
    }
    static void procesarLista() {
        System.out.println("Procesando lista de tareas...");
        while (!listaTareas.isEmpty()) {
            System.out.println("Tarea "+listaTareas.poll()+" procesada");
        }
        System.out.println("Lista procesada y vaciada");
    }
    static String menu() {
        Scanner sc = new Scanner(System.in);
        System.out.println("""
                MAIN MENÚ
                ·········
                1. Insertar tarea
                2. Consultar siguiente tarea
                3. Procesar tarea
                4. Mostrar tareas pendientes
                5. Procesar todas las tareas
                6. Salir
                """);
        return sc.nextLine();
    }

    static void main() {
        Scanner scanner = new Scanner(System.in);
        boolean menuContinuar = true;
        while (menuContinuar) {
            String op = menu();
            switch (op) {
                case "1" -> insertarTarea();
                case "2" -> {
                    if (!listaTareas.isEmpty()) {
                        consultarNextTarea();
                    } else {
                        System.out.println("La lista de tareas está vacia.");
                    }
                }
                case "3" -> {
                    if (!listaTareas.isEmpty()) {
                        procesarTarea();
                    } else {
                        System.out.println("La lista de tareas está vacia.");
                    }
                }
                case "4" -> tareasPendientes();
                case "5" -> {
                    if (!listaTareas.isEmpty()) {
                        procesarLista();
                    } else {
                        System.out.println("La lista de tareas está vacia.");
                    }
                }
                case "6" -> menuContinuar = false;
                default -> System.out.println("Debes seleccionar una de las 6 opciones.");
            }
        }
    }
}
