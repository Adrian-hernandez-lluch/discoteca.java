import java.util.Scanner;
public class vectores2 {
    public static void main() {
        Scanner sc = new Scanner(System.in);
        String[] nombres= {"Adrián","Iván","Antonio","Sebas","Luis"};
        int[] edades={20,13,8,22,45};
        for (int i=0; i<= nombres.length;i++){
            if(edades[i]>=18){
                System.out.println(nombres[i]);
            }
        }
    }
}
