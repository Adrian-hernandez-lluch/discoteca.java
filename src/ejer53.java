import java.util.Scanner;
public class ejer53 {
    public static void main() {
        Scanner sc = new Scanner(System.in);
        int [][]matriz = new int[3][3];
        int valor =1;
        for(int i=0; i<matriz.length;i++){
            for (int j=0;j<matriz[i].length;j++){
                matriz[i][j]= valor++;
                //matriz[i][j] = (i+1)*(j+1)
            }
        }
    }
}
