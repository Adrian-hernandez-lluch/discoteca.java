
import java.util.Scanner;
public class capicua {

    public static void main(String[] args) {
        System.out.println("Bienvenido a la comprobación de números capicúa.");
        boolean esCapicua = comprobarCapicua();
        if (esCapicua) {
            System.out.println("El número es capicúa.");
        } else {
            System.out.println("El número NO es capicúa.");
        }
    }

    public static boolean comprobarCapicua() {
        Scanner sc = new Scanner(System.in);

        System.out.println("¿Cuántos dígitos tiene el número?");
        int tamanyo = sc.nextInt();
        int[] numero = new int[tamanyo];
        System.out.println("Introduce los dígitos uno por uno:");
        for (int i = 0; i < tamanyo; i++) {
            numero[i] = sc.nextInt();
        }

        int izquierda = 0;
        int derecha = tamanyo - 1;
        while (izquierda < derecha) {
            if (numero[izquierda] != numero[derecha]) {
                return false;
            }
            izquierda++;
            derecha--;
        }
        return true;
    }
}

