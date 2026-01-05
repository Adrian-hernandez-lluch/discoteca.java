import java.util.Scanner;
public class butacasCine {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char[][] matriz = new char[5][5];
        int opciones ,fila,columna;
        int precio = 5;
        int recaudacion = 0;
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                matriz[i][j] = 'L';
            }
        }

        do {
            System.out.println("Mostrar butacas");
            System.out.println("Comprar entrada");
            System.out.println("Ver estadísticas");
            System.out.println("Salir");
            System.out.println("Introduce la opción (1-4):");
            opciones= sc.nextInt();
            switch (opciones) {
                case 1:
                    for  (int i = 0; i < matriz.length; i++) {
                        for ( int j = 0; j < matriz[i].length; j++){
                            System.out.print(matriz[i][j]+"|");
                    }
                        System.out.println();
                    }

                    break;
                case 2:
                    System.out.println("Que butaca desea comprar?");
                    System.out.println("Indique la fila:");
                    fila=sc.nextInt();
                    System.out.println("Indique la columna:");
                    columna=sc.nextInt();
                    if (fila < 0 || fila > 5 || columna < 0 || columna > 5) {
                        System.out.println("Fila o columna fuera de rango.");
                    } else if (matriz[fila - 1][columna - 1] == 'O') {
                        System.out.println("Butaca no disponible.");
                    } else {
                        matriz[fila - 1][columna - 1] = 'O';
                        recaudacion += precio;
                    }
                    System.out.println("Compra realizada con éxito.");
                    System.out.println("Total "+recaudacion);
                    break;
                case 3:
                    int ocupadas=0;
                    int libres =0;
                    for (int i = 0; i < matriz.length; i++) {
                        for (int j = 0; j < matriz[i].length; j++) {
                            if (matriz[i][j] == 'O') {
                                ocupadas++;
                            } else {
                                libres++;
                            }
                        }
                    }
                    System.out.println("Butacas ocupadas"+ocupadas);
                    System.out.println("Butacas libres"+libres);
                    System.out.println(recaudacion);


                    break;
                case 4:
                    break;
                default:
                    System.out.println("Opción incorrecta");
                    break;
            }
        }while(opciones<4);
    }
}