import java.util.Scanner;
public class InventarioTienda {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        presentacion();
        System.out.println("Cuantos productos va a registrar:");
        int productos= sc.nextInt();
        String[] nombres =leerNombre(productos);
        double[] precios=leerPrecios(productos);
        int[]stock=leerStocks(productos);
        double totalinventario= valorTotalInventario(precios,stock);
        mostrarInforme(nombres,precios,stock);
    }

    public static void presentacion(){
        System.out.println("Bienvenido a la Tienda");
    }

    public static String[] leerNombre(int productos){
        Scanner sc=new Scanner(System.in);
        String[]nombres=new String[productos];
        for (int i=0;i<productos;i++){
          System.out.println("Introduce el nombre "+(i+1));
          nombres[i] =sc.nextLine();
        }
        return nombres;
    }

    public static double[] leerPrecios(int productos){
        Scanner sc=new Scanner(System.in);
        double[]precios=new double[productos];
        for (int i = 0; i <productos ; i++) {
            System.out.println("Introduce el precio "+(i+1));
            precios[i]= sc.nextDouble();
        }
        return precios;
    }

    public static int[] leerStocks(int productos){
        Scanner sc=new Scanner(System.in);
        int[]stock=new int[productos];
        for (int i = 0; i <productos ; i++) {
            System.out.println("Introduce el stock "+(i+1));
            stock[i]= sc.nextInt();
        }
        return stock;
    }

    public static double valorproducto(double precios,int stock){
        return precios*stock;

    }
    public static double valorTotalInventario(double[]precios,int[]stock){
        double acu=0;
        for (int i = 0; i < precios.length; i++) {
           acu+=valorproducto(precios[i],stock[i]);
        }
        return acu;
    }
    public static String productoMasCaro(String[]nombres,double[]precios){
        double max=0;
        String nombreMax="";
        for (int i = 0; i <nombres.length ; i++) {
            if(precios[i]>max){
                max =precios[i];
                nombreMax=nombres[i];
            }
        }
        return nombreMax;
    }
    public static void mostrarInforme( String[]nombres,double[]precios, int[]sotck){
        System.out.println("--INVENTARIO--");
        String masCaro = productoMasCaro(nombres,precios);
        System.out.println("El producto más caro es: " + masCaro);
        for (int i = 0; i < nombres.length; i++) {
            System.out.println(nombres[i] + ", ");

        }


    }
}
