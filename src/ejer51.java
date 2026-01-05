import java.util.Scanner;
public class ejer51 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String contrasenya;
        String contrasenyaCorrecta="1234";
        String Nuevacontrasenya;
        int opciones;
        System.out.println("Introduce la contraseña: ");
        contrasenya=sc.nextLine();
        if(contrasenya.equals(contrasenyaCorrecta)) {
            System.out.println("Que opción desea hacer? (1-3)");
            opciones = sc.nextInt();
            switch (opciones) {
                case 1:
                    System.out.println("--Cambiar contraseña--");
                    System.out.println();
                    System.out.println("Introduce la nueva contraseña: ");
                     Nuevacontrasenya= sc.nextLine();
                    break;
                case 2:

                        System.out.println("Entrando al sistema.");
                    break;
                case 3:
                    System.out.println("Salir del sistema.");
                    break;
            }
        }
    }
}
