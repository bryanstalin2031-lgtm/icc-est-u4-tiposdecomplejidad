import java.util.Arrays;

public class ComplejidadCuadratica {
    /**
     * Complejidad: O(n^2)
     * Razón: Contiene bucles anidados. Se imprimen los datos para observar
     * el cambio tras el proceso de ordenamiento.
     */
    public void ejemplo() {
        int[] datos = {25, 2, 15, 7, 1};
        System.out.println("Ejemplo O(n^2) - Datos originales: " + Arrays.toString(datos));
        
        int n = datos.length;
        // Algoritmo de Burbuja
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (datos[j] > datos[j + 1]) {
                    // Intercambio de valores
                    int aux = datos[j];
                    datos[j] = datos[j + 1];
                    datos[j + 1] = aux;
                }
            }
        }
        
        System.out.println("Ejemplo O(n^2) - Datos ordenados: " + Arrays.toString(datos));
    }
}
