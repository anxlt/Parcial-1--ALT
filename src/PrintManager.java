public class PrintManager {
    public static void main(String[] args) {
        PrintService servicio = new PrintService();

        servicio.addTrabajo("Jesus de Nazaret",5, 'H');
        servicio.addTrabajo("Francisco Ambiorix", 330, 'H');
        servicio.addTrabajo("Maria Antonieta de las Nieves", 76, 'M');
        servicio.addTrabajo("Alejandro Jose Liz Reynoso", 765, 'L');
        servicio.addTrabajo("Jose Gregorio Blanco Guzman",1234,'H');
        servicio.addTrabajo("Jorge Alejandro Blanco Guzman", 345);
        servicio.addTrabajo("Dinapoles Soto Bello",233,'L');

        servicio.mostrarTodo();
        servicio.procesarSiguiente();
        servicio.mostrarTodo();
        servicio.estaVacia();

        while (!servicio.estaVacia()) {
            servicio.procesarSiguiente();
        }
    }
}

/*
Escenario
El sistema de impresión puede implementarse de dos maneras:
Opción A:
Una cola de prioridad usando tres colas simples:
- Una para prioridad H
- Una para prioridad M
- Una para prioridad L
Opción B:
Una sola lista enlazada ordenada por prioridad, donde cada nuevo trabajo se inserta en la posición
correcta.
Pregunta
1. Para cada opción (A y B), determine la complejidad asintótica de las operaciones:
a. enqueue
b. dequeue
Debe expresar cada una usando:
c. Notación O (cota superior)
d. Notación Ω (cota inferior)
e. Notación Θ (cota ajustada, si aplica)
2. Suponga que el sistema recibe N trabajos y luego los procesa todos.
Para cada opción:
a. Determine la complejidad total del proceso completo:
i. Insertar los N trabajos.
ii. Procesar los N trabajos.
b. Exprese el resultado usando notación asintótica.
3. Basándose en su análisis:
   Para la opcion A, la complejidad de dequeue y enqueue sera de O(n), Ω(1) y Θ(n)
   Para la opcion B, en el caso del dequeue sera de O(1) si el tope esta al inicio,
   sera lo mismo de omega y thetha o sea constante, pero en el enqueue sera O(n) ya que debera recorrer la
   lista completa hasta llegar al final para colocar el elemento al fina, sera de omega(1) solo en el cazo que la
   lista este vacia le correspondera colocarlo al inicio y el limite superior e ingerior exacto es de theta (n), lineal.

a. ¿Cuál implementación es más eficiente en el peor caso? en el peor caso es la opcion B, porque en el caso
del dequeue el peor caso es lineal, ya que es la cabeza de la lista que saca en el dequeue es lineal la complejidad, a menos
que tenga un nodo apuntando a la cola, al final de la lista, ahi cambia la historia
b. ¿Cuál sería más simple de mantener?
La opcion b es la mas simple de mantener, tengo todo en una lista enlazada y es mas conveniente para hacer todos los procesos ahi es mas eficiente y me ahorra mas memoria que tener
tres aparte
 */