import java.util.Scanner;

public class PrecioFinal {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        
        System.out.print("Ingrese el precio del producto: ");
        double precio = scanner.nextDouble();
        
        System.out.print("Ingrese el porcentaje de descuento: ");
        double descuento = scanner.nextDouble();
        
        System.out.print("Ingrese el porcentaje de impuesto: ");
        double impuesto = scanner.nextDouble();
        
        
        double precioConDescuento = precio - (precio * (descuento / 100));
        double precioFinal = precioConDescuento + (precioConDescuento * (impuesto / 100));
        
        System.out.println("El precio final es: " + precioFinal);
    }
}
