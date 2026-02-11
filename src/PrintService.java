public class PrintService {
    private PrintQueue cola;

    public PrintService() {
        this.cola = new PrintQueue();
    }

    public void addTrabajo(String usuario, int paginas, char prioridad) {
        PrintJob trabajo = new PrintJob(usuario,paginas, prioridad);
        cola.enqueue(trabajo);
    }


    public void addTrabajo(String usuario, int paginas) {
        PrintJob trabajo = new PrintJob(usuario,paginas);
        cola.enqueue(trabajo);
    }

    public void procesarSiguiente() {
        PrintJob trabajo = cola.dequeue();
        if (trabajo == null) {
            System.out.println("No hay trabajos");
            return;
        }

        System.out.println(trabajo);
    }

    public void mostrarTodo() {
        cola.mostrar();
        System.out.println();
    }

    public boolean estaVacia() {
        return cola.estaVacia();
    }
}