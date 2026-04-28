package Colecciones;


import java.util.HashSet;

public class Biblioteca {

    static HashSet<String> libros = new HashSet<>();

    public static void mostrarLibros() {
        System.out.println("\nLibros disponibles:");
        for (String libro: libros) {
            System.out.println(libro);
        }
    }
    //verificar libro exist

    public  static void buscarLibro(String libro){
        if (libros.contains(libro)) {
            System.out.println("El libro si está disponible");
        } else {
            System.out.println(("El libro no está disponible"));
        }
    }

    public static void contarLibros() {
        System.out.println("Total de libros únicos: " +  libros.size());
    }

    public static void agregarLibro(String elPrincipito) {
    }
}
