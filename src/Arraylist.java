import java.util.ArrayList;
public class Arraylist {
    public static void main(String[] args){
            ArrayList<String> alumnos = new ArrayList<>();
                alumnos.add("Ana");
                alumnos.add("DANI");
                alumnos.add("victor");
                alumnos.add("Adrián");

        System.out.println("Lista antes de eliminar victor");
        for (String nombre: alumnos){
            System.out.println(nombre);
        }
        alumnos.remove("Juan");
        System.out.println("Lista despues");
    }
}
