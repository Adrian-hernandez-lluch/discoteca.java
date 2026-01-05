import java.util.Scanner;
public class ejer36 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int importe, billetes500, billetes100, billetes50, billetes20,billetes10,billetes5;
        int resto = 0;
        int[]billetes={500,100,50,20,5};
        System.out.println("Importe de billetes: ");
        importe= sc.nextInt();

           /* billetes500=importe/500;
            resto=importe%500;

            billetes100=resto/100;
            resto=resto%100;

            billetes50=resto/50;
            resto=resto%50;

            billetes20=resto/20;
            resto=resto%20;

            billetes10=resto/10;
            resto=resto%10;

            billetes5=resto/5;




            System.out.println(billetes500+" billetes de 500.");
            System.out.println(billetes100+" billetes de 100.");
            System.out.println(billetes50+" billetes de 50.");
            System.out.println(billetes20+" billetes de 20.");
            System.out.println(billetes10+" billetes de 10.");
            System.out.println(billetes5+" billetes de 5.");*/

        do {

        } while (resto < 5);

    }
}
