import java.util.Scanner;
public class ejer56 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("menú para analizar una matriz de 4x4:");
        int[][] matriz= new int[4][4];
        int opciones;
        do {
            System.out.println("1- Rellenar Matriz");
            System.out.println("2- Suma de Fila");
            System.out.println("3- Suma de Columna");
            System.out.println("4- Suma Diagonal Principal");
            System.out.println("5- Suma Diagonal Inversa");
            System.out.println("6- Media Total");
            System.out.println("Elije la opción: (1-6)");
            opciones = sc.nextInt();
            switch (opciones) {
                case 1:
                    for (int i = 0; i < matriz.length; i++) {
                        for (int j = 0; j < matriz[i].length; j++) {
                            System.out.println("Introduce el valor de las coordenadas [ " + i + " ] [ " + j + " ]");
                            matriz[i][j] = sc.nextInt();
                        }
                    } System.out.println();
                    break;

                case 2:

                    int sumaFila=0;
                    int fila;
                    System.out.println("Indica un número de fila:");
                    fila=sc.nextInt();
                        for (int j = 0; j < matriz.length; j++) {
                            sumaFila+=matriz[fila][j];
                        }
                        System.out.println("La suma de la fila "+fila+" es "+sumaFila);
                        System.out.println();
                    break;

                case 3:
                    int sumaColumn=0;
                    int Columna;
                    System.out.println("Indica un número de Columna:");
                    Columna=sc.nextInt();
                    for (int i = 0; i < matriz.length; i++) {
                        sumaColumn+=matriz[i][Columna];
                    }
                    System.out.println("La suma de la columna "+Columna+" es "+sumaColumn);
                    System.out.println();
                    break;

                case 4:
                    int sumaDiagonal=0;
                    for (int i = 0; i < 4; i++){
                        sumaDiagonal += matriz[i][i];
                    System.out.println(" Suma de la diagonal principal: " + sumaDiagonal);
                    }
                    System.out.println();
                    break;
                case 5:
                    int sumadiagonalinversa=0;
                    for (int i = 0; i < 4; i++){
                        sumadiagonalinversa += matriz[i][3-i];
                    System.out.println(" Suma de la diagonal Inversa6: " + sumadiagonalinversa);
                    }
                    System.out.println();
            break;

                case 6:
                    int sumamedia=0;
                    int  media;
                    for (int i = 0; i < matriz.length; i++) {
                        for (int j = 0; j < matriz[i].length; j++) {
                            sumamedia+=matriz[i][j];
                        }
                    }
                    media=sumamedia/16;
                    System.out.println("La media de todos los valores es: "+media);
                    break;
            }
        }while (opciones<=6);
    }
}