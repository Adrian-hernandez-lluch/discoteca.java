import java.util.ArrayList;
public class GestorClientes {
    public static void main(String[] args){
        ArrayList<String> clientes=new ArrayList<>();
        ArrayList<String> deudas=new ArrayList<>();
        imprimirMenu();
    }
    public static void imprimirMenu(){
        System.out.println("A- Añadir cliente");
        System.out.println("E- Eliminar cliente ");
        System.out.println("D- Consultar listado ");
    }
}
