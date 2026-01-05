import java.util.Scanner;
public class funciones {
    public static int leerEnteroPositivo(Scanner sc){
        int valor;
        do {
            System.out.println("Introduce un número positivo");
            valor= sc.nextInt();
            if(valor<0){
             System.out.println("Valor incorrecto");
            }
        } while(valor<0) ;
        return valor=0;
    }
    public static void main(String[]args) {
        Scanner sc = new Scanner(System.in);
        int x,y;
        x=leerEnteroPositivo(sc);
        y= leerEnteroPositivo(sc);

        System.out.println(x+y);
    }
}