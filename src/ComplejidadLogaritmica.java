import java.util.Arrays;

public class ComplejidadLogaritmica {
    /**
     * Complejidad: O(log n)
     * Razón: La búsqueda binaria divide el espacio de búsqueda a la mitad
     * en cada iteración, encontrando el dato en muy pocos pasos.
     */
    public void ejemplo() {
        int[] datos = {10, 20, 30, 40, 50, 60};
        System.out.println("Ejemplo O(log n) - Búsqueda Binaria:");
        
        int indice = Arrays.binarySearch(datos, 30);
        System.out.println("El número 30 está en el índice: " + indice);
    }
}
