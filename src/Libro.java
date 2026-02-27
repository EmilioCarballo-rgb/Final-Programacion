public class Libro implements Metodos{
    private String titulo;
    private String isbn;
    private String autor;
    private int añoPub;
    private boolean disponible;
    private int vecesPrestado;

    public Libro(){

    }

    public Libro(String titulo, String isbn, String autor, int añoPub, boolean disponible, int vecesPrestado){
        this.titulo = titulo;
        this.isbn = isbn;
        this.autor = autor;
        this.añoPub = añoPub;
        this.disponible = disponible;
        this.vecesPrestado = vecesPrestado;
    }

    
    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public int getAñoPub() {
        return añoPub;
    }

    public void setAñoPub(int añoPub) {
        this.añoPub = añoPub;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    public int getVecesPrestado() {
        return vecesPrestado;
    }

    public void setVecesPrestado(int vecesPrestado) {
        this.vecesPrestado = vecesPrestado;
    }

    public boolean prestar(){
        if(this.disponible){
            this.disponible = false;
            this.vecesPrestado++;
            return true;
        }else{
            return false;
        }
    }

    public boolean devolver(){
        if(!this.disponible){
            this.disponible = true;
            return true;
        }else{
            return false;
        }
    }

    @Override
    public String mostrarInfo(){
        return "Nombre: " + titulo + " ISBN: " + isbn + " Autor: " + autor + " Año Publicación: " + añoPub + " Disponible: " + disponible + " Cantidad de veces prestado: " + vecesPrestado;
    }

     @Override
    public String toString(){
        return this.titulo;
    }
    
}