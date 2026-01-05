import java.util.Scanner;
public class ejer30 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[]num=new int[10];
        for(int i=0;i< num.length;i++){
            System.out.println("Introduce el número"+(i+1)+": ");
            num[i]= sc.nextInt();
        }
        for (int i=0;i< num.length;i++){
            if(num[i]>=0&&num[i]<5){
            System.out.println("Los números positivos menores que 5: " +num[i]);
            }else if(num[i]<0&&num[i]>-5){
                System.out.println("Los números negativos mayores que -5: "+num[i]);
            }
        }
    }
}
