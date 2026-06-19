---

## 📝 Respuestas del anexo tecnico de rendimiento

### 1. ¿Por qué la nueva estructura de búsqueda es más rápida que la búsqueda lineal anterior?

La búsqueda anterior era lineal porque usaba bucles `for` anidados que tenían que recorrer cada una de las estaciones y, dentro de cada estación, cada uno de los vehículos hasta encontrar la patente correspondiente. En el peor de los casos, esto tiene una complejidad de $O(N \times M)$ (donde $N$ es la cantidad de estaciones y $M$ la de vehículos).

La nueva estructura es más rápida porque usamos un `Map<String, Vehiculo>` (un HashMap) indexado por la patente como clave. Los mapas en Java utilizan funciones Hash que permiten acceder directamente a la posición de memoria del objeto sin necesidad de iterar sobre la colección. Esto reduce la complejidad de la búsqueda a tiempo constante $O(1)$, haciendo que la localización del vehículo sea instantánea sin importar cuántos miles de rodados o estaciones tenga el sistema.

### 2. ¿Cómo el algoritmo de deduplicación de alertas de GPS evita el problema de los bucles anidados en términos de rendimiento?

En una solución tradicional, para verificar si una alerta de GPS es duplicada, se suele comparar cada alerta nueva contra todas las alertas ya registradas usando bucles anidados, lo que dispara el costo de procesamiento a un rendimiento cuadrático $O(N^2)$.

El algoritmo de deduplicación evita esto utilizando una estructura de datos de búsqueda rápida como un `Set` (HashSet) o filtrando directamente los datos entrantes mediante el índice en un solo paso de lectura ($O(1)$ por verificación). Al meter la coordenada o el ID de la alerta en una estructura que no permite duplicados por su propia naturaleza de hashing, el sistema descarta instantáneamente los reportes repetidos en una sola pasada ($O(N)$ en total), eliminando por completo la necesidad de hacer comparaciones cruzadas con bucles anidados.

### 3. ¿Cómo resolvieron a nivel de código el ordenamiento natural sin romper la posibilidad de ordenar por tarifas de forma concurrente en memoria?

Lo resolvimos separando el criterio de ordenamiento principal de los criterios alternativos mediante el uso de dos herramientas nativas de Java:

- Para el **ordenamiento natural**, hicimos que la clase `Vehiculo` implemente la interfaz `Comparable<Vehiculo>` y sobreescribimos el método `compareTo()`, configurando la prioridad por el porcentaje de batería de menor a mayor.
- Para **no romper la posibilidad de ordenar por tarifas en memoria de forma concurrente**, creamos una clase separada llamada `VehiculoPorCostoBaseComparator` que implementa la interfaz `Comparator<Vehiculo>` y define el orden por el precio.

Como `Collections.sort()` permite pasar la lista sola (usando el orden natural de `Comparable`) o pasar la lista junto con un objeto `Comparator` específico, los dos criterios coexisten de manera independiente en el código. Esto significa que dos hilos o procesos distintos en memoria pueden ordenar la misma lista de flota al mismo tiempo bajo criterios diferentes sin pisarse ni generar conflictos de estado.
