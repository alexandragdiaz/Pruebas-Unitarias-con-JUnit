
public class Main {
    public static void main(String[] args) {

        // Crear producto con constructor
        Producto producto1 = new Producto("Laptop", 2000, 10, "Laptop gamer");

        // Imprimir info
        producto1.imprimirInfoProducto();

        System.out.println("-------------");

        // Calcular total por compra
        double total = producto1.calcularTotal(2);
        System.out.println("Total por 2 unidades: $" + total);

        // Verificar stock
        if (producto1.comprobarSiHayStock(5)) {
            System.out.println("Hay stock disponible");
        } else {
            System.out.println("No hay suficiente stock");
        }

        // Aplicar descuento
        double precioConDescuento = producto1.calcularDescuento(10);
        System.out.println("Precio con descuento: $" + precioConDescuento);

        System.out.println("-------------");

        // Probar validaciones
        producto1.setPrecio(-50); // inválido
        producto1.setCantidadStock(-3); //  inválido
    }
}