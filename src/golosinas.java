
import java.util.Scanner;
public class golosinas {
    public static void main() {
        Scanner sc = new Scanner(System.in);
        int opcion, code;
        String contrasenya= "god";
        String respuesta;
        String[][] nombresGolosinas = {
                {"KitKat", "Chicles de fresa", "Lacasitos", "Palotes"},
                {"Kinder Bueno", "Bolsa variada Haribo", "Chetoos", "Twix"},
                {"Kinder Bueno", "M&M'S", "Papa Delta", "Chicles de menta"},
                {"Lacasitos", "Crunch", "Milkybar", "KitKat"}
        };
        int [][] cantidades= {

                {5,5,5,5},
                {5,5,5,5},
                {5,5,5,5},
                {5,5,5,5},
        };
        double[][] precios = {
                {1.1, 0.8, 1.5, 0.9},
                {1.8, 1, 1.2, 1},
                {1.8, 1.3, 1.2, 0.8},
                {1.5, 1.1, 1.1, 1.1}
        };

        do {
            System.out.println("Bienvenido al meu de la máquina de golosinas");
            System.out.println("Introduce la opción:");
            opcion = sc.nextInt();
            switch (opcion) {
                case 1:
                    System.out.print("Dame la fila: ");
                    int filas = sc.nextInt();
                    System.out.print("Dame la columna: ");
                    int columnas = sc.nextInt();
                    if (cantidades[filas][columnas] > 0){
                        System.out.println("Vas a comprar" + nombresGolosinas[filas][columnas]
                                + "a" + precios[filas][columnas]);
                    cantidades[filas][columnas]--;
                    System.out.println(cantidades[filas][columnas]);
                    }else{
                        System.out.println("No hay Stock");
                    }

                break;
                case 2:
                        for(int i=0;i< nombresGolosinas.length;i++)
                            for(int j=0;j< nombresGolosinas[i].length;j++)
                                System.out.println( "El producto" +nombresGolosinas[i][j] + " pertenece a la fila "+
                                                i+"columna"+j+"y su precio es:"+precios[i][j]+"$"+
                                                "quedan"+cantidades[i][j]+"unidades");


                    break;
                case 3:
                    System.out.println("Introduce una contraseña");
                    respuesta = sc.nextLine();
                    if (respuesta.equals(contrasenya)) {
                        System.out.println("Correcto");
                    } else {
                        System.out.println("Contraseña incorrecta");
                    }

                    break;
                case 4:
                    break;
                default:
                    System.out.println("Opción Incorrecta");
                    break;
            }

        }while (opcion > 4) ;
    }
}