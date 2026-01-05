import javax.swing.plaf.PanelUI;
import java.util.Scanner;
public class EJ8 {
    public static int[] sumar (int[] a, int[] b){
        int c[]=new int[a.length];
        for (int i = 0; i < a.length; i++) {
           c[i]=a[i]+b[i];
        }
        return c;
    }
    public static void main (String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Introduce el tamaño");
        int tamanyo= sc.nextInt();
        int[] array1=new int[tamanyo];
        int[] array2=new int[tamanyo];

    }
}
