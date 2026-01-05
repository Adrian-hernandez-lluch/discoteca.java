import java.util.Scanner;

public class ejer55gpt {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Cuantas columnas quieres en tu matriz?");
        int columnas = sc.nextInt();

        System.out.println("Cuantas filas quieres en tu matriz?");
        int filas = sc.nextInt();

        int[][] matriz1 = new int[filas][columnas];
        int[][] matriz2 = new int[filas][columnas];
        int[][] matriz3 = new int[filas][columnas];

        // Llenar matriz 1
        System.out.println("\n--- Introduce los valores para la primera matriz ---");
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                System.out.print("Valor para [" + i + "][" + j + "]: ");
                matriz1[i][j] = sc.nextInt();
            }
        }

        // Llenar matriz 2
        System.out.println("\n--- Introduce los valores para la segunda matriz ---");
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                System.out.print("Valor para [" + i + "][" + j + "]: ");
                matriz2[i][j] = sc.nextInt();
            }
        }

        // Sumar matrices en matriz3
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                matriz3[i][j] = matriz1[i][j] + matriz2[i][j];
            }
        }

        // Mostrar matrices
        System.out.println("\nMatriz 1:");
        mostrarMatriz(matriz1);

        System.out.println("\nMatriz 2:");
        mostrarMatriz(matriz2);

        System.out.println("\nSuma de matrices (Matriz 3):");
        mostrarMatriz(matriz3);

        sc.close();
    }

    // Método para mostrar matrices
    public static void mostrarMatriz(int[][] matriz) {
        for (int[] fila : matriz) {
            for (int valor : fila) {
                System.out.print(valor + " ");
            }
            System.out.println();
        }
    }
}

