import java.util.Scanner;
public class ejer45 {
    public static void main() {
        Scanner sc = new Scanner(System.in);
        double num1, num2, num3;

            System.out.println("Introduce el primer número");
            num1 = sc.nextDouble();
            System.out.println("Introduce el segundo número");
            num2 = sc.nextDouble();
            System.out.println("Introduce el tercer número");
            num3 = sc.nextDouble();
            if (num1>num2) {
                if (num2 > num3) {
                    System.out.println(num1 + "es mayor que + " + num2 + " es mayor que" + num3);
                } else if (num1 > num3) {
                    System.out.println(num1 + "es mayor que + " + num3 + " es mayor que" + num2);
                } else {
                    System.out.println(num3 + "es mayor que + " + num1 + " es mayor que" + num2);
                }
            }else if(num3>num2)  {
                System.out.println(num3 + "es mayor que + " + num2 + " es mayor que" + num1);
            }else if(num1>num3){
                System.out.println(num2 + "es mayor que + " + num1 + " es mayor que" + num3);
            }else{
                System.out.println(num2 + "es mayor que + " + num3 + " es mayor que" + num1);
            }
    }
}
