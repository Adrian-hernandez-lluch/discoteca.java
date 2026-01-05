import java.util.ArrayList;
import java.util.Iterator;
public class Iteradores {
    public static void main(String[] args){
        ArrayList<Integer> numeros=new ArrayList<>();
        numeros.add(5); numeros.add(12);
        //si la eliminación es a mitad de recorrido//
        Iterator iterator= numeros.iterator();
        while (iterator.hasNext()){
            int numero=(int) iterator.next();
            if(numero%2==0){
                iterator.remove();
            }
        }
    }
}
