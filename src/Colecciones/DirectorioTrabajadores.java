package Colecciones;

import java.util.HashMap; // Importamos HashMap
import java.util.Map;     // Para recorrer el mapa

public class DirectorioTrabajadores {

    // HashMap almacena clave (nombre) y valor (salario)
    static HashMap<String, Double> trabajadores = new HashMap<>();

    //Metodo para agregar trabajador
    public static void agregarTrabajador(String nombre, double salario) {
        trabajadores.put(nombre, salario); // Asocia nombre con salario
        System.out.println("Trabajador agregado: " + nombre);
    }

    // Metodo para mostrar trabajadores
    public static void mostrarTrabajadores() {
        System.out.println("\nDirectorio de trabajadores:");
        for (Map.Entry<String, Double> entry : trabajadores.entrySet()) {
            // entry.getKey() obtiene nombre
            // entry.getValue() obtiene salario
            System.out.println(entry.getKey() + " - $" + entry.getValue());
        }
    }

    // Método para actualizar salario
    public static void actualizarSalario(String nombre, double nuevoSalario) {
        if (trabajadores.containsKey(nombre)) { // Verificamos si existe
            trabajadores.put(nombre, nuevoSalario); // Actualiza el valor
            System.out.println("Salario actualizado de " + nombre);
        } else {
            System.out.println("Trabajador no encontrado");
        }
    }

    // Método para calcular promedio
    public static void calcularPromedio() {
        double suma = 0;

        for (double salario : trabajadores.values()) { // Recorremos solo valores
            suma += salario; // Sumamos salarios
        }

        if (trabajadores.size() > 0) {
            double promedio = suma / trabajadores.size(); // Calculamos promedio
            System.out.println("Salario promedio: $" + promedio);
        } else {
            System.out.println("No hay trabajadores");
        }
    }
}
