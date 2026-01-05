import java.util.ArrayList;
import java.util.Scanner;

public class GestorDeudaClientes {
    public static void main(String[] args){

        Scanner sc=new Scanner(System.in);
        ArrayList<String>clientes=new ArrayList<>();
        ArrayList<Integer>deudas=new ArrayList<>();
        clientes.add("Lucas");
        clientes.add("Marcos");
        clientes.add("Luis");
        clientes.add("Miguel");

        deudas.add(200);
        deudas.add(100);
        deudas.add(20);
        deudas.add(130);
        int opcion;
        do {
            System.out.println("Introduce la opción del menu (1-6):");
             opcion= sc.nextInt();
            switch (opcion){
                case 1:
                    anyadirCliente(sc ,clientes, deudas);
                    break;
                case 2:
                    eliminarCliente(sc,clientes,deudas);
                    break;
                case 3:
                    ConsultarListado(clientes,deudas);
                    break;
                case 4:
                    ConsultarSaldoCliente(sc,clientes,deudas);
                    break;
                case 5:
                    modificarDeuda(sc,clientes,deudas);
                    break;
                case 6:
                    System.out.println("Has salido del menu.");
                    break;
                default:
                    System.out.println("ERROR. OPCIÓN INCORRECTA");
            }
        }while (opcion>=1&&opcion<6);
    }

    private static void modificarDeuda(Scanner sc, ArrayList<String> clientes, ArrayList<Integer> deudas) {
        System.out.println("Que cliente quieres elegir?");
        sc.nextLine();
        String clienteElegido=sc.nextLine();
        if (clientes.contains(clienteElegido)){
            int indice= clientes.indexOf(clienteElegido);
            System.out.println("Que  cantidad de deuda quieres introducir a este cliente?");
            int deuda=sc.nextInt();
            deudas.set(indice,deuda);
        }
    }

    private static void ConsultarSaldoCliente(Scanner sc, ArrayList<String> clientes, ArrayList<Integer> deudas) {
        System.out.println("De cual cliente quieres consultar el saldo?");
        sc.nextLine();
        String nombreConsulta=sc.nextLine();
        if (clientes.contains(nombreConsulta)){
            int indice= clientes.indexOf(nombreConsulta);
            System.out.println("El cliente "+clientes.get(indice)+" tiene una deuda de -> "+deudas.get(indice));
        }
    }

    public static void anyadirCliente(Scanner sc, ArrayList<String>clientes, ArrayList<Integer>deudas){
        System.out.println("Indica el nombre del cliente que queremos añadir:");
        sc.nextLine();
         String nombre=sc.nextLine();
         if (clientes.contains(nombre)){
             System.out.println("Error. El cliente ya existe.");
         }else {
             clientes.add(nombre);
             System.out.println("Que deuda tiene este nuevo cliente?");
             int nuevaDeuda= sc.nextInt();
             deudas.add(nuevaDeuda);
         }
    }

    public static void ConsultarListado(ArrayList<String>clientes,ArrayList<Integer>deudas){
        for (int i = 0; i < clientes.size() ; i++) {
            System.out.println("El cliente -> "+clientes.get(i)+" tiene una deuda de -> "+deudas.get(i));
        }
    }

    public static void eliminarCliente( Scanner sc,ArrayList<String>clientes,ArrayList<Integer>deudas){
        System.out.println("Que cliente quieres eliminar?");
        sc.nextLine();
       String clienteEliminado=sc.nextLine();
       if (clientes.contains(clienteEliminado)){
           int indice = clientes.indexOf(clienteEliminado);
           clientes.remove(indice);
           deudas.remove(indice);
       }else {
           System.out.println("El cliente indicado no esta en la lista.");
       }
    }

}
