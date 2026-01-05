import java.util.Scanner;
public class factura {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[]code=new int[5];
        int[]litros= new int[5];
        double[]precioL=new double[5];
        for(int i=0;i< code.length;i++){
            System.out.println("Introduce el código "+(i+1));
            code[i]= sc.nextInt();
            System.out.println("Introduce los litros del "+(i+1));
            litros[i]= sc.nextInt();
            System.out.println("Introduce el precio/litro del "+(i+1));
            precioL[i]= sc.nextDouble();
        }
        double facturacionTotal = 0;
        int litrosArticulo1 = 0;
        double facturasMas200 = 0;
        System.out.println();
        System.out.println("Factura solicitada:");
        for(int i=0;i< code.length;i++) {
            System.out.println("- Código:" + code[i] + ", Litros:" + litros[i] + ", Precio/L:" + precioL[i]);
            facturacionTotal += litros[i] * precioL[i];
            if (litros[i] * precioL[i] > 200) {
                facturasMas200++;
                if (code[i] == 1) {
                    litrosArticulo1 += litros[i];
                }

            }
        }
    System.out.println("--- RESUMEN DE VENTAS ---");
        System.out.println("Facturación total: "+facturacionTotal);
        System.out.println("Cantidad de litros vendidos del artículo #1:"+litrosArticulo1);
        System.out.println("Número de facturas de más de 200€: "+facturasMas200);
    }
}
