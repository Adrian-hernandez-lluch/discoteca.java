import java.util.Scanner;
public class matriz{
    public static void main() {
        Scanner sc = new Scanner(System.in);
        int[][] ejemplo= new int[3][4];
        int contador=1;
        for(int i=0;i< ejemplo.length;i++){
            for(int j=0;j< ejemplo.length;j++){
                ejemplo[i][j]=contador++;
            }
        }
    }
}