public class App {

    public static void main(String[] args) {
        System.out.println(" INICIO DE PRUEBAS DE COMPLEJIDAD");
        System.out.println();
        
        // Ejecución de Complejidad O(1)
        new ComplejidadConstante().ejemplo();
        System.out.println();

        // Ejecución de Complejidad O(n)
        new ComplejidadLineal().ejemplo();
        System.out.println();

        // Ejecución de Complejidad O(n^2)
        new ComplejidadCuadratica().ejemplo(); 
        System.out.println();

        // Ejecución de Complejidad O(log n)
        new ComplejidadLogaritmica().ejemplo();
        System.out.println();

        // Ejecución de Complejidad O(n log n)
        new ComplejidadNLogN().ejemplo();
    }
}

    
