import java.util.HashMap;
import java.util.Map;
public class NombreTelefono {
    public static void main(String[] args) {
        HashMap<String,Integer> Telefonos = new HashMap<>();
        Telefonos.put("Juan",666111222);
        Telefonos.put("Marta",666333444);
        Telefonos.put("Juan",666999888);

        for (Map.Entry<String, Integer> entrada : Telefonos.entrySet()) {
            System.out.println("Teléfono: " + entrada.getKey() + " -> " + entrada.getValue()+ "€");
        }

    }

}
