import java.util.Scanner;
public class ejer45arrive {
    public static void main() {
        Scanner sc = new Scanner(System.in);
        int[] x={20,10,5};
        if(x[0] > x[1]){
            int aux = x[1];
            x[1]=x[0];
            x[0]=aux;
        }
        if(x[1] > x[2]) {
            int aux = x[2];
            x[2] = x[1];
            x[1] = aux;
        }
        if(x[0] > x[1]) {
            int aux = x[1];
            x[1] = x[0];
            x[0] = aux;
        }
    }
}