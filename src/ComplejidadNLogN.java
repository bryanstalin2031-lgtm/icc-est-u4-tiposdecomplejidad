import java.util.Arrays;

public class ComplejidadNLogN {
    /**
     * Complejidad: O(n log n)
     * Razón: El método sort divide el arreglo y luego compara 
     * los datos para unirlos en orden.
     */
    public void ejemplo() {
        int[] numeros = {50, 10, 5, 100, 30};
        System.out.println("Ejemplo O(n log n) - Datos antes de ordenar: " + Arrays.toString(numeros));
        
        // Ordena el arreglo de forma eficiente
        Arrays.sort(numeros);
        
        // Imprime el resultado final
        System.out.println("Ejemplo O(n log n) - Datos después de ordenar: " + Arrays.toString(numeros));
    }
}
