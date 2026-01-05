import java.util.Scanner;
public class ejer55 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Cuantas columnas quieres en tu matriz?");
        int columnas = sc.nextInt();
        System.out.println("Cuantas filas quieres en tu matriz?");
        int filas = sc.nextInt();
        int[][] matriz = new int[filas][columnas];
        int[][] matriz2 = new int[filas][columnas];
        int[][] matriz3 = new int[filas][columnas];

        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                System.out.print("Introduce el valor para la celda [" + i + "][" + j + "]: ");
                matriz[i][j] = sc.nextInt();
            }
        }System.out.println();
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                System.out.print("Introduce el valor para la celda [" + i + "][" + j + "]: ");
                matriz2[i][j] = sc.nextInt();
            }
        } System.out.println();
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                matriz3[i][j] = matriz[i][j]+matriz2[i][j];
            }
        }
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                System.out.print(matriz3[i][j]+" ");
            }System.out.println();
        }
    }
}
