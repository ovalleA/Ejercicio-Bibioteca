package biblioteca;

public class Libro {
    private String libro, autor;
    private int isbn;
    private boolean estaPrestado;

    //constructor
    public Libro(boolean estaPrestado, String libro, String autor, int isbn) {
        this.libro = libro;
        this.autor = autor;
        this.isbn = isbn;
        this.estaPrestado = estaPrestado;
    }

    //getters
    public String getLibro(){return libro;}
    public String getAutor(){return autor;}
    public int getIsbn(){return isbn;}
    public boolean getEstaPrestado(){return estaPrestado;}

    //setters
    public void setLibro(){this.libro = libro;}
    public void setAutor(){this.autor = autor;}
    public void setIsbn(){this.isbn = isbn;}
    public void setEstaPrestado(){this.estaPrestado = estaPrestado;}

    //metodos
    public void prestar() {
        System.out.println("Listo!!!!!!!------El libro ha sido prestado");
    }

    public void devolver() {
        System.out.println("Listo!!!!!!----------El libro ha sido devuelto" );
    }

}
