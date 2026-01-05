import java.util.Scanner;
public class discoteca{
    public static void main(){
        Scanner sc= new Scanner(System.in);
        int edad;
        System.out.println("para poder entrar necesitamos que nos diga su edad porfavor");
        edad=sc.nextInt();
        if(edad>=18){
            System.out.println("puedes pasar");

        }else{
            if (edad>=16){
                System.out.println("Puedes pasar pero solo a la sesión light");
            }else{
                System.out.println("No puedes pasar");
            }
        }
    }
}