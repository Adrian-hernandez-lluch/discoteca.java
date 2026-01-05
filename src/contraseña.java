
import java.awt.datatransfer.StringSelection;
import java.util.Scanner;
public class contraseña {
    public static void main(){
        Scanner sc= new Scanner(System.in);
        String contra_correcta="programacion101";
        String contra;
        System.out.println("Introduce la contraseña: ");
        contra =sc.nextLine();
        while(!contra_correcta.equals(contra)) {
            System.out.println("Introduce la contraseña: ");
            contra = sc.nextLine();
        }

            System.out.println("Contraseña correcta");
        }
    }
