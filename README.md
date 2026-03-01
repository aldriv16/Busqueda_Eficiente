Búsqueda Eficiente sobre Grandes Volúmenes de Datos
Descripción

Este proyecto analiza el rendimiento de diferentes estructuras de datos al realizar búsquedas sobre 10,000,000 de números aleatorios entre -50,000,000 y 50,000,000.

Se implementaron:

Lista enlazada

Árbol binario de búsqueda (manual)

Tabla hash

Arreglo ordenado con búsqueda binaria

Se ejecutaron 1,000 búsquedas automáticas para medir el tiempo promedio y la memoria utilizada.

Resultados Generales

Lista enlazada: O(n) → Más lenta

Árbol binario: O(log n) → Rendimiento medio

Tabla hash: O(1) → Más rápida

Arreglo ordenado: O(log n) → Buen rendimiento

Conclusión

La tabla hash fue la estructura más eficiente en tiempo de búsqueda, aunque consume más memoria.
Para grandes volúmenes de datos donde la operación principal es buscar, es la mejor opción.
