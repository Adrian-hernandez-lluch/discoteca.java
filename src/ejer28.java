import java.util.Scanner;
public class ejer28 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num1,resultado=1;
        System.out.println("Introduce el número entero: ");
        num1= sc.nextInt();
        for(int i=1;i<=num1;i++){
            if(i>0){
                resultado*=i;

            }
        } System.out.println("El factorial de " + num1 + " es: " + resultado);
    }
}