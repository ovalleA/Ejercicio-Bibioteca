package biblioteca;

import java.util.HashMap;

public class biblioteca {
    HashMap diccionario = new HashMap();
    HashMap miembros = new HashMap();
    private String autor, titulo, nombreMiembro, apellidoMiembro;

    //metodos
    public void agregarLibro(String titulo, String autor){
        diccionario.put(titulo, autor);
    }

    public void registrarMiembro(String nombreMienbro, String apellidoMiembro){
        miembros.put(nombreMienbro, apellidoMiembro);
        System.out.println("se agregaron correctamente");
    }

    public void buscarLibroPorTitulo(String titulo) {
        boolean libroEncontrdo = diccionario.containsKey(titulo);
        if (libroEncontrdo) {
            System.out.println("libro encontrado " + titulo.toUpperCase());
            System.out.println("su autor es " + libroEncontrdo);
        }else{
            System.out.println("el libro no ha sido encontrado");
        }
    }

    public void procesarPrestamo(String libro, String miembro){
        System.out.println("el libro " + libro + " ha sido prestado al miembro " + miembro );
    }

}
