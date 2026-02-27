public class App {
    public static void main(String[] args) throws Exception {
        
        Libro libro1 = new Libro();
        Libro libro2 = new Libro();

        libro1.setAutor("Fabricio");
        libro1.setTitulo("El rayo");
        libro1.setAñoPub(2000);
        libro1.setDisponible(true);
        libro1.setIsbn("3234");
        libro1.setVecesPrestado(2);

        libro2.setAutor("Juan Carlo");
        libro2.setTitulo("Misterio");
        libro2.setAñoPub(1987);
        libro2.setDisponible(false);
        libro2.setIsbn("8767");
        libro2.setVecesPrestado(8);

        Biblioteca biblio1 = new Biblioteca();

        biblio1.setNombre("Biblioteca Popular");

        biblio1.agregarLibro(libro1);
        biblio1.agregarLibro(libro2);

        ListaEnlazada lib = new ListaEnlazada();

        Usuario usuario1 = new Usuario();
        Usuario usuario2 = new Usuario();


        usuario1.setNombre("Emilio");
        usuario1.setApellido("Carballo");

        usuario1.setNombre("Rodrigo");
        usuario2.setApellido("Quiroga");

        

        System.out.println(biblio1.mostrarInfo());

        System.out.println(libro1.mostrarInfo());
        System.out.println(libro2.mostrarInfo());
        

    }
}
