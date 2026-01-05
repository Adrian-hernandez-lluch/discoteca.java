import java.util.ArrayList;

public class PrimoArrayList {
    public static void filtrarPrimos(int[]x){
        ArrayList<Integer> lista= new ArrayList<>();
        for (int n:x) {
            if (esPrimo(n)){
                lista.add(n);
            }
        }
    }
    public static boolean esPrimo(int n){
        if (n <= 1) {
            return false;
        }
        for (int i = 2; i < n; i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }
}
