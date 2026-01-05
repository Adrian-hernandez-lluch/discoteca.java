import java.util.Scanner;
public class promedios {
    public static void main() {
        Scanner sc = new Scanner(System.in);
        int alumnos,acu=0,nota,media;
        System.out.println("¿Cuantos alumnos sois en clase?");
        alumnos=sc.nextInt();
        for (int i=1;i<=alumnos;i++){
            System.out.println("¿Que nota tienes?");
            nota= sc.nextInt();
            acu+=nota;
        }
        media=acu/alumnos;
        System.out.println("La nota media de la clase es "+media);
    }
}