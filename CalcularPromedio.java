import java.util.Scanner;

public class CalcularPromedio {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int numNotas = 5; // Número de notas a ingresar
        double suma = 0;
        
        for (int i = 1; i <= numNotas; i++) {
            double nota;
            do {
                System.out.print("Ingrese la nota " + i + " (0-10): ");
                nota = scanner.nextDouble();
                if (nota < 0 || nota > 10) {
                    System.out.println("Nota inválida. Debe estar entre 0 y 10.");
                }
            } while (nota < 0 || nota > 10);
            
            suma += nota;
        }
        
        double promedio = suma / numNotas;
        System.out.println("El promedio es: " + promedio);
    }
}
