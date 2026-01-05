import java.util.Scanner;
public class ejer29 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num1;
        do {
            System.out.println("Introduce el número: ");
            num1= sc.nextInt();
            if(num1>0){
                System.out.println(num1);
            }
        }while(num1!=0);
        System.out.println("Fin del programa");
    }
}