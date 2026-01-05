import java.util.Scanner;
public class funciones2 {
    public static double multiplica(double a, double b){
        return a*b;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        double x=sc.nextDouble();
        double y=sc.nextDouble();

    System.out.println(multiplica(x,y));
    }
}