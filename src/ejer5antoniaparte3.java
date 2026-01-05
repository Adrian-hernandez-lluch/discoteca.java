import java.util.Scanner;
public class ejer5antoniaparte3 {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.println("Introduce la cantidad");
        int cantidad= sc.nextInt();
        System.out.println("Introduce la cantidad con el descuento aplicado");
        double cantidadConDescuento=sc.nextDouble();
        double resultado=PorcentajeDescuento(cantidad,cantidadConDescuento);
        System.out.println(resultado+"%");

    }
    public static double PorcentajeDescuento(int cantidad,double cantidadDescuento){
        double descuento =cantidad-cantidadDescuento;
        double resultado=(descuento/cantidad)*100;
        return resultado;
    }
}
