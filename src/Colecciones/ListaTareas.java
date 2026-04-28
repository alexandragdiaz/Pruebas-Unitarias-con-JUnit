package Colecciones;


import java.util.ArrayList;

public class ListaTareas {
    static  ArrayList<String> tareas = new ArrayList<>();

    public static void agregarTarea(String tarea) {
        tareas.add(tarea);
        System.out.println("Tarea agregada: " + tarea);
    }

    public static void mostrarTareas() {
        System.out.println("\nLista de tareas:");
        for (int i = 0; i < tareas.size(); i++) {
            System.out.println( i + " - " + tareas.get(i));
        }
    }

    //metodo eliminar
    public static void completarTarea(int indice) {
        if (indice >= 0 && indice < tareas.size()) { // Validamos índice válido
            System.out.println("Tarea completada: " + tareas.get(indice));
            tareas.remove(indice); // Eliminamos la tarea de la lista
        } else {
            System.out.println("Índice no válido");
        }
    }

    //metodo pa mostrar cantidad de tareas pdtes

    public static void contarTareas() {
        System.out.println("tareas pendientes: " + tareas.size());
    }
}
