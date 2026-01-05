import java.util.Scanner;
public class VolumenCilindro {
    public static void main(String[] args){
        System.out.println("Dame los datos:");
        volumenCilindro();
    }
   public static void volumenCilindro() {
        String respuesta1="area";
        String respuesta2="volumen";
       Scanner sc = new Scanner(System.in);

       System.out.println("Introduce la altura del cilindro:");
       double h = sc.nextDouble();

       System.out.println("Introduce el radio del cilindro:");
       double r = sc.nextDouble();

       System.out.println("Dime si quieres calcular el area o el volumen porfavor");

       String respuesta = sc.next().toLowerCase();

       if (respuesta.equals(respuesta1)) {
           double area = calculoArea(h,r);
           System.out.println("El area del cilindro es "+area);
       } else if (respuesta.equals(respuesta2)) {
           double volumen = calculoVolumen(h,r);
           System.out.println("El volumen del cilindro es "+volumen);
       }
   }

   private static double calculoArea (double h, double r){
        double area=  2 * Math.PI * r * (h + r);
        return area;
   }
   private static double calculoVolumen(double h, double r){
        return Math.PI * (r * r) * h;
   }
}
