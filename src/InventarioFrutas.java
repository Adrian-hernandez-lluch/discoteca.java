import java.util.HashMap;
import java.util.Map;
public class InventarioFrutas {
    public static void main(String[] args) {
        HashMap<String,Double> Frutas = new HashMap<>();
        Frutas.put("Manzana",1.5);
        Frutas.put("Pera",1.8);
        Frutas.put("Plátano",2.1);

        for (Map.Entry<String, Double> entrada : Frutas.entrySet()) {
            System.out.println("Producto: " + entrada.getKey() + " -> " + entrada.getValue()+ "€");
        }

    }

}
