import java.util.Scanner;

public class cajero {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opciones;
        int saldo = 0, ingreso, retirada;
        int[] billetes = {500, 200, 100, 50, 20, 10, 5};
        int numbilletes = 0;
        do {
            System.out.println("Bienvenido al cajero, que desea hacer?(1-4)");
            opciones = sc.nextInt();
            switch (opciones) {
                case 1:
                    System.out.println("El saldo actual del usuario es de " + saldo);
                    break;

                case 2:
                    System.out.println("Cantidad que desea ingresar: ");
                    ingreso = sc.nextInt();
                    saldo += ingreso;
                    System.out.println("El saldo actual del usuario es de " + saldo);
                    break;

                case 3:
                    System.out.println("Cuanto dinero deseas retirar?");
                    retirada = sc.nextInt();
                    if (saldo >= retirada) {
                        saldo -= retirada;

                        System.out.println("Desglose de billetes entregados:");
                        for (int i = 0; i < billetes.length; i++) {
                            numbilletes = retirada / billetes[i];
                            if (numbilletes > 0) {
                                System.out.println(numbilletes + " billete(s) de " + billetes[i] + "€");
                                retirada -= numbilletes * billetes[i];
                            }
                        }
                    } else {
                        System.out.println("Saldo innecesario");
                    }

                    break;

                case 4:
                    break;

                default:
                    System.out.println("Error de opcionalidad");
            }
        } while (saldo >= 0);
    }
}
