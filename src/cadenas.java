import java.util.Scanner;
public  class cadenas{
public static void main(String[] args) {
    String cadena= "Hola mundo";
    System.out.println(cadena.length());
    System.out.println(cadena.charAt(0));
    System.out.println(cadena.toUpperCase());
    System.out.println(cadena.toLowerCase());
    System.out.println(cadena.endsWith("Mundo"));
    System.out.println(cadena.endsWith("mundo"));
    System.out.println(cadena.startsWith("Hola"));
    System.out.println(cadena.startsWith("hola"));


}
}