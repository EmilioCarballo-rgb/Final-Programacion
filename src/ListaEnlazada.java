import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;


public class ListaEnlazada {
    private Nodo ultimo;
    private int tamaño;
    private Stack<Nodo> historial = new Stack<>();
    private Queue<Nodo> colaEspera = new LinkedList<>();

    public ListaEnlazada() {

    }
    
    
    public ListaEnlazada(Nodo ultimo, int tamaño) {
        this.ultimo = ultimo;
        this.tamaño = tamaño;
    }
    
    public Nodo getUltimo() {
        return ultimo;
    }


    public void setUltimo(Nodo ultimo) {
        this.ultimo = ultimo;
    }


    public int getTamaño() {
        return tamaño;
    }


    public void setTamaño(int tamaño) {
        this.tamaño = tamaño;
    }

    public void registrarPrestamo(Nodo c){
        this.historial.push(c);
        this.ultimo = c;
        this.tamaño = this.historial.size();
    }

    public void deshacerUltimo(){
        if (!historial.isEmpty()){
            this.historial.pop();
        } if (!historial.isEmpty()){
            this.ultimo = historial.peek();
        }
        else {
            this.ultimo = null;
        }
        this.tamaño = historial.size();
    }

    public Nodo verUltimo(){
        if(historial.isEmpty()){
            return null;
        }
        return this.historial.peek();
    }
    
    public void agregarElemento(Nodo dato) {
        historial.push(dato);
    }
    
    
    public boolean contiene(Nodo c) {
        return this.historial.contains(c);
    }
    
    public boolean estaVacio() {
        return this.historial.isEmpty();
    }
    
    
    public void Limpiar() {
        this.historial.clear();
        this.colaEspera.clear();
        this.ultimo = null;
        this.tamaño = 0;
    }

    public void agregarUsuarioEnEspera(Nodo usuario){
        this.colaEspera.offer(usuario);
    }

    public Nodo verSiguienteEnEspera(){
        return this.colaEspera.peek();
    }

    public Nodo prestarASiguiente(){
        if(!colaEspera.isEmpty()){
            Nodo siguiente = this.colaEspera.poll();
            registrarPrestamo(siguiente);
            return siguiente;
        }
        return null;
    }
    
}

