import java.util.Scanner;
public class ejer1Antoniaparte3 {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.println("Introduce el numero 1");
        int num1= sc.nextInt();
        System.out.println("Introduce el número 2");
        int num2 = sc.nextInt();
       int multi= multiplicacion(num1,num2);
        System.out.println("El resultado de la multiplicación =" + multiplicacion(num1,num2));
        System.out.println("El resultado es "+multi);
    }
    public static int multiplicacion(int num1 , int num2){
        return num1*num2;
    }
}
