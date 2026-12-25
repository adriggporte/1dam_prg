import java.util.*;

public class AsistentesEvento {
    static List<String> listaPrueba = new ArrayList<>(List.of("A01", "A02", "A03", "A02", "A04", "A01", "A05"));
    static Set<String> identificadores = new HashSet<>();

    public static void registrarIdentificadores() {
        for (String e : listaPrueba) {
            if (identificadores.add(e)) {
                System.out.println("Identificador "+e+" añadido");
            } else {
                System.out.println("Identificador "+e+" duplicado");
            }
        }
    }
    public static void mostrarAsistentes() {
        System.out.println("Total de asistentes únicos: "+identificadores.size());
    }
    public static void consultarAsistente() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce el asistente a consultar:");
        String consulta = sc.nextLine();
        if (identificadores.contains(consulta)) {
            System.out.println("El identificador se encuentra entre los asistentes.");
        } else {
            System.out.println("El identificador no se encuentra entre los asistentes.");
        }
    }
    public static void eliminarIdentificador() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce el asistente a consultar:");
        String consulta = sc.nextLine();
        if (identificadores.remove(consulta)) {
            System.out.println("Identificador eliminado correctamente");
        } else {
            System.out.println("Identificador no encontrado");
        }
    }
    public static void mostrarIdentificadores() {
        System.out.println("Identificadores:");
        for (String identificador : identificadores) {
            System.out.println(identificador);
        }
    }
    public static String menu(){
        Scanner sc = new Scanner(System.in);
        System.out.println("""
                MAIN MENÚ
                ---------
                1. Registrar identificadores
                2. Total identificadores
                3. Consultar identificador
                4. Eliminar identificador
                5. Mostrar identificadores
                6. Salir
                Selecciona una opción:
                """);
        return sc.nextLine();
    }
    static void main() {
        boolean asistentesIdentificados = false;
        boolean menuContinuar = true;
        while (menuContinuar) {
            String op = menu();
            switch (op) {
                case "1" -> {
                    registrarIdentificadores();
                    asistentesIdentificados = true;
                }
                case "2" -> {
                    if (!asistentesIdentificados) {
                        System.out.println("Primero debe registrar los asistentes");
                        continue;
                    }
                    mostrarAsistentes();
                }
                case "3" -> {
                    if (!asistentesIdentificados) {
                        System.out.println("Primero debe registrar los asistentes");
                        continue;
                    }
                    consultarAsistente();
                }
                case "4" -> {
                    if (!asistentesIdentificados) {
                        System.out.println("Primero debe registrar los asistentes");
                        continue;
                    }
                    eliminarIdentificador();
                }
                case "5" -> {
                    if (!asistentesIdentificados) {
                        System.out.println("Primero debe registrar los asistentes");
                        continue;
                    }
                    mostrarIdentificadores();
                }
                case "6" -> menuContinuar = false;
                default -> System.out.println("Debes seleccionar una de las 6 opciones");
            }
        }
    }
}
