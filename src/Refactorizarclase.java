import java.util.Scanner;
public class Refactorizarclase {
    public static void main(String[] args) {
        int[] numeros = new int[100];
        int n = leerNumero();
        int cantidad = rellenarArray(numeros);
        int suma = calcularSuma(numeros, cantidad);
        int max = calcularMax(numeros, cantidad);
        int min = calcularMin(numeros, cantidad);
        int pares = calcularPares(cantidad, numeros);
        double media = calcularMedia(suma, cantidad);
        double porcentajePares = calcularPorcentaje(pares, cantidad);
        mostrarResultados(cantidad, suma, media, max, min, pares, porcentajePares);
    }

    public static int leerNumero() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Numero: ");
        return sc.nextInt();
    }

    public static int rellenarArray(int[] numeros) {
        Scanner sc = new Scanner(System.in);
        int cantidad = 0;
        int n = leerNumero();
        while (n != 0 && cantidad < 100) {

            if (n < 0) {
                System.out.println("No se permiten negativos. Se ignora.");
            } else {
                numeros[cantidad] = n;
                cantidad++;
            }
            n = sc.nextInt();
        }
        return cantidad;
    }

    public static int calcularSuma(int[] numeros, int cantidad) {
        int suma = 0;
        for (int i = 0; i < cantidad; i++) {
            int valor = numeros[i];
            suma += valor;
        }
        return suma;
    }

    public static int calcularMax(int[] numeros, int cantidad) {
        int max = numeros[0];
        for (int i = 0; i < cantidad; i++) {
            int valor = numeros[i];
            if (valor > max) max = valor;
        }
        return max;
    }

    public static int calcularMin(int[] numeros, int cantidad) {
        int min = numeros[0];
        for (int i = 0; i < cantidad; i++) {
            int valor = numeros[i];
            if (valor < min) min = valor;
        }
        return min;
    }

    public static int calcularPares(int cantidad, int[] numeros) {
        int pares = 0;
        for (int i = 0; i < cantidad; i++) {
            int valor = numeros[i];
            if (valor % 2 == 0) {
                pares++;
            }
        }
        return pares;
    }

    public static double calcularMedia(int suma, int cantidad) {
        double media = (double) suma / cantidad;
        return media;
    }

    public static double calcularPorcentaje(int pares, int cantidad) {
        double porcentajePares = (pares * 100.0) / cantidad;
        return porcentajePares;
    }

    public static void mostrarResultados(int cantidad, int suma, double media,
                                         int max, int min, int pares,
                                         double porcentajePares) {
        System.out.println("\n=== RESULTADOS ===");
        System.out.println("Cantidad de números: " + cantidad);
        System.out.println("Suma total: " + suma);
        System.out.println("Media: " + media);
        System.out.println("Máximo: " + max);
        System.out.println("Mínimo: " + min);
        System.out.println("Pares: " + pares);
        System.out.printf("Porcentaje de pares: %.2f%%\n", porcentajePares);
    }
}