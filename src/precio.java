import java.util.Scanner;
public class precio {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int acu=0;
        int[]cesta={5,3,6,7,2};
        for(int i=0;i< cesta.length;i++){
            acu+=cesta[i];
            System.out.println("todo suma"+acu);
        }
    }
}
