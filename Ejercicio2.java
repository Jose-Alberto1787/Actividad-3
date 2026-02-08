import java.util.Scanner;
public class Ejercicio2 {
    public static boolean Espar(int numero) {
        return numero % 2 == 0;
        }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese un numero entero");
        int numero = sc.nextInt();
        if(Espar(numero)){
            System.out.println("El numero es par");
        } else{
            System.out.println("El numero es inpar");
        }
    }
}