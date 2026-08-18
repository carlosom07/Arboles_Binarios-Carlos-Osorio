# Arboles_Binarios-Carlos-Osorio
Consulta e implementacion de recorridos de árboles binarios en Java

Un árbol binario es una estructura de datos formada por nodos. Cada nodo puede tener como máximo dos hijos: un hijo izquierdo y un hijo derecho.

Una de las operaciones principales que se pueden realizar sobre un árbol es recorrer sus nodos. Existen tres formas principales de recorrer o leer un árbol binario: PreOrden, InOrden y PostOrden.

Ejemplo:

   b21
   /   \
  15    27
 /  \   /  \
7   19 23  35

PreOrden

En el recorrido PreOrden, primero se procesa la raíz, después se recorre el subárbol izquierdo y finalmente el subárbol derecho.

Orden

Raíz -> Izquierda -> Derecha

Aplicando este recorrido al árbol de ejemplo:

21 -> 15 -> 7 -> 19 -> 27 -> 23 -> 35

Por lo tanto:

PreOrden: 21 15 7 19 27 23 35

InOrden

En el recorrido InOrden, primero se recorre el subárbol izquierdo, después se procesa la raíz y finalmente se recorre el subárbol derecho.
Orden

Izquierda -> Raíz -> Derecha

Aplicando este recorrido al árbol:

7 -> 15 -> 19 -> 21 -> 23 -> 27 -> 35

Por lo tanto:

EnOrden: 7 15 19 21 23 27 35

Una característica importante es que, cuando se utiliza un árbol binario de búsqueda, el recorrido EnOrden permite obtener los elementos en orden ascendente.

PostOrden

En el recorrido PostOrden, primero se recorre el subárbol izquierdo, después el subárbol derecho y finalmente se procesa la raíz.
Orden

Izquierda -> Derecha -> Raíz

Aplicando este recorrido al árbol:

7 -> 19 -> 15 -> 23 -> 35 -> 27 -> 21

Por lo tanto:

PostOrden: 7 19 15 23 35 27 21

Implementación en Java

Los recorridos fueron implementados en Java utilizando recursividad.

Los métodos utilizados son:

mostrarArbolPreOrden()
mostrarArbolEnOrden()
mostrarArbolPostOrden()

Cada método recibe un nodo del árbol y realiza el recorrido correspondiente sobre sus hijos izquierdo y derecho.

PreOrden

Raíz -> Izquierda -> Derecha

InOrden

Izquierda -> Raíz -> Derecha

PostOrden

Izquierda -> Derecha -> Raíz

Fuente de la consulta

Hernández Bejarano, M., y Baquero Rey, L. E. (2021). Estructuras de datos: fundamentación práctica. Ediciones de la U.
Páginas consultadas: 155-158
