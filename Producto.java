
public class Producto
{
    private int idProducto;
    private String nombre;
    private double precio;

    public Producto(int idProducto, String nombre, double precio) {
        this.idProducto = idProducto;
        this.nombre = nombre;
        this.precio = precio;
    }

    public double obtenerPrecio() {
        return precio;
    }

    public void aplicarDescuento(double porcentaje) {
        precio = precio - (precio * porcentaje / 100);
    }

    public void mostrarDetalle() {
        System.out.println("Producto: " + nombre + " Precio: $" + precio);
    }
}