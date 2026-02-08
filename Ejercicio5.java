import java.util.Scanner;
public class Ejercicio5{
    public static void main(String[] args) {
        capturarVentas();
    }
    public static void capturarVentas() {
        Scanner sc = new Scanner(System.in);
        double venta = 0;
        double sumaTotal = 0;
        int contadorVentas = 0;
        System.out.println("--- Sistema de Ventas ---");
        System.out.println("Ingresa el monto de cada venta. Escribe -1 para terminar.");
        while (true) {
            try {
                System.out.print("Venta: ");
                venta = Double.parseDouble(sc.nextLine());
                if (venta == -1) {
                    break;
                }
                if (venta < 0) {
                    System.out.println("Por favor, ingresa un monto positivo.");
                    continue;
                }
                sumaTotal += venta;
                contadorVentas++;
            } catch (Exception e) {
                System.out.println("Error: Ingresa un valor numérico válido.");
            }
        }
        if (contadorVentas > 0) {
            mostrarResultados(sumaTotal, contadorVentas);
        } else {
            System.out.println("No se registraron ventas.");
        }
    }
    public static double calcularPromedio(double total, int cantidad) {
        if (cantidad == 0) return 0;
        return total / cantidad;
    }
    public static void mostrarResultados(double total, int cantidad) {
        double promedio = calcularPromedio(total, cantidad);
        System.out.println("\n--- RESUMEN FINAL ---");
        System.out.println("Número total de ventas: " + cantidad);
        System.out.println("Monto total vendido: $" + total);
        System.out.println("Promedio por venta: $" + String.format("%.2f", promedio));
    }
}