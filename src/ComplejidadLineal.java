public class ComplejidadLineal {
    /**
     * Complejidad: O(n)
     * Razón: Se debe visitar cada elemento del arreglo una vez.
     * Si el arreglo crece, el tiempo crece en la misma medida.
     */
    public void ejemplo() {
        int[] datos = {1, 2, 3, 4, 5};
        System.out.println("Ejemplo O(n):");
        
        for (int i = 0; i < datos.length; i++) {
            System.out.println("Procesando dato: " + datos[i]);
        }
    }
} 