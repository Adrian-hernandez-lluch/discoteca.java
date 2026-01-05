
public class Ocurrencias {

    public static void main(String[] args) {
        // Pruebas del ejercicio
        System.out.println("ocurrencias(8, 4672) = "   + ocurrencias(8, 4672));
        System.out.println("ocurrencias(5, 25153) = "  + ocurrencias(5, 25153));
        System.out.println("ocurrencias(2, 123456) = " + ocurrencias(2, 123456));

        int[] a1 = {714, 81, 9, 11};
        System.out.println("ocurrencias(1, a1) = "     + ocurrencias(1, a1));

        int[] a2 = {42, 13, 12345, 4};
        System.out.println("ocurrencias(4, a2) = "     + ocurrencias(4, a2));

        int[] a3 = {6, 66, 666};
        System.out.println("ocurrencias(6, a3) = "     + ocurrencias(6, a3));
    }
    // ----------------------------------------------------
    // 1) OCURRENCIAS EN UN NÚMERO
    // ----------------------------------------------------
    public static int ocurrencias(int digito, int n) {
        int contador = 0;
        int resto;
        while (n > 0) {
            resto = n % 10;      // obtener última cifra
            if (resto == digito) {
                contador++;
            }
            n = n / 10;          // quitar última cifra
        }
        return contador;
    }

    // ----------------------------------------------------
    // 2) OCURRENCIAS EN UN ARRAY
    // ----------------------------------------------------
    public static int ocurrencias(int digito, int[] a) {
        int total = 0;
        int i;

        // Recorremos todos los números del array
        for (i = 0; i < a.length; i++) {
            total = total + ocurrencias(digito, a[i]);  // llamamos a la función 1
        }
        return total;
    }
}

