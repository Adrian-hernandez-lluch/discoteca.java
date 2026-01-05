import java.util.HashMap;
import java.util.Map;

public class CensoPoblacion {
    public static void main(String[] args) {
        HashMap<String,Integer> NombreEdad = new HashMap<>();

        // 1. Inserción (put)
        NombreEdad.put("Ana Lopez", 22);
        NombreEdad.put("Carlos Ruiz", 18);
        NombreEdad.put("Iván Sanz", 40);
        NombreEdad.put("Adrián Hernández", 65);

        // 2. Recuperación (get)
        System.out.println("Nombre: " + NombreEdad.get("2222B"));

        // 3. Recorrido eficiente
        for (Map.Entry<String, Integer> entrada : NombreEdad.entrySet()) {
            System.out.println("Edad: " + entrada.getKey() + " -> " + entrada.getValue());
        }
        MediaEdad(NombreEdad);
        ParejaMasJoven(NombreEdad);
    }
    public static void MediaEdad(HashMap<String,Integer> NombreEdad){
        int acu=0;
        for (Map.Entry<String, Integer> pareja:NombreEdad.entrySet()){
            System.out.printf(pareja.getKey());
            acu+= pareja.getValue();
            System.out.println("La media = "+acu/NombreEdad.size());
        }
    }
    public static void ParejaMasJoven(HashMap<String,Integer> NombreEdad){
        int acu=0;
        int menor=Integer.MAX_VALUE;
        String nombreMenor="";
        for (Map.Entry<String, Integer> pareja:NombreEdad.entrySet()) {
            System.out.printf(pareja.getKey());
            acu += pareja.getValue();
            if (pareja.getValue() < menor) {
                menor=pareja.getValue();
                nombreMenor=pareja.getKey();
            }
        }

    }
}
