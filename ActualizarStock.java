import java.util.Scanner;

public class ActualizarStock {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Solicitar datos
        System.out.print("Ingrese el stock inicial: ");
        int stockInicial = scanner.nextInt();
        
        System.out.print("Ingrese el número de ventas: ");
        int ventas = scanner.nextInt();
        
        // Calcular stock restante
        int stockRestante = stockInicial - ventas;
        
        System.out.println("Stock restante: " + stockRestante);
    }
}
