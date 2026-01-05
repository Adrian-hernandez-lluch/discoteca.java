import java.util.Scanner;
public class ejer44 {
    public static void main() {
        Scanner sc = new Scanner(System.in);
        int coste=210;
        int[] monedas= {50,20,10,5,2,1};
        int cambioRestante;
        int numMonedas;
        System.out.println("Introduce el precio en centimos:");
        int dinero=sc.nextInt();
        for(int i=0;i< monedas.length;i++){
            numMonedas=dinero/monedas[i];
            cambioRestante=dinero%monedas[i];
            System.out.println("Te devuelvo "+numMonedas +" de "+monedas[i]);
        }
    }
}