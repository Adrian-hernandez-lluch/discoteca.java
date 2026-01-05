import java.util.Scanner;
public class vectores {
    public static void main() {
        Scanner sc = new Scanner(System.in);
        int[] notas= new int[30];
        for(int i=0;i<30;i++){
            notas[i]=i;
        }

        for(int i=0;i<30;i++){
        System.out.println("El indice 0 vale "+notas[i]);
    }
}
}