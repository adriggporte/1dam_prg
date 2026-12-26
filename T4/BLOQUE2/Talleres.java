import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

public class Talleres {
    static Set<String> tallerJava = new HashSet<>(List.of("Ana","Luis","Marta","Pablo","Eva"));
    static Set<String> tallerPython = new HashSet<>(List.of("Marta","Eva","Carlos","Lucía","Ana"));
    static String menu() {
        Scanner sc = new Scanner(System.in);
        System.out.println("""
                MAIN MENÚ
                /////////
                1. Mostrar todos los estudiantes
                2. Mostrar inscritos en ambos talleres
                3. Mostrar inscritos en taller Java
                4. Mostrar inscritos en taller Python
                5. Mostrar estudiantes en un único taller
                6. Salir
                Selecciona una de las 6 opciones:
                """);
        return sc.nextLine();

    }
    static void totalEstudiantes() {
        Set<String> total = new HashSet<>(tallerJava);
        total.addAll(tallerPython);
        System.out.print("Estudiantes en total: ");
        for (String alumno : total) {
            System.out.print(alumno+", ");
        }

    }
    static void ambosTalleres() {
        Set<String> ambos = new HashSet<>(tallerJava);
        ambos.retainAll(tallerPython);
        System.out.print("Estudiantes en ambos talleres: ");
        for (String alumno : ambos) {
            System.out.print(alumno+", ");
        }
    }
    static void estudiantesJava() {
        Set<String> java = new HashSet<>(tallerJava);
        java.removeAll(tallerPython);
        System.out.print("Estudiantes en taller Java: ");
        for (String alumno : java) {
            System.out.print(alumno+", ");
        }
    }
    static void estudiantesPython() {
        Set<String> python = new HashSet<>(tallerPython);
        python.removeAll(tallerJava);
        System.out.print("Estudiantes en taller Java: ");
        for (String alumno : python) {
            System.out.print(alumno+", ");
        }
    }
    static void alumnosExclusivos() {
        Set<String> exclusivos = new HashSet<>();
        for (String alumno : tallerPython) {
            if (tallerJava.contains(alumno)) {
                continue;
            }
            exclusivos.add(alumno);
        }
        for (String alumno : tallerJava) {
            if (tallerPython.contains(alumno)) {
                continue;
            }
            exclusivos.add(alumno);
        }
        System.out.print("Estudiantes en exclusivos de un taller: ");
        for (String alumno : exclusivos) {
            System.out.print(alumno+", ");
        }
        System.out.println("Cantidad total: "+exclusivos.size());
    }

    static void main() {
        Scanner scanner = new Scanner(System.in);
        boolean menuContinuar = true;
        while (menuContinuar) {
            String op = menu();
            switch (op) {
                case "1" -> totalEstudiantes();
                case "2" -> ambosTalleres();
                case "3" -> estudiantesJava();
                case "4" -> estudiantesPython();
                case "5" -> alumnosExclusivos();
                case "6" -> menuContinuar = false;
                default -> System.out.println("Debes seleccionar una de las 6 opciones.");
            }
        }
    }
}
