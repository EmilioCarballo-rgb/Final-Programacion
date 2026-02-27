import java.util.LinkedList;
import java.util.List;

public class Biblioteca implements Metodos{
    private String nombre;
    private List<Libro> libros = new LinkedList<>();

    public Biblioteca() {

    }

    public Biblioteca(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void agregarLibro(Libro l){
        this.libros.add(l);
    }

    public void eliminarLibro(Libro l){
        this.libros.remove(l);
    }

    public void buscarLibroIsbn(String isbn){
        for(Libro l : libros){
            if(l.getIsbn().equals(isbn)){
                System.out.println("Libro encontrado.");
                return;
            }
        }
        System.out.println("Libro no encontrado");
    }

        public void buscarLibroTitulo(String titulo){
            for(Libro l : libros){
                if(l.getTitulo().equals(titulo)){
                    System.out.println("Libro encontrado.");
                    return;
                }
            }
            System.out.println("Libro no encontrado");
        }

        public void buscarLibroAutor(String autor){
            for(Libro l : libros){
                if(l.getAutor().equals(autor)){
                    System.out.println("Libro encontrado."); 
                    return;  
                }
            }
            System.out.println("Libro no encontrado.");
        }

        public void obtenerLibrosDispo(boolean d){
            for(Libro l : libros){
                if(l.isDisponible() == d){
                    System.out.println("Titulo: " + l.getTitulo() + ", Autor: " + l.getAutor() + ", Año: " + l.getAñoPub());
                }
            }
        }
        public void obtenerLibrosPrestados(){
            for(Libro l : libros){
                if(!l.isDisponible()){
                    System.out.println("Titulo: " + l.getTitulo() + ", Autor: " + l.getAutor() + ", Año: " + l.getAñoPub());
                }
            }
        }

        @Override
        public String mostrarInfo(){  
            return "Nombre: " + nombre + " Libros: " + libros;
        }

        
}
