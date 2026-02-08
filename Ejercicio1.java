import java.util.Scanner;
public class Ejercicio1{
    
    public static double centimetros() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese una medida en metros");
        double metros = sc.nextDouble();
        return (metros*100);
    }
    public static void main(String[] args){
        System.out.print("El resultado es: " + centimetros() + "cm");
    }
}