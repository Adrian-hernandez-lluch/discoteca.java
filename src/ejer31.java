import java.util.Scanner;
public class ejer31 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int suma=0, producto=1;
        for(int i=1;i<=200;i++){
            if(i%2==0){
            suma+=i;
            producto*=i;
            }
        }
        System.out.println("Muestra la suma: "+suma);
        System.out.println("Muestra el producto: "+producto);
    }
}
