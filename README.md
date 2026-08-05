## Metodo A
    En este método primero recorrí toda la lista de proyectos y fui revisando cuáles cumplían con el workload mínimo que se pedía. Los proyectos que sí cumplían los fui guardando en un TreeSet, usando un comparador para que se ordenaran automáticamente. Decidí ordenarlos primero por el workload de mayor a menor y, si dos proyectos tenían el mismo valor, los ordené por el código en orden alfabético para mantener un orden claro.

## Metodo B
    En este método utilicé un TreeMap para crear las categorías de proyectos y un TreeSet en cada una para que los elementos también quedaran ordenados. Después recorrí la lista y, según el workload y las tareas pendientes, fui colocando cada proyecto en la categoría que le correspondía. Al final solo devolví la categoría que se pidió como parámetro, convirtiendo el Set en una lista para facilitar el resultado.

