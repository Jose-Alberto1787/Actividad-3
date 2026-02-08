import java.util.Scanner;
public class Producto{
    private String descripcion;
    private String codigo;
    private String tipo;
    private Double costo;
    private Double impuesto;
    public String getDescripcion() { return descripcion; }
    public String getCodigo() { return codigo; }
    public String getTipo() { return tipo; }
    public Double getCosto() { return costo; }
    public Double getImpuesto() { return impuesto; }
    public void setDescripcion(String d) { descripcion = d; }
    public void setCodigo(String c) { codigo = c; }
    public void setTipo(String t) { tipo = t; }
    public void setCosto(Double co) { costo = co; }
    public void setImpuesto(Double i) { impuesto = i; }
    public void muestraProducto() {
        System.out.println("Producto: " + descripcion);
        System.out.println("Código: " + codigo);
        System.out.println("Tipo: " + tipo);
        System.out.println("Costo base: $" + costo);
        System.out.println("Impuesto: " + impuesto + "%");
    }
    public double calcularPrecio(double utilidad) {
        double precioConUtilidad = costo + (costo * (utilidad / 100));
        double precioFinal = precioConUtilidad + (precioConUtilidad * (impuesto / 100));
        return precioFinal;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Producto prod1 = new Producto();
        Producto prod2 = new Producto();
        try {
            System.out.println("--- INGRESE DATOS DEL PRODUCTO 1 ---");
            System.out.print("Descripción: ");
            prod1.setDescripcion(sc.nextLine());
            System.out.print("Código: ");
            prod1.setCodigo(sc.nextLine());
            System.out.print("Tipo: ");
            prod1.setTipo(sc.nextLine());
            System.out.print("Costo: ");
            prod1.setCosto(Double.parseDouble(sc.nextLine()));
            System.out.print("Impuesto (%): ");
            prod1.setImpuesto(Double.parseDouble(sc.nextLine()));
            System.out.println("\n--- INGRESE DATOS DEL PRODUCTO 2 ---");
            System.out.print("Descripción: ");
            prod2.setDescripcion(sc.nextLine());
            System.out.print("Código: ");
            prod2.setCodigo(sc.nextLine());
            System.out.print("Tipo: ");
            prod2.setTipo(sc.nextLine());
            System.out.print("Costo: ");
            prod2.setCosto(Double.parseDouble(sc.nextLine()));
            System.out.print("Impuesto (%): ");
            prod2.setImpuesto(Double.parseDouble(sc.nextLine()));
        } catch (Exception e) {
            System.out.println("Error: Ingresaste un dato no válido (usa números para costo/impuesto).");
            return; // Termina el programa si hay error
        }
        System.out.println("\n----DATOS REGISTRADOS-----");
        prod1.muestraProducto();
        prod2.muestraProducto();
        System.out.println("\n----COMPARACION---");
        String resultado = compararProductos(prod1, prod2);
        System.out.println("El producto más caro es: " + resultado);
    }
    public static String compararProductos(Producto p1, Producto p2) {
        double utilidadParaComparar = 20.0;
        double precio1 = p1.calcularPrecio(utilidadParaComparar);
        double precio2 = p2.calcularPrecio(utilidadParaComparar);
        if (precio1 > precio2) {
            return p1.getDescripcion();
        } else if (precio2 > precio1) {
            return p2.getDescripcion();
        } else {
            return "Ambos cuestan lo mismo";
        }
    }
}
