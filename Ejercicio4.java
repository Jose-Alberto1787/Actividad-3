import java.util.Scanner;
public class Ejercicio4 {
    public static int calificacion(int cal){
        Scanner sc = new Scanner(System.in);
        do{
            System.out.println("La calificacion es invalida intente otra vez: ");
            cal = sc.nextInt();
        } while(0<=cal && cal<=100);
        return cal;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese una calificacion");
        int cal = sc.nextInt();
        System.out.println("La calificacion es: " + calificacion(cal));

    }
}