public class PrintQueue {
    private PrintJob cabeza;
    private PrintJob cola;

    public PrintQueue() {
        this.cabeza = null;
        this.cola = null;
    }

    public void enqueue(PrintJob trabajo) {
        if (cabeza == null) {
            cabeza = cola = trabajo;
            return;
        }

        if (trabajo.mayorPrioridad(cabeza)) {
            trabajo.setSiguiente(cabeza);
            cabeza = trabajo;
            return;
        }

        PrintJob actual = cabeza;
        while (actual.getSiguiente() != null && !trabajo.mayorPrioridad(actual.getSiguiente())) {
            actual = actual.getSiguiente();
        }


        trabajo.setSiguiente(actual.getSiguiente());
        actual.setSiguiente(trabajo);

        if (trabajo.getSiguiente() == null) {
            cola = trabajo;
        }

    }

    public PrintJob dequeue() {
        if (cabeza == null) {
            return null;
        }

        PrintJob trabajo = cabeza;
        cabeza = cabeza.getSiguiente();

        if (cabeza == null) {
            cola = null;
        }

        return trabajo;
    }

    public void mostrar() {
        if (cabeza == null) {
            System.out.println("No hay trabajos");
            return;
        }

        PrintJob actual = cabeza;
        while (actual != null) {
            System.out.println("Imprimiendo: " + actual);
            actual = actual.getSiguiente();
        }
    }

    public boolean estaVacia() {
        if(cabeza == null){
            return true;
        }
        return false;
    }
}
