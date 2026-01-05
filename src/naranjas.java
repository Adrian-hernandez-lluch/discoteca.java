import java.util.Scanner;
public class naranjas {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        double precio;
        double resultado;
        int tamanyo;
        String tipo;
        String tipo_Respuesta1= "A";
        String tipo_Respuesta2= "B";
        System.out.println("Introduce el tipo de naranja (A-B): ");
        tipo=sc.nextLine();
        System.out.println("Introduce el precio inicial de la naranja: ");
        precio= sc.nextDouble();

        if(tipo.equals(tipo_Respuesta1)){
            System.out.println("Introduce el tamaño de la naranja (1-2)");
            tamanyo= sc.nextInt();
            switch (tamanyo){
                case 1:
                    resultado=precio+0.10;
                    System.out.println("El precio de la  aranja es de "+resultado+" €/kg");
                    break;
                case 2:
                    resultado=precio+0.25;
                    System.out.println("El precio de la  aranja es de "+resultado+"€/kg");
                    break;
                default:
                    System.out.println("No existe este tamaño");
            }
        } else if (tipo.equals(tipo_Respuesta2)) {
            System.out.println("Introduce el tamaño de la naranja (1-2)");
            tamanyo= sc.nextInt();
            switch (tamanyo) {
                case 1:
                    resultado=precio-0.5;
                    System.out.println("El precio de la  aranja es de "+resultado+"€/kg");
                    break;
                case 2:
                    resultado=precio-0.10;
                    System.out.println("El precio de la  aranja es de "+resultado+"€/kg");
                    break;
                default:
                    System.out.println("No existe este tamaño");

            }    }
    }
}
