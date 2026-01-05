import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class ahorcado {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String palabra = "blanco";
        int intentosRestantes = 5;
        char letraIntento;
        char[] resultado = new char[palabra.length()];

        for (int i=0;i<resultado.length;i++)
            resultado[i]='_';

        do{
            System.out.println("Introduce una letra");
            letraIntento = sc.nextLine().charAt(0);
            int pos= palabra.indexOf(letraIntento);
            if (pos!=-1){
                resultado[pos] = letraIntento;
                System.out.println("Has acertado");
                System.out.println(new String(resultado));
            }else{
                intentosRestantes--;
                System.out.println("Has fallado");
            }

        }while(intentosRestantes!=0 &&
                !palabra.equals(new String(resultado))
        );



    }
}



