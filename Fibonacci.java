public class Fibonacci {
    public static void main(String[] args) {
        int n = 6; // Posición en la secuencia
        System.out.println("El número Fibonacci en la posición " + n + " es: " + fibonacci(n));
    }
    
    public static int fibonacci(int n) {
        // Caso base
        if (n <= 1) {
            return n;
        }
        // Llamada recursiva
        return fibonacci(n - 1) + fibonacci(n - 2);
    }
}
