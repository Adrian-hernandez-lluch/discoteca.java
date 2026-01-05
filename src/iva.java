import java.util.Scanner;
public class iva {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        double precio=0.50;
        double iva=0.21;
        double descuento=0.1;
        double precioDescuento;
        precioDescuento=precio-precio*descuento;
        System.out.println("PVP: "+(precio*iva)+precio);
        System.out.println("Has pagado "+precioDescuento+" de IVA.");

    }
}
