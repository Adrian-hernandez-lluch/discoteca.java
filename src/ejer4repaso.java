import java.util.Scanner;
public class ejer4repaso {


    public static void main(String[] args){
        int num1 = 0;
        int num2 = 0;
        int num3 = 0;
        int elevado;

        menu("1");
        num1 = pedirnumero();

        menu("2");
        num2 = pedirnumero();

        menu("3");
        num3 = pedirnumero();

        elevado = masElevado(num1,num2);
        elevado = masElevado(num3,elevado);
        System.out.println(elevado);
    }

    private static void menu (String numero) {
        System.out.println("Introduce un número " + numero);
    }

    private static int pedirnumero(){
        Scanner sc = new Scanner(System.in);
        return sc.nextInt();
    }

    public static int masElevado(int num1,int num2){
        if(num1>=num2){
            return num1;
        }else{
            return num2;
        }
    }
}
