import java.util.Scanner;
public class ejer32 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int resultado;
        for(int i=1;i<=10;i++){
            for (int j = 1; j <=10 ; j++) {
                resultado=i*j;
                System.out.println(j+"x"+i+"="+ resultado);
            }
            System.out.println();
        }
    }
}