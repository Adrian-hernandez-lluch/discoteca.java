import java.util.Scanner;
public class ejer26{
    public static void main() {
        Scanner sc = new Scanner(System.in);
        int num1, resultado;
        System.out.println("Introduce el valor del número: ");
        num1=sc.nextInt();
        for(int i=0;i<=10;i++){
            resultado=num1*i;
            System.out.println(num1+"x"+i+"="+resultado);
        }
    }
}