import java.util.Scanner;
public class Notasalumnos {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opciones;
        int[] notas = {-1,10,-1};
        String[] alumnos = {"Luis","Miguel","Rosa"};
        do {
            mostrarmenu();
            opciones= sc.nextInt();
            switch (opciones) {
                case 1:
                    corregir(notas,alumnos);
                    break;
                case 2:
                    listacorregidos(notas,alumnos);
                    break;
                case 3:
                    listanocorregidos(notas,alumnos);
                    break;
                case 4:
                    media(notas);
                    break;
                case 6:
                    System.out.println("Salir del programa");
                    break;
                default:
                    System.out.println("Opción incorrecta");
                    break;
            }
        }while(opciones<=6);
    }
    public static void mostrarmenu(){
        Scanner sc=new Scanner(System.in);
        System.out.println("Las opciones del menu son las siguientes:");
        System.out.println("1- Corregir examenes");
        System.out.println("2- Lista examenes corregidos");
        System.out.println("3- Lista examenes no corregidos");
        System.out.println("4- Calcular media");
        System.out.println("6- Salir");
    }
    public static void corregir(int[] notas, String[] alumnos) {
        Scanner sc = new Scanner(System.in);

        System.out.println("\n--- CORRECCIÓN DE EXÁMENES ---");

        for(int i = 0; i < alumnos.length; i++) {
            // Si la nota es -1 significa que aún no está corregido
            if(notas[i] == -1) {
                System.out.print("Introduce la nota de " + alumnos[i] + ": ");
                notas[i] = sc.nextInt();
            } else {
                System.out.println("El examen de " + alumnos[i] + " ya está corregido (Nota: " + notas[i] + ")");
            }
        }
    }
    public static void listacorregidos(int[]notas, String[]alumnos){
        Scanner sc =new Scanner(System.in);
        System.out.println("\n--- LISTA DE EXAMENES CORREGIDOS ---");
        for(int i=0;i<notas.length;i++){
            if(notas[i]>=0){
                System.out.println(alumnos[i]+" -> "+" Examen corregido "+" -> "+notas[i]);
            }else {
                System.out.println("El examen de "+alumnos[i]+ " aún no está corregido");
            }
        }
    }
    public static void listanocorregidos(int[]notas, String[]alumnos){
        Scanner sc =new Scanner(System.in);
        System.out.println("\n--- LISTA DE EXÁMENES NO CORREGIDOS ---");
        for(int i=0;i<notas.length;i++){
            if(notas[i]<0){
                System.out.println(alumnos[i]+" -> "+"Examen no corregido");
            }else{
                System.out.println("El examen de "+alumnos[i]+ " ya  está corregido");
            }
        }
    }
    public static double media(int[]notas){
        System.out.println("\n--- MEDIA DE LOS EXAMENES ---");
        int acu=0;
        int veces=0;
        for (int i = 0; i <notas.length ; i++) {
            if(notas[i]>=0){
                acu+=notas[i];
                veces++;

            }
        }
        return (double) acu/veces;
    }
}
