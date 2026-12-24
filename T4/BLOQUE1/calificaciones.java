import java.text.CollationElementIterator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class calificaciones {
    static List<Integer> listaCalificaciones = new ArrayList<>(List.of(7, 4, 9, 3, 6, 9, 5, 8, 2, 10));
    public static String menu() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("""
                MAIN MENÚ
                *********
                1. Estadísticas
                2. Contar aprobados/suspensos
                3. Sustituir suspendidos por 5
                4. Ordenar de mayor a menor
                5. Mostrar en descencente
                6. Mezclar
                7. Salir
                Selecciona una de las 6 opciones:
                """);
        return scanner.nextLine();
    }
    public static void calcEstadisticas() {
        Integer med = 0;
        Integer max = Collections.max(listaCalificaciones);
        Integer min = Collections.min(listaCalificaciones);
        for (Integer calificacion : listaCalificaciones) {
            med += calificacion;
        }
        med = med / listaCalificaciones.size();
        System.out.println("Media: "+med);
        System.out.println("Máxima: "+max);
        System.out.println("Mínima: "+min);
    }
    public static void contarCalificaciones() {
        Integer aprob = 0;
        Integer susp = 0;
        for (Integer calificacion : listaCalificaciones) {
            if (calificacion >= 5) {
                aprob++;
            } else {
                susp++;
            }
        }
        System.out.println("Aprobados: "+aprob);
        System.out.println("Suspensos: "+susp);
    }
    public static void sustituirSuspensos() {
        for (int i = 0; i < listaCalificaciones.size(); i++) {
            if (listaCalificaciones.get(i) < 5) {
                listaCalificaciones.set(i, 5);
            }
        }
    }
    public static void ordenarCalificaciones() {Collections.sort(listaCalificaciones);}
    public static void mostrarDescendente() {
        List<Integer> listaCalificacionesReves = new ArrayList<>(listaCalificaciones);
        listaCalificacionesReves.sort(Collections.reverseOrder());
        System.out.println(listaCalificacionesReves);
    }
    public static void mezclar() {
        Collections.shuffle(listaCalificaciones);
    }

    static void main() {
        Scanner scanner = new Scanner(System.in);
        boolean menuContinuar = true;
        while (menuContinuar) {
            String op = menu();
            switch (op) {
                case "1" -> calcEstadisticas();
                case "2" -> contarCalificaciones();
                case "3" -> sustituirSuspensos();
                case "4" -> ordenarCalificaciones();
                case "5" -> mostrarDescendente();
                case "6" -> mezclar();
                case "7" -> menuContinuar = false;
                default -> System.out.println("Debes seleccionar una de las 7 opciones.");
            }
        }
    }
}
