import java.util.Scanner;


public class Refactorizar {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] numeros = new int[100];   // máximo 100 números
        int cantidad = 0;
        int n;

        System.out.println("Introduce números enteros positivos (0 para terminar):");

        // ===== LECTURA =====
        System.out.print("Número: ");
        n = sc.nextInt();

        while (n != 0 && cantidad < 100) {

            if (n < 0) {
                System.out.println("No se permiten negativos. Se ignora.");
            } else {
                numeros[cantidad] = n;
                cantidad++;
            }
            System.out.print("Número: ");
            n = sc.nextInt();
        }

        // ===== CÁLCULOS =====
        if (cantidad == 0) {
            System.out.println("No se introdujeron números válidos.");
        } else {
            int suma = 0;
            int max = numeros[0];
            int min = numeros[0];
            int pares = 0;

            for (int i = 0; i < cantidad; i++) {
                int valor = numeros[i];
                suma += valor;

                if (valor > max) max = valor;
                if (valor < min) min = valor;

                if (valor % 2 == 0) {
                    pares++;
                }
            }

            double media = (double) suma / cantidad;
            double porcentajePares = (pares * 100.0) / cantidad;

            // ===== SALIDA =====
            System.out.println("\n=== RESULTADOS ===");
            System.out.println("Cantidad de números: " + cantidad);
            System.out.println("Suma total: " + suma);
            System.out.println("Media: " + media);
            System.out.println("Máximo: " + max);
            System.out.println("Mínimo: " + min);
            System.out.println("Pares: " + pares);
            System.out.printf("Porcentaje de pares: %.2f%%\n", porcentajePares);
        }

        System.out.println("Fin del programa.");
    }
}

