
import java.util.Scanner;
public class numPrimos {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Introduce el tamaño del array:");
        int tam= sc.nextInt();
        int[] array = new int[tam];
        System.out.println("Introduce los números:");
        for (int i = 0; i < tam; i++) {
            array[i] = sc.nextInt();
        }
        int[] primos = filtraPrimos(array);
        System.out.println("Los siguientes números son primos:");
        for (int i = 0; i < primos.length; i++) {
            System.out.println(primos[i]);
        }
    }

    public static int[] filtraPrimos(int[] array) {

        int contador = 0;
        for (int i = 0; i < array.length; i++) {
            if (esPrimo(array[i])) {
                contador++;
            }
        }
        int[] resultado = new int[contador];
        int pos = 0;
        for (int i = 0; i < array.length; i++) {
            if (esPrimo(array[i])) {
                resultado[pos] = array[i];
                pos++;
            }
        }
        return resultado;
    }

    public static boolean esPrimo(int n) {
        if (n <= 1) {
            return false;
        }
        for (int i = 2; i < n; i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }
}

