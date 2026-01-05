import java.util.ArrayList;
import java.util.Scanner;

public class GestoriaCliente {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> clientes = new ArrayList<>();
        ArrayList<Double> deudas = new ArrayList<>();

        char opcion;
        do {
            imprimirmenu();
            System.out.print("Introduce la opción del menu: ");
            opcion = sc.next().charAt(0);
            sc.nextLine();
            switch (opcion) {
                case 'A':
                    anyadirCliente(sc, clientes, deudas);
                    break;

                case 'E':
                    eliminarCliente(sc, clientes, deudas);
                    break;

                case 'D':
                    consultarListado(clientes, deudas);
                    break;
                case 'C':
                    consultarSaldo(sc,clientes,deudas);
                    break;
                case 'M':
                    modificarDeuda(sc,clientes,deudas);
                    break;

                case 'S':
                    System.out.println("SALIENDO");
                    break;

                default:
                    System.out.println("Opción incorrecta");
                    break;


            }
        } while (opcion != 'S');

    }

    private static void modificarDeuda(Scanner sc,ArrayList<String> clientes, ArrayList<Double> deudas) {
        System.out.print("De quien quieres revisar la deuda: ");
        String nombreDeuda = sc.nextLine();
        for (int i = 0; i < clientes.size(); i++) {
            if (nombreDeuda.equalsIgnoreCase(clientes.get(i))) {
                System.out.print("La deuda de " + clientes.get(i) + " es de " + deudas.get(i));
                System.out.print("Introduce la nueva deuda:  ");
                double nuevaDeuda = sc.nextDouble();
                deudas.set(i, nuevaDeuda);
                System.out.println();
            }
        }
    }

    private static void consultarSaldo(Scanner sc, ArrayList<String> clientes, ArrayList<Double> deudas) {
        System.out.print("De quien quieres revisar la deuda: ");
        String nombreDeuda = sc.nextLine();
        for (int i = 0; i < clientes.size(); i++) {
            if (nombreDeuda.equalsIgnoreCase(clientes.get(i))){
                System.out.print("La deuda de " + clientes.get(i) + " es de " + deudas.get(i));
            } else {
                System.out.println("Cliente no encontrado");
            }
        }
    }

    private static void consultarListado(ArrayList<String> clientes, ArrayList<Double> deudas) {
        double totalDeudas = 0;
        System.out.println("--- ESTADO DE DEUDAS ---");
        System.out.printf("%-15s %10s\n", "CLIENTE", "DEUDA");
        System.out.println("-----------------------------");
        for (int i = 0; i < clientes.size(); i++) {
            System.out.printf("%-15s %10.2f €\n", clientes.get(i), deudas.get(i));
        }
        for (double d : deudas) {
            totalDeudas += d;
        }
        System.out.println("-----------------------------");
        System.out.println("TOTAL DEUDAS: " + totalDeudas);
    }

    private static void eliminarCliente(Scanner sc, ArrayList<String> clientes, ArrayList<Double> deudas) {
        System.out.print("Cual cliente quieres eliminar: ");
        String nombreEliminar = sc.nextLine();

        for (int i = 0; i < clientes.size(); i++) {
            String nombreActual = clientes.get(i);

            if (nombreActual.equalsIgnoreCase(nombreEliminar)) {
                clientes.remove(i);
                deudas.remove(i);

            } else {
                System.out.println("ERROR, el cliente no existe");
            }
        }
    }

    private static void anyadirCliente(Scanner sc, ArrayList<String> clientes, ArrayList<Double> deudas) { // AÑADIR CLIENTE
        System.out.print("Nombre del cliente: ");
        String nombreCliente = sc.nextLine();

        for (String n : clientes) {
            if (n.equalsIgnoreCase(nombreCliente)) {
                System.out.println("ERROR. Ya existe un cliente con este nombre");
            }
        }

        System.out.print("Pon la deuda de " + nombreCliente + ": ");
        double deudasCliente = sc.nextDouble();
        sc.nextLine();

        clientes.add(nombreCliente);
        deudas.add(deudasCliente);

    }

    private static void imprimirmenu() {
        System.out.println("""
                ===____MENU____===
                (A). Añadir cliente 
                (E). Eliminar cliente 
                (D). Consultar listado 
                (C). Consultar saldo cliente 
                (M). Modificar deuda 
                (S). Salir 
                ___________________
                """);

    }

}
