
public class PrintJob{
    private String usuario;
    private int pages;
    private char prioridad;
    private PrintJob siguiente;

    public PrintJob(String usuario, int pages, char prioridad) {
        this.usuario = usuario;
        this.pages = pages;
        this.prioridad = prioridad;
        this.siguiente = null;
    }
    public PrintJob(String usuario, int pages) {
        this.usuario = usuario;
        this.pages = pages;
        this.prioridad = 'M';
        this.siguiente = null;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public int getPages() {
        return pages;
    }

    public void setPages(int pages) {
        this.pages = pages;
    }

    public char getPrioridad() {
        return prioridad;
    }

    public void setPrioridad(char prioridad) {
        this.prioridad = prioridad;
    }

    public PrintJob getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(PrintJob siguiente) {
        this.siguiente = siguiente;
    }

    public int getNivel() {
        switch (prioridad) {
            case 'H': return 3;
            case 'M': return 2;
            case 'L': return 1;
            default: return 2;
        }
    }

    public boolean mayorPrioridad(PrintJob otro) {

        if (this.getNivel() > otro.getNivel()) {
            return true;
        }
        if(this.getNivel() < otro.getNivel()){
            return false;
        }
        return (this.getPages() < otro.getPages());
    }

    @Override
    public String toString() {
        return usuario + "(" + pages + " paginas,prioridad " + prioridad + ")" ;
    }
}


