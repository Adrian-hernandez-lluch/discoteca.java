import java.util.Scanner;
public class ejer4antoniaparte3 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Introduce el número 1");
        int num1= sc.nextInt();
        System.out.println("Introduce el número 2");
        int num2= sc.nextInt();
        System.out.println("Introduce el número 3");
        int num3= sc.nextInt();
        System.out.println();
        Mayores(num1,num2,num3);
    }
    public static boolean esMayor(int num1,int num2){
        if (num1>num2){
            return true;
        }else {
            return false;
        }
    }
    public static void Mayores(int num1,int num2,int num3){
        if (esMayor(num1,num2)){
            if (num3>num1){
                System.out.println(num3);
            }else {
                System.out.println(num1);
            }
        }else{
            if (num2>num3){
                System.out.println(num2);
            }else {
                System.out.println(num3);
            }
        }
    }
}
