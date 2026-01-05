import java.util.Scanner;
public class Rapidoexpress {
    public static void main(String[] args){
        double base=5.0;
        presentacion();
        System.out.println("Acontinuación indicaremos el peso del objeto");
        double peso=SolicitarPeso();
        System.out.println("Ahora indicaremos el destino del objeto");
        String destino=SolicitarDestino();
        double sp= suplementopeso(peso);
       double sd= suplementodestino(destino);
        double pvp= preciofinal(base,sp,sd);
        informefinal(base,peso,destino,sp,sd,pvp);



    }

    private static void informefinal(double base, double peso, String destino, double sp, double sd, double pvp) {
        System.out.println("Estimado usuario");
        System.out.println("Precio base "+base);
        System.out.println("Peso"+ peso);
        System.out.println("Destino"+ destino);
        System.out.println("Suplemento peso " +sp);
        System.out.println("Suplemento destino " +sd);
        System.out.println("`Precio final " + pvp);

    }


    private static double preciofinal(double base, double sp, double sd) {
        return base+sp+sd;
    }


    private static double suplementodestino(String destino) {
        double sd;
        switch (destino){
            case "Nacional":
                sd=0.0;
                break;
            case "Europa":
                sd=7.0;
                break;
            case "Asia":
                sd=15.0;
                break;
            default:
                sd=0.0;
        }
        return sd;
    }


    private static double suplementopeso(double peso) {
        double sp;
        if (peso<2){
            sp=0.0;
        } else if (peso<5) {
            sp=3.0;
        }else {
           sp=5.0;
        }
        return sp;
    }


    private static String SolicitarDestino() {
        Scanner sc = new Scanner(System.in);
        int seleccion = sc.nextInt();
        String destino="";
        switch (seleccion){
            case 1:
                destino="Nacional";
                break;
            case 2:
                destino="Asia";
                break;
            case 3:
                destino="Europa";
                break;
            default:
                destino="Error";
                break;

        }return destino;
    }

    private static double SolicitarPeso() {
        Scanner sc =new Scanner(System.in);
        System.out.println("Introducir el peso del producto:");
        double peso= sc.nextDouble();
        return peso;
    }

    public static void presentacion() {
     System.out.println("Nuestra tienda nace con el propósito de ofrecer a nuestros clientes productos de alta calidad, combinando buen servicio, precios competitivos y una atención personalizada. Nos esforzamos día a día por brindar una experiencia de compra agradable, en la que cada persona encuentre lo que busca con comodidad y confianza. En un mercado cada vez más exigente, nos distinguimos por nuestro compromiso con la satisfacción del cliente y la mejora continua de nuestros servicios.");
     System.out.println("En nuestra tienda incorporaremos una calculadora con distintas opciones, que permitirá a los clientes realizar cálculos rápidos y personalizados, como descuentos, precios finales, cuotas de pago o comparaciones entre productos, facilitando así una mejor toma de decisiones al comprar.");
    }
}
