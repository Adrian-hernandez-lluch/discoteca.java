
import java.util.*;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;

public class LogisticaSantaClaus {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        HashMap<String, Double> poblacion = new HashMap<>();
        poblacion.put("Benifairó", 500.0);
        poblacion.put("Gilet", 1000.0);
        poblacion.put("Canet", 1800.0);
        poblacion.put("Faura", 950.0);
        poblacion.put("Sagunto", 20000.0);

        HashSet<String> registro = new HashSet<>();

        int opcion;
        do {
            System.out.println();
            System.out.println("--- SANTA MAPS ---");
            System.out.println("1) Añadir población\n" +
                    "2) Visitar población\n" +
                    "3) Calcular ruta\n" +
                    "4) Resumen reparto\n" +
                    "5) Salir\n");

            System.out.println("Indica la opción del menu.(1-5)");
            opcion = sc.nextInt();
            sc.nextLine(); // <- MUY IMPORTANTE: limpia el Enter pendiente

            switch (opcion) {
                case 1:
                    anyadirPoblacion(sc, poblacion);
                    break;
                case 2:
                    visitarPoblacion(sc, poblacion, registro);
                    break;
                case 3:
                    calcularRuta(poblacion, registro);
                    break;
                case 4:
                    resumenReparto(poblacion, registro);
                    break;
                case 5:
                    System.out.println("Has salido del menu");
                    break;
                default:
                    System.out.println("ERROR. OPCIÓN NO VÁLIDA");
                    break;
            }
        } while (opcion >= 1 && opcion < 5);

        sc.close();
    }

    public static void anyadirPoblacion(Scanner sc, HashMap<String, Double> poblacion) {
        System.out.println("Indica el nombre de la ubicación que quieres añadir:");
        String ubicacion = sc.nextLine();

        System.out.println("Indica los milisegundos (ms) de esta ubicación:");
        double ms = sc.nextDouble();
        sc.nextLine(); // limpia Enter

        if (poblacion.containsKey(ubicacion)) {
            System.out.println("Esta ubicación ya esta introducida");
        } else {
            poblacion.put(ubicacion, ms);
            System.out.println("Ubicación añadida correctamente.");
        }
    }

    public static void visitarPoblacion(Scanner sc, HashMap<String, Double> poblacion, HashSet<String> registro) {
        System.out.println("Indica el nombre de la población que quieres visitar:");
        String lugar = sc.nextLine();
        System.out.println();

        if (poblacion.containsKey(lugar)) {
            System.out.println("--- VISITAR POBLACIÓN ---");
            System.out.println("- La población visitada: " + lugar);
            System.out.println("Población visitada con éxito");
            registro.add(lugar);
        } else {
            System.out.println("Esta población no existe en el registro.");
        }
    }

    public static void calcularRuta(HashMap<String, Double> poblacion, HashSet<String> registro) {
        System.out.println("\n--- RUTA DE SANTA ---\n");

        // 1) Crear lista SOLO con las pendientes (NO visitadas)
        ArrayList<String> ruta = new ArrayList<>();
        for (String nombre : poblacion.keySet()) {
            if (!registro.contains(nombre)) {
                ruta.add(nombre);
            }
        }

        // Si no hay pendientes
        if (ruta.size() == 0) {
            System.out.println("No quedan poblaciones pendientes.");
            System.out.println("- Tiempo estimado: 0 ms");
            return;
        }

        // 2) Ordenar por milisegundos (de menor a mayor)
        Collections.sort(ruta, new Comparator<String>() {
            public int compare(String c1, String c2) {
                double t1 = poblacion.get(c1);
                double t2 = poblacion.get(c2);

                if (t1 < t2) return -1;
                if (t1 > t2) return 1;
                return 0;
            }
        });

        // 3) Imprimir ruta como: [A]->[B]->[C]
        double total = 0;
        for (int i = 0; i < ruta.size(); i++) {
            String ciudad = ruta.get(i);
            total += poblacion.get(ciudad);

            System.out.print("[" + ciudad + "]");
            if (i < ruta.size() - 1) {
                System.out.print("->");
            }
        }
        System.out.println();

        // 4) Formato 23.750 (con punto de miles)
        DecimalFormatSymbols sym = new DecimalFormatSymbols();
        sym.setGroupingSeparator('.');
        DecimalFormat df = new DecimalFormat("#,##0", sym);

        System.out.println(" - Tiempo estimado: " + df.format(Math.round(total)) + " ms");
    }

    public static void resumenReparto(HashMap<String, Double> poblacion, HashSet<String> registro) {
        System.out.println("\n--- RESUMEN REPARTO ---");

        int totalPoblaciones = poblacion.size();
        int visitadas = registro.size();
        int pendientes = totalPoblaciones - visitadas;

        double tiempoTotalVisitadas = 0.0;
        for (String ciudad : registro) {
            tiempoTotalVisitadas += poblacion.get(ciudad);
        }

        System.out.println("Total de poblaciones: " + totalPoblaciones);
        System.out.println("Visitadas: " + visitadas);
        System.out.println("Pendientes: " + pendientes);
        System.out.println("Tiempo total (ms) de las visitadas: " + tiempoTotalVisitadas);

        System.out.println("Lista de visitadas:");
        if (registro.isEmpty()) {
            System.out.println("Ninguna todavía.");
        } else {
            for (String c : registro) {
                System.out.println("- " + c);
            }
        }
    }
}


