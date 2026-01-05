import java.util.Scanner;
public class vectores3{
    public static void main(){
        Scanner sc= new Scanner(System.in);
        String[] nombres= new String[5];
        int[] edades= new int[20];
        for(int i=0;i< nombres.length;i++){
            System.out.print("Dime el nombre: ");
            nombres[i]=sc.nextLine();
            System.out.println("Dime la edad: ");
            edades[i]=sc.nextInt();
            sc.nextLine();
        }
        for(int i=0;i<= edades.length;i++){
            if(edades[i]>=18){
                System.out.println("Si es mayor de edad, "+nombres[i]+"es"+edades[i]);
            } else{
                System.out.println("Si es menor de edad, "+nombres[i]+"es"+edades[i]);
            }


        }

    }
}
