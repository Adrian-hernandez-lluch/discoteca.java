import java.util.Scanner;
public class Fizz_Buzz {
    public static void main() {
        Scanner sc = new Scanner(System.in);
        int num;
        System.out.println("Introduce un número: ");
        num = sc.nextInt();
        for (int i=1; i <= num; i++) {
            System.out.println(i);
            if (i % 3 == 0 && i % 5 == 0) {
                System.out.println("FuzzBuzz");
            } else if (i % 3 == 0) {
                    System.out.println("Fizz");
                } else if (i % 5 == 0){
                    System.out.println("Buzz");
            }else{
                System.out.println();
            }
        }
    }
}