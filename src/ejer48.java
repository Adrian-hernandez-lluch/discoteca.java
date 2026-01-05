import java.util.Scanner;
public class ejer48 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        double prestamo;
        System.out.println("el prestamo es de: ");
        prestamo= sc.nextDouble();
        double cuota=375.0;
        double interes=20.0;
        for (int i=0;i<12;i++){
            System.out.println("Información del mes "+(i+1)+": ");
            interes=interes+20;
            System.out.println("El interés pagado mensulamente es "+ interes);
            System.out.println("la deuda se reduce "+cuota+" osea un 8,7%");
            prestamo-=cuota+interes;
            System.out.println("La deuda pendiente "+prestamo);
            System.out.println();
        }
    }
}
