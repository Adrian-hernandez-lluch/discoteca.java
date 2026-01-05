import java.util.Scanner;
public class precio2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double acu=0, tope=50000.0;
        double[]cesta= new double[10000];
        for(int i=cesta.length-1;i>=0;i--){
            cesta[i]=Math.random()*100;
        }
        for (int i=0;i<=cesta.length;i++){
            if((acu+cesta[i])>tope){
                System.out.println("Dejo de comprar en "+i);
                System.out.println("He comprado"+i+"artículos");
                break;
            }
        }

    }

}

