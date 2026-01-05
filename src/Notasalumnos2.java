import java.util.Scanner;
public class Notasalumnos2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[]notas= recopilar();
        String[]clasif=clasificarNota(notas);
        double notaMedia = promediar(notas);
        imprimir(notas,clasif);
    }
    public static int[] recopilar() {
        Scanner sc=new Scanner(System.in);
        int numalumnos;
        System.out.println("Introduce cuantos alumnos hay en la clase:");
        numalumnos = sc.nextInt();
        int[] notas = new int[numalumnos];
        for (int i = 0; i < numalumnos; i++) {
            System.out.println("Introduce la nota del alumno " + (i + 1));
            notas[i] = sc.nextInt();
        }
        return notas;
    }

    public static String clasificar(int nota){
        if(nota>=9){
           return "Sobresaliente";
        } else if (nota>=7) {
            return "Notable";
        } else if (nota>=5) {
            return "Bien";
        }else {
            return "Suspendido";
        }

    }

    public static double promediar(int[]notas){
        int acu=0;
        for (int i=0;i< notas.length;i++){
            if(notas[i]>=0){
                acu+=notas[i];

            }
        }return (double) acu/ notas.length;
    }
    public static String[] clasificarNota(int[]notas){
        String[] clasif=new String[notas.length];
        for (int i = 0; i < notas.length; i++) {
            clasif[i]=clasificar(notas[i]);
        }return clasif;
    }
    public static void imprimir(int[]notas,String[]clasificacion){
        for (int i = 0; i < notas.length ; i++) {
            System.out.println("El resultado del alumno"+ (i+1)+" esta "+clasificacion[i]+ " con un "+notas[i]);
        }
    }
}