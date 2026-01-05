import java.util.Scanner;
public class arrive {
    public static void main() {
        Scanner sc = new Scanner(System.in);
        int [] edades={5,7,10,12,14};
        int [] variablenueva = new int [edades.length];
        for(int i=0;i < edades.length;i++){
            variablenueva[i]=edades[edades.length-1-i];
            System.out.println(variablenueva[i]);
            System.out.println();
        }
    }
}
