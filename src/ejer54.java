import java.util.Scanner;

public class ejer54 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Cuantas columnas quieres en tu matriz?");
        int columnas = sc.nextInt();

        int[][] matriz = new int[5][columnas];

        // Llenar matriz con números aleatorios de 0 a 10
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < columnas; j++) {
                matriz[i][j] = (int)(Math.random() * 11);
            }
        }

        // Mostrar la matriz correctamente
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < columnas; j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }

        sc.close();
    }
}
