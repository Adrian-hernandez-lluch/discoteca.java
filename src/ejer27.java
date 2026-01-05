import java.util.Scanner;
public class ejer27 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int num1,resultado=0;
        do {
            System.out.println("Introduce un número");
            num1= sc.nextInt();
            if(num1>=0){
                resultado+=num1;
            }
        }while(num1>=0);
        System.out.println("La suma de todos los positivos= "+resultado);
    }
}
