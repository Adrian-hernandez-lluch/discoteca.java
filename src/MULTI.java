import java.util.Scanner;
public class MULTI {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int num1;
        int num2;
        int resultado;
        System.out.println("Introduce los valores del numero 1:");
        num1=sc.nextInt();
        System.out.println("Introduce los valores del numero 2:");
        num2=sc.nextInt();

        resultado = multiplicacion(num1,num2);

        System.out.println(resultado);

    }

    private static int multiplicacion(int num1, int num2) {
        /*int resultado;
        resultado=num1*num2;
        return resultado;*/

        return num1*num2;
    }

}
