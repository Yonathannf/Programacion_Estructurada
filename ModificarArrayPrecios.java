import java.util.Scanner;

public class ModificarArrayPrecios {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Crear un array de precios
        double[] precios = {100, 200, 300, 400, 500};
        
        // Mostrar precios iniciales
        System.out.println("Precios iniciales:");
        for (double precio : precios) {
            System.out.println(precio);
        }
        
        // Modificar precios (aplicar un 10% de aumento)
        for (int i = 0; i < precios.length; i++) {
            precios[i] += precios[i] * 0.10;
        }
        
        // Mostrar precios modificados
        System.out.println("Precios modificados:");
        for (double precio : precios) {
            System.out.println(precio);
        }
    }
}
