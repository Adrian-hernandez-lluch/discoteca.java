import java.util.Scanner;
public class arrive2 {
    public static void main() {
        Scanner sc = new Scanner(System.in);
        int [] edades={5,7,10,12,14};
       for(int i=0;i< edades.length;i++){
           int j= edades.length -1-i;
           int aux = edades[edades[j]];
           edades[j]=edades[i];
           edades[i]=aux;
       }

    }
}
