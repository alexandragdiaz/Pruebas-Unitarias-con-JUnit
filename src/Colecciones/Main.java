package Colecciones;

public class Main {

    public static void main(String[] args) {


        // LISTA DE TAREAS

        ListaTareas.agregarTarea("Estudiar Java");
        ListaTareas.agregarTarea("Hacer ejercicio");
        ListaTareas.mostrarTareas();
        ListaTareas.completarTarea(0); // Eliminamos la primera tarea
        ListaTareas.contarTareas();


        // BIBLIOTECA

        Biblioteca.agregarLibro("El principito");
        Biblioteca.agregarLibro("1984");
        Biblioteca.agregarLibro("El principito"); // No se duplicará
        Biblioteca.mostrarLibros();
        Biblioteca.buscarLibro("1984");
        Biblioteca.contarLibros();




        DirectorioTrabajadores.agregarTrabajador("Ana", 2000);
        DirectorioTrabajadores.agregarTrabajador("Luis", 2500);
        DirectorioTrabajadores.mostrarTrabajadores();
        DirectorioTrabajadores.actualizarSalario("Ana", 3000);
        DirectorioTrabajadores.calcularPromedio();
    }
}
