import java.util.Scanner;

public class CostoEnvio {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        
        System.out.print("Ingrese el peso del producto (kg): ");
        double peso = scanner.nextDouble();
        
        System.out.print("Ingrese la distancia de envío (km): ");
        double distancia = scanner.nextDouble();
        
        double costoBase = 50; // Costo base por distancia
        double costoEnvio = costoBase * distancia;
        
        if (peso > 5) {
            costoEnvio += 20; // Cargo adicional si el peso es mayor a 5 kg
        }
        
        System.out.println("El costo de envío es: " + costoEnvio);
    }
}
