import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

public class Agenda {
    public static void main(String[] args){
        ArrayList<String> agenda= new ArrayList<>();
        Scanner sc= new Scanner(System.in);
        boolean salir=false;
        System.out.println("Bienvenido a la agenda");
        do {
            imprimirMenu();
            System.out.println("Introduce la opción:");
            int opcion= sc.nextInt();
            switch (opcion){
                case 1:
                    anyadirContacto(sc , agenda);
                    break;
                case 2:
                    imprimirAgenda(agenda);
                    break;
                case 3:
                    actualizarContacto(sc, agenda);
                    break;
                case 4:
                    eliminarContacto(sc, agenda);
                    break;
                case 5:
                    System.out.println("Fin del programa");
                default:
                    System.out.println("Opción incorrecta");

            }

        }while (salir==false);
        String contacto1= "Alfonso;1234";
        agenda.add(contacto1);

        String partes[] = contacto1.split(";");
        System.out.println(partes[0]);
        System.out.println(partes[1]);
    }
    public static void imprimirMenu(){
        System.out.println();
        System.out.println("Opciones:");
        System.out.println("1- Añadir contactos");
        System.out.println("2- Imprimir agenda");
        System.out.println("3- Actualizar contactos");
        System.out.println("4- eliminar contactos");
        System.out.println("5- Fin del programa");
    }
    public static void anyadirContacto(Scanner sc,ArrayList<String>agenda){
        System.out.println("Introduce el nuevo contacto:");
        String nombre= sc.nextLine();
        System.out.println("Introduce el número del contacto");
        String numero= sc.nextLine();
        agenda.add(nombre+";"+numero);
    }
    public static void imprimirAgenda(ArrayList<String>agenda){
       for (String contacto:agenda){
           String[] partes= contacto.split(";");
           System.out.println("Nombre :"+ partes[0]+ "-> Teléfono"+partes[1]);
           System.out.println();
       }

    }
    public static void eliminarContacto(Scanner sc,ArrayList<String>agenda){
        System.out.println("Que contacto quieres eliminar?");
        String nombre= sc.nextLine();
        Iterator iterator= agenda.iterator();
        while(iterator.hasNext()){
            String contacto= iterator.next().toString();
            if (nombre.equalsIgnoreCase(contacto.split(";")[0])) {
                iterator.remove();
            }
        }
    }

    public static void actualizarContacto(Scanner sc,ArrayList<String>agenda){
        System.out.println("Que nombre quieres cambiar:");
        String nombre=sc.nextLine();
        int indice= buscarNombre(agenda, nombre);
        System.out.println("Dime el nuevo nombre");
        String nuevoNombre= sc.nextLine();
        System.out.println("Nuevo teléfono:");
        String nuevoTelefono=sc.nextLine();
        agenda.set(indice,nuevoNombre+";"+nuevoTelefono);
    }
    public static int buscarNombre(ArrayList<String>agenda, String nombre){
        for (int i = 0; i <agenda.size(); i++){
            if (agenda.get(i).contains(nombre)){
                return i;
            }
        }
        return -1;
    }
}
