public class ComplejidadConstante {
    /**
     * Complejidad: O(1)
     * Razón: El acceso a un índice específico de un arreglo es directo.
     * No importa si el arreglo tiene 10 o 1,000,000 de elementos.
     */
    public void ejemplo() {
        int[] datos = {10, 20, 30, 40, 50};
        System.out.println("Ejemplo O(1):");
        
        // Acceso instantáneo por índice
        int valor = datos[0]; 
        System.out.println("El primer elemento es: " + valor);
    }
} 