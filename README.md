# **SECCIÓN 2 — Ejemplos de Complejidad en Java**
## **1. Complejidad O(1) – Constante**
### **Nombre del archivo:**
`ComplejidadConstante.java`
### **Definición:** 
#### La complejidad O(1) indica que el timepo de ejecución de un algoritmo es constante y no depende del tamaño de los datos de entrada.
### **Ejemplo:**
#### La complejidad constante significa que el tiempo de ejecucuión no cambia sin importar el tamaño de la entrada.
### **Código de Ejemplo:**
![Descripció de la captura](assets/capconstante.png)
### **Explicación del por qué tiene esa complejidad:**
#### *El núnero de operaciones es fijo y no cambia.
#### *No depende del tamaño de la entrada de datos.
#### *Siempre se ejecutan las mismas instrucciones independientemente de $n$.
## **2. Complejidad O($n$) – Lineal**
### **Nombre del archivo:**
`ComplejidadLineal.java`
### **Definición:**
#### La complejidad O($n$) significa que el tiempo de ejecución crece de forma proporcional al tamaño de la entrada.
### **Ejemplo:**
#### Si el tamaño de la entrada aumenta al doble, el número de operaciones o el tiempo también aumentará al doble.
### **Código de Ejemplo:**
![Descripció de la captura](assets/caplineal.png)
### **Explicación del por qué tiene esa complejidad:**
#### *El algoritmo recorre cada uno de los elementos de la estructura.
#### *Si el arreglo tiene 100 elementos, el bucle se ejecuta 100 veces.
#### *Existe una relación directa uno a uno entre datos y tiempo.
## **3. Complejidad O($n²$) – Cuadrática**
### **Nombre del archivo:**
`ComplejidadCuadratica.java`
### **Definición:** 
#### La complejidad O($n^2$) indica que el tiempo de ejecución crece de manera proporcional al cuadrado del tamaño de la entrada.
### **Ejemplo:**
#### Típica de algoritmos que usan bucles anidados para comparar elementos entre sí, como el ordenamiento por burbuja.
### **Código de Ejemplo:**
![Descripció de la captura](assets/capcuadratica.png)
### **Explicación del por qué tiene esa complejidad:**
#### *El uso de bucles anidados multiplica las iteraciones ($n \times n$).
#### *Es ineficiente para grandes volúmenes de datos debido al crecimiento acelerado del tiempo.
#### *Realiza comparaciones de todos contra todos.
## **4. Complejidad O($log n$) – Logarítmica**
### **Nombre del archivo:**
`ComplejidadLogaritmica.java`
### **Definición:**
#### La complejidad O($\log n$) representa algoritmos que reducen a la mitad el volumen de datos en cada paso.
### **Ejemplo:**
#### Búsqueda de un dato específico en una lista ordenada dividiendo el rango de búsqueda.
### **Código de Ejemplo:**
![Descripció de la captura](assets/caplog.png)
### **Explicación del por qué tiene esa complejidad:**
#### *No visita todos los elementos, solo los necesarios para reducir el rango.
#### *El número de pasos se basa en cuántas veces puedes dividir $n$ entre 2.
#### *Es extremadamente eficiente para arreglos muy grandes y ordenados.
## **5. Complejidad O($n log n$) – N log N**
### **Nombre del archivo:**
`ComplejidadNLogN.java`
### **Definición:**
#### Es la combinación de una división logarítmica (divide el problema) y un procesamiento lineal (une las partes).
### **Ejemplo:**
#### Es el tiempo estándar de algoritmos de ordenamiento optimizados como el que utiliza Java internamente.
### **Código de Ejemplo:**
![Descripció de la captura](assets/capnlog.png)
### **Explicación del por qué tiene esa complejidad:**
#### *Es más eficiente que $O(n^2)$ y es el estándar de la industria.
#### *Divide el conjunto de datos en subproblemas más pequeños para resolverlos.
#### *Es la complejidad típica de algoritmos como MergeSort o QuickSort.


