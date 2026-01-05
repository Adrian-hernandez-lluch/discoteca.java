import java.util.Scanner;
public class dias {
    public static void main(String [] args) {
        Scanner sc = new Scanner(System.in);
        String[] dias={"lunes","martes","miércoles","jueves","viernes","sabado","domingo"};
        for(int i=0;i<8;i++){
            System.out.println("los dias de la semana són: "+dias[i]);
        }
    }
}
