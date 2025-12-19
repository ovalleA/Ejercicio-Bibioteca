package biblioteca;

public class claseMiembro {
    private String nombre;
    private int idMiembro;
    private String[] librosPrestados = new String[3];

    //constructor
    public claseMiembro(String nombre, int idMiembro){
        this.nombre= nombre;
        this.idMiembro = idMiembro;
    }


    //metodos
    public void pedirLibro() {
        System.out.println("se esta pidiendo un libro");
        System.out.println("se entrego el libro");
    }

    public void devolverLibro() {
        System.out.println("se esta devolviendo un libro");
    }
}
