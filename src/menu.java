
import java.util.Scanner;
public class menu {
    public static void main() {
        Scanner sc = new Scanner(System.in);
        int opcion;
        System.out.println("Bienvenido al menu de interacción");
        System.out.println("Elije entre las opciones siguientes 1,2,3,4");
        opcion = sc.nextInt();
        switch  (opcion){
            case 1:
                System.out.println("Atacar");
                break;
            case 2:
                System.out.println("Defender");
                break;
            case 3:
                System.out.println("Usar posición ");
            case 4:
                System.out.println("Salir del juego");

            default:
                System.out.println("Elección no valida");




     }
    }
}