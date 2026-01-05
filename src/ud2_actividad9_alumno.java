import java.util.Scanner;
public class ud2_actividad9_alumno {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int unidades;
        int acuTotal=0;
    int opciones;
    String[]productos={"Ratón","Teclado","pantalla","Altavoces"};
    int[]stock={10,5,4,6};
    do{
        System.out.println("Introduce la opción:");
        opciones= sc.nextInt();
        switch (opciones){
            case 1:
                for(int i=0;i< productos.length;i++){
                    System.out.println(productos[i]+"="+stock[i]);
                    }
                break;
            case 2:
                System.out.println("Cuantas unidades quieres añadir?");
                unidades=sc.nextInt();
                break;
            case 3:
                break;
            case 4:
                System.out.println("Salir del menu.");
                break;
        }
    }while(opciones<=4);
}
}
