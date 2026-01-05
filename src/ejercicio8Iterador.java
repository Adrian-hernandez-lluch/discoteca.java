import java.util.ArrayList;
import java.util.Iterator;
public class ejercicio8Iterador {
    public static void main(String[] args){
        ArrayList<String> elementos=new ArrayList<>();
        elementos.add("Blanco");
        elementos.add("Negro");
        elementos.add("Amarillo");
        elementos.add("Azul");
        elementos.add("Morado");
        elementos.add("Rojo");
        Iterator iterator= elementos.iterator();
        while (iterator.hasNext()){
            String elemento= iterator.next().toString();
            if(elemento.equalsIgnoreCase("Blanco")){
                iterator.remove();
            }
        }
    }
}
