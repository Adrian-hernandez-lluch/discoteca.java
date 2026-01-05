import java.util.Scanner;
public class asteriscos {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        for (int i = 0; i < 4; i++) {            // Filas
            for (int j = 0; j < 4; j++) {        // Columnas

                // Imprimimos * solo en los bordes
                if (i == 0 || i == 4-1 || j == 0 || j == 4-1) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");      // Espacio interior
                }
            }
            System.out.println();
        }

        for (int i=0;i<4;i++){
            for(int j=0;j<4;j++){
                System.out.print("* ");
        }
            System.out.println();
    }
        System.out.println();
        System.out.println();

        for (int i=0;i<2;i++){
            for(int j=0;j<2;j++){
                System.out.print("* ");
            }
            System.out.println();
        }
        for (int i=0;i<2;i++){
            for(int j=0;j<10;j++){
               if(i==0||i==1||j==0||j==1||j==2||j==3||j==6||j==7||j==8||j==9) {
                   System.out.print("* ");
               }else{
                      System.out.print(" ");
                   }
            }
            System.out.println();
        }
        for (int i=0;i<2;i++){
            for(int j=0;j<10;j++){
                System.out.print("* ");
            }
            System.out.println();
        }
        
        
}
}
