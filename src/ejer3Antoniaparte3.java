import java.util.Scanner;
public class ejer3Antoniaparte3 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        double[]precio= new double[5];
        for (int i = 0; i <precio.length ; i++) {
            System.out.println("Introuce el precio "+(i+1));
            precio[i]=sc.nextDouble();
        }
        precioConIvan(precio);

    }
    public static double precioConIvan(double[]precio){
        double precioIva=0;
        for (int i = 0; i <precio.length ; i++) {
            System.out.println("El precio de venta del "+(i+1)+" = "+(precioIva=precio[i]*1.21));
        }
        return precioIva;
    }
}
