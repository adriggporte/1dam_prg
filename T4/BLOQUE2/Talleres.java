import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

public class Talleres {
    static Set<String> tallerjava = new HashSet<>(List.of("Ana","Luis","Marta","Pablo","Eva"));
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
        
    }
}
