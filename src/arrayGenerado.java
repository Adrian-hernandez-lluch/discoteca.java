import java.util.Scanner;
public class arrayGenerado {
    public static void main(String[] args) {

        int[] numeros = new int[10];
        int i;

        // Rellenar con aleatorios entre 2 y 100
        for (i = 0; i < 10; i++) {
            numeros[i] = (int)(Math.random() * (100 - 2 + 1)) + 2;
        }

        // Mostrar array generado
        System.out.println("Array generado:");
        for (i = 0; i < 10; i++) {
            System.out.print(numeros[i] + " ");
        }
        System.out.println();
        System.out.println();

        // Para cada número, decir si es primo y/o capicúa
        for (i = 0; i < 10; i++) {

            int n = numeros[i];
            boolean primo = esPrimo(n);
            boolean capicua = esCapicua(n);
            System.out.print("El " + n);

            if (primo) {
                System.out.print(" es primo");
            } else {
                System.out.print(" no es primo");
            }

            if (capicua) {
                System.out.println(" y es capicúa.");
            } else {
                System.out.println(" y no es capicúa.");
            }
        }
    }

    // Comprueba si un número es primo
    public static boolean esPrimo(int n) {
        if (n <= 1) {
            return false;
        }

        int i;
        for (i = 2; i < n; i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    // Comprueba si un número es capicúa (entre 2 y 100)
    public static boolean esCapicua(int n) {

        // 1 cifra: siempre capicúa
        if (n < 10) {
            return true;
        }
        // 2 cifras: comparar primera y última cifra
        else if (n < 100) {
            int primera = n / 10;   // decenas
            int ultima = n % 10;    // unidades
            return (primera == ultima);
        }
        // 3 cifras (por si sale 100)
        else {
            int primera = n / 100;  // centenas
            int ultima = n % 10;    // unidades
            return (primera == ultima);
        }
    }
}

