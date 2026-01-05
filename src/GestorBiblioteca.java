import java.util.Scanner;
public class GestorBiblioteca {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println(" ¿Cuántos libros  quieres gestionar?");
        int libros= sc.nextInt();
       String[]titulos= new String[libros];
       int stock[]=new int[libros];
       double precios[]=new double[libros];
        System.out.println();
        int option;
        double costePrestamo=0;
       do {
           System.out.println("--- BIBLIOTECA ESCOLAR--");
           System.out.println(" 1. GestionarInventario (Añadir/Actualizar libros)");
           System.out.println(" 2. MostrarInventario");
           System.out.println(" 3. Prestar Libro");
           System.out.println(" 4. MostrarInforme deBiblioteca");
           System.out.println(" 5. Salir");
           System.out.println();
           System.out.println("Introduce la opción del menu:");
           option= sc.nextInt();
           switch (option){
               case 1:
                   gestionarInventario(titulos,stock,precios);
                   break;
               case 2:
                   mostrarInventario(titulos,stock,precios);
                   break;
               case 3:
                     costePrestamo = prestarLibro(titulos,stock,precios);
                   break;
               case 4:
                   mostrarInforme(precios,titulos,stock,costePrestamo);
                   break;
               case 5:
                   System.out.println("Has salido del menu");
                   break;
             }

       }while(option!=5);
    }
    private static int totalPrestamos = 0;
    public static void gestionarInventario(String[]titulos,int stock[],double precios[]){
        Scanner sc =new Scanner(System.in);
        for (int i = 0; i <titulos.length ; i++) {
            System.out.println("Título del libro"+ (i+1));
            titulos[i]= sc.next();
            System.out.println("Stock del libro"+ (i+1));
            stock[i]= sc.nextInt();
            System.out.println("Precio del libro"+ (i+1));
            precios[i]= sc.nextDouble();
        }
    }
    public static void mostrarInventario(String[]titulos,int stock[],double precios[]){
        for (int i = 0; i < titulos.length ; i++) {
            System.out.println(titulos[i]+" tiene de stock "+stock[i]+" y cuesta "+precios[i]);
        }
        System.out.println();
    }
    public static double prestarLibro(String[]titulos,int stock[],double[]precios){
        Scanner sc=new Scanner(System.in);
        for (int i = 0; i < titulos.length; i++) {
            System.out.println( (i+1) +"- "+titulos[i]);
        }
        System.out.println("Que libro quieres prestar?");
        int libroPrestado = sc.nextInt();
        buscarLibro( titulos,libroPrestado,stock);
        double costePrestamo = calcularcostePrestamo(precios,libroPrestado);
        System.out.println();
        System.out.println("Préstamorealizado. Costesimulado: "+costePrestamo);
        return costePrestamo;
    }
    private static void buscarLibro(String[]titulos,int libroPrestado,int[]stock){
        int acu=0;
        for (int i = 0; i <titulos.length ; i++) {
            if (libroPrestado != i) {
                System.out.println("ERROR. Opción no existente");
            }else if (libroPrestado == i){
                System.out.println("Has elegido prestar "+titulos[i]);
                if (stock[i] <= 0) {
                    System.out.println("Stock insuficiente");
                }else if (stock[i] >= 0){
                    System.out.println("Este producto tiene un stock de "+stock[i]);
                    System.out.println("Stock suficiente");
                    acu++;
                    stock[i]--;
                }
            }

        }
    }
    private static double calcularcostePrestamo(double[]precios,int libroPrestado){
        Scanner sc=new Scanner(System.in);
        System.out.println("Introduce un coeficiente de uso:");
        double coeficienteUso= sc.nextDouble();
        double costePrestamo=0;
        System.out.println("El precio del prestamo es el siguiente:");
        for (int i = 0; i <precios.length ; i++) {
            if (libroPrestado == i){
                costePrestamo= precios[i]+coeficienteUso;
                costePrestamo+=costePrestamo;
            }
        }
        return costePrestamo;
    }
    public static void mostrarInforme(double[]precios,String[]titulos,int[]stock ,double costePrestamo){
        indiceMaxPrecio(precios,titulos,costePrestamo);
    }

    private static void indiceMaxPrecio(double[]precios,String[]titulos,double costePrestamo){

    }
}
