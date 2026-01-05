import java.util.Scanner;
public class ejer33 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num;
        int sumaPar=0,sumaImpar=0;
        do {
            System.out.println("Intruduce el número entero positivo");
            num=sc.nextInt();
            if(num%2==0){
                sumaPar+=num;
            } else if (num%2!=0) {
                sumaImpar+=num;
            }
        }while(num>0);
        System.out.println("Suma de los números Par: "+sumaPar);
        System.out.println("Suma de los números Impar: "+sumaImpar);
    }
}