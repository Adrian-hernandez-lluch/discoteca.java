import java.util.Scanner;
public class ejer2Antoniaparte3 {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.println("Que edad tienes?");
        int edad= sc.nextInt();
        MayordeEdad(edad);
    }
    public static boolean esMayordeEdad(int edad){
        if (edad>=18){
            return true;
        }else {
            return false;
        }
    }
    public static void MayordeEdad(int edad){
        if (esMayordeEdad(edad)){
            System.out.println("Eres mayor de edad");
        }else {
            System.out.println("No eres mayor de edad");
        }
    }
}
