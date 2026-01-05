import java.util.Scanner;
public class ejer47 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int dias;
        char vocales;
        int result1,result2,result3,result4;
        System.out.println("Bienvenido al hotel de Valencia C.F");
        System.out.println("Cuantos dias desea hospedarse aquí?");
        dias= sc.nextInt();
        System.out.println("Acontinuación elige la categoria de habitación (A-D):");
        vocales=sc.next().toUpperCase().charAt(0);
        switch (vocales){
            case 'A':
                result1=200*dias;
                System.out.println("El precio por hospedarse será de: "+result1);
                break;
            case 'B':
                result2=180*dias;
                System.out.println("El precio por hospedarse será de: "+result2);
                break;
            case 'C':
                result3=120*dias;
                System.out.println("El precio por hospedarse será de: "+result3);
                break;
            case 'D':
                result4=80*dias;
                System.out.println("El precio por hospedarse será de: "+result4);
                break;


        }

    }
}
