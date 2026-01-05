import java.util.Scanner;
public class otra_Vez {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num1,num2,acu;
        String respuesta;
        do {
            System.out.println("Introduce el primer número:");
            num1=sc.nextInt();
            System.out.println("Introduce el segundo número:");
            num2=sc.nextInt();
            acu=num1+num2;
            System.out.println("El resultado de la suma es "+acu);
            sc.nextLine();
            System.out.println("¿Desea hacer otra suma?");
            respuesta= sc.nextLine();
        }while(respuesta.equalsIgnoreCase("Si"));
    }
}