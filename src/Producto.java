public class Producto {

    private String nombre;
    private double precio;
    private int cantidadStock;
    private String descripcion;

    //Constructor vacío
    public Producto() {
    }

    public Producto(String nombre, double precio, int cantidadStock, String descripcion) {
        this.nombre = nombre;
        this.precio = precio;
        this.cantidadStock = cantidadStock;
        this.descripcion = descripcion;
    }

    //Getters
    public String getNombre() {
        return nombre;
    }

    public double getPecio() {
        return precio;
    }

    public int getCantidadStock() {
        return cantidadStock;
    }

    public String getDescripcion() {
        return descripcion;
    }

    // setters
    public void setNombre(String nombre) {
        if (nombre == null || nombre.isEmpty()) {
            System.out.println("El nombre no puede estar vacío");
            return;
        }
        this.nombre = nombre;
    }

    public void setPrecio(double precio) {
        if (precio <= 0) { //Validación importante
            System.out.println("El precio debe ser mayor a cero");
            return;
        }
        this.precio = precio;
    }
    public void setCantidadStock(int cantidadStock) {
        if (cantidadStock < 0) {
            System.out.println("El stock no puede ser negativo");
            return;
        }
        this.cantidadStock = cantidadStock;
    }
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    //Metodo para imprimir inf del producto
    public void imprimirInfoProducto() {
        System.out.println("Producto: " + nombre);
        System.out.println("Precio: $" + precio);
        System.out.println("Stock: " + cantidadStock);
        System.out.println("Descripción: " + descripcion);
    }

    // Método para calcular total (precio * cantidad)
    public double calcularTotal(int cantidad) {
        return precio * cantidad;
    }

    //metodo q verifica si hay stock suficiente
    public boolean comprobarSiHayStock(int cantidad) {
        if (cantidadStock >= cantidad) {
            return true;
        } else {
            return false;
        }
    }

    // metodo para aplicar descuento
    public double calcularDescuento(double porcentaje){
        if(porcentaje < 0 || porcentaje > 100) {
            System.out.println("Porcentaje invalido");
            return precio;
        }
        double descuento = precio * (porcentaje / 100);
        return precio - descuento;
    }
}
