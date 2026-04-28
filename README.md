# **SECCIÓN 1 — Investigación Teórica.**
## **1. ¿Qué es la Teoría de la Complejidad?**
#### La Teoría de la Complejidad Computacional es una rama de la informática que se encarga de clasificar los problemas según su dificultad inherente y los recursos necesarios para resolverlos. En lugar de analizar un programa específico, estudia cuánto tiempo y memoria requiere un algoritmo a medida que el tamaño de la entrada ($n$) crece.
#### ***Analogía:** Supongamos que tenemos que organizar nuestra biblioteca. Si tenemos 10 libros, podemos hacerlo rápido. Si tenemos 1 millón, la estrategia que utilicemos determinará si terminamos en una tarde o en diez años. La complejidad mide ese "esfuerzo" extra por cada libro que añadimos.
## **2. Eficiencia de Algoritmos**
#### La eficiencia es la medida en que un algoritmo utiliza de forma óptima los recursos del sistema. Se divide en dos pilares:
#### ***Coste Temporal:** Representa el tiempo que tarda un algoritmo en ejecutarse. No se mide en segundos (ya que esto depende del hardware), sino en el número de operaciones elementales realizadas en función del tamaño de la entrada.
#### ***Coste Espacial:** Se refiere a la cantidad de memoria (RAM) que el algoritmo consume durante su ejecución e ncluye tanto el espacio para las variables de entrada como el espacio auxiliar utilizado por estructuras de datos temporales.
## **3. Factores de Tiempo de Ejecución**
#### **Factores Propios (Inherentes):** Son factores que dependen directamente de cómo fue diseñado el algoritmo:
#### ***Estructura del algoritmo:** Bucles anidados, recursividad o saltos condicionales.
#### ***Tamaño de los datos de entrada ($n$):** A mayor volumen de datos, mayor trabajo.
#### **Factores Circunstanciales (Externos):** Son elementos que varían según el entorno y no dependen del código:
#### ***Hardware:** Velocidad del procesador, tipo de memoria RAM.
#### ***Software de base:** El lenguaje de programación (C++ es usualmente más rápido que Python), el compilador o el sistema operativo.
#### ***Carga del sistema:** Otros procesos ejecutándose simultáneamente.
#### **Análisis Teórico vs. Experimental:**
#### ***Análisis Teórico:** Se realiza matemáticamente antes de programar y permite predecir el comportamiento del algoritmo de forma universal, sin importar la computadora.
#### ***Análisis Experimental:** Consiste en programar el algoritmo y medir su tiempo real con un cronómetro (benchmarking). Es útil para validar la teoría, pero depende totalmente del hardware utilizado
## **4. Notación Big O**
#### **¿Qué es?**
#### La notación Big O es un lenguaje matemático que describe el límite superior del tiempo de ejecución. Representa el "peor escenario" posible:
#### *Nos garantiza que el algoritmo nunca tardará más de lo que indica esta cota.
#### **Escenarios de Análisis:**
#### ***Peor caso (Worst Case):** El tiempo máximo que puede tardar. Es el más importante en ingeniería porque garantiza fiabilidad.
#### ***Mejor caso (Best Case):** El tiempo mínimo bajo condiciones ideales (ej. buscar un número y que sea el primero de la lista).
#### ***Caso promedio (Average Case):** El tiempo esperado tras muchas ejecuciones con datos aleatorios.
#### Big O (O), Omega (Ω), Theta (Θ):
#### ***(Cota Superior) O.:** El algoritmo es "como máximo" tan lento como esto (Techo)
#### ***Ω(Cota Inferior):** El algoritmo es "como mínimo" tan rápido como esto (Suelo)
#### ***Θ(Cota Ajustada):** El algoritmo se comporta exactamente de esta manera. Es el promedio ideal cuando el techo y el suelo coinciden.
## **5. Categorías de Complejidad Comunes**
![Descripció de la captura](assets/captura.png)
#### ***$O(1)$ - Constante:** El tiempo de ejecución no cambia sin importar si le das 1 o 1,000,000 de datos. Ejemplo: Acceder a un elemento de un array por su índice.
#### ***$O(\log n)$ - Logarítmica:** El problema se divide a la mitad en cada paso. Es extremadamente eficiente. Ejemplo: Búsqueda binaria.
#### ***$O(n)$ - Lineal:** El tiempo crece de forma proporcional al número de datos. Ejemplo: Recorrer una lista con un solo bucle for.
#### ***$O(n \log n)$ - Casi lineal:** Típico de algoritmos de ordenamiento eficientes como Merge Sort. Es el estándar de oro para procesar grandes volúmenes de datos.
#### ***$O(n^2)$ - Cuadrática:** El tiempo crece al cuadrado. Suele ocurrir cuando tienes bucles anidados. Ejemplo: Ordenamiento Burbuja o Selección.
# **SECCIÓN 2 — Ejemplos de Complejidad en Java**
## **1. Complejidad $O(1)$ – Constante**
### **Nombre del archivo:**
`ComplejidadConstante.java`
### **Definición:** 
#### La complejidad $O(1)$ indica que el timepo de ejecución de un algoritmo es constante y no depende del tamaño de los datos de entrada.
### **Ejemplo:**
#### La complejidad constante significa que el tiempo de ejecucuión no cambia sin importar el tamaño de la entrada.
### **Código de Ejemplo:**
![Descripció de la captura](assets/capconstante.png)
### **Explicación del por qué tiene esa complejidad:**
#### *El número de operaciones es fijo y no cambia.
#### *No depende del tamaño de la entrada de datos.
#### *Siempre se ejecutan las mismas instrucciones independientemente de $n$.
## **2. Complejidad $O(n)$ – Lineal**
### **Nombre del archivo:**
`ComplejidadLineal.java`
### **Definición:**
#### La complejidad $O(n)$ significa que el tiempo de ejecución crece de forma proporcional al tamaño de la entrada.
### **Ejemplo:**
#### Si el tamaño de la entrada aumenta al doble, el número de operaciones o el tiempo también aumentará al doble.
### **Código de Ejemplo:**
![Descripció de la captura](assets/caplineal.png)
### **Explicación del por qué tiene esa complejidad:**
#### *El algoritmo recorre cada uno de los elementos de la estructura.
#### *Si el arreglo tiene 100 elementos, el bucle se ejecuta 100 veces.
#### *Existe una relación directa uno a uno entre datos y tiempo.
## **3. Complejidad $O(n²)$ – Cuadrática**
### **Nombre del archivo:**
`ComplejidadCuadratica.java`
### **Definición:** 
#### La complejidad $O(n²)$ indica que el tiempo de ejecución crece de manera proporcional al cuadrado del tamaño de la entrada.
### **Ejemplo:**
#### Típica de algoritmos que usan bucles anidados para comparar elementos entre sí, como el ordenamiento por burbuja.
### **Código de Ejemplo:**
![Descripció de la captura](assets/capcuadratica.png)
### **Explicación del por qué tiene esa complejidad:**
#### *El uso de bucles anidados multiplica las iteraciones ($n \times n$).
#### *Es ineficiente para grandes volúmenes de datos debido al crecimiento acelerado del tiempo.
#### *Realiza comparaciones de todos contra todos.
## **4. Complejidad $O(log n)$ – Logarítmica**
### **Nombre del archivo:**
`ComplejidadLogaritmica.java`
### **Definición:**
#### La complejidad $O(\log n)$ representa algoritmos que reducen a la mitad el volumen de datos en cada paso.
### **Ejemplo:**
#### Búsqueda de un dato específico en una lista ordenada dividiendo el rango de búsqueda.
### **Código de Ejemplo:**
![Descripció de la captura](assets/caplog.png)
### **Explicación del por qué tiene esa complejidad:**
#### *No visita todos los elementos, solo los necesarios para reducir el rango.
#### *El número de pasos se basa en cuántas veces puedes dividir $n$ entre 2.
#### *Es extremadamente eficiente para arreglos muy grandes y ordenados.
## **5. Complejidad $O(n log n)$ – N log N**
### **Nombre del archivo:**
`ComplejidadNLogN.java`
### **Definición:**
#### Es la combinación de una división logarítmica (divide el problema) y un procesamiento lineal (une las partes).
### **Ejemplo:**
#### Es el tiempo estándar de algoritmos de ordenamiento optimizados como el que utiliza Java internamente.
### **Código de Ejemplo:**
![Descripció de la captura](assets/capnlog.png)
### **Explicación del por qué tiene esa complejidad:**
#### *Es más eficiente que $O(n²)$ y es el estándar de la industria.
#### *Divide el conjunto de datos en subproblemas más pequeños para resolverlos.
#### *Es la complejidad típica de algoritmos como MergeSort o QuickSort.
# **SECCIÓN 3 — Concluciones.**
### **¿Qué complejidad es más costosa y por qué?**
#### A través de la práctica, evidenciamos que la complejidad $O(n^2)$ (Cuadrática) es la más costosa. Esto se debe principalmente al uso de bucles anidados: por cada elemento que procesa el bucle externo, el bucle interno debe volver a recorrer los datos. Esto provoca un crecimiento acelerado en el número de operaciones; si el volumen de datos aumenta un poco, el esfuerzo del procesador se multiplica al cuadrado, volviéndolo ineficiente para manejar grandes cantidades de información en comparación con métodos más optimizados.
### **¿Qué aprendieron del análisis?**
#### Aprendimos que la eficiencia es tan importante como la funcionalidad. No basta con que un código "corra" o entregue el resultado correcto; es vital analizar el tiempo y los recursos que demanda. Descubrimos que la Teoría de la Complejidad es nuestra mejor herramienta para predecir cómo se comportará una aplicación en el mundo real cuando pase de tener 10 datos a tener millones. Además, comprendimos que algoritmos como $O(n \log n)$ son el equilibrio ideal para tareas pesadas como el ordenamiento.
### **¿Qué les sorprendió más al ver el código?**
#### Lo más sorprendente fue notar cómo pequeñas diferencias en la estructura del código generan cambios gigantescos en el rendimiento. Por ejemplo, pasar de un método burbuja ($O(n^2)$) a un método optimizado como Arrays.sort() ($O(n \log n)$) cambia totalmente la experiencia del usuario. Ver cómo una bandera de control (un simple boolean) en el método burbuja puede transformar el "mejor caso" de algo lento a algo lineal fue una revelación sobre la importancia de la optimización.
### **Conclusiones Personales**
#### ***Relación Teoría-Práctica:** Esta práctica nos permitió aterrizar conceptos abstractos de matemáticas y lógica directamente en código funcional de Java.
#### ***Criterio Profesional:** Ahora entendemos que elegir un algoritmo no es una decisión al azar, sino una evaluación técnica de costo-beneficio.
#### ***Optimización Continua:** Nos motiva a buscar siempre soluciones más rápidas y optimizadas, entendiendo que en el desarrollo de software moderno, el tiempo de procesamiento es un recurso crítico que debemos cuidar.

