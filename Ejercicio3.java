import java.util.Scanner;
public class Ejercicio3 {
    public static void mostrarMenu() {
        System.out.println("\n -----Calculadora-----");
        System.out.println("1.Sumar");
        System.out.println("2.Restar");
        System.out.println("Seleccione una opcion: ");
    }
    public static int sumar() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese un numero entero: ");
        int a = sc.nextInt();
        System.out.println("Ingrese otro numero entero: ");
        int b = sc.nextInt();
        return a + b;
    }
    public static int restar() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese un numero entero: ");
        int a = sc.nextInt();
        System.out.println("Ingrese otro numero entero: ");
        int b = sc.nextInt();
        return a - b;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;
        do{
            mostrarMenu();
            opcion = sc.nextInt();
            switch(opcion){
                case 1->System.out.println("La suma es: " + sumar());
                case 2->System.out.println("La resta es: " + restar());
                default-> System.out.println("Opcion no valida");
            }
        }while(opcion!=2);
    }
}