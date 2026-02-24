public class Main {

    public static void main(String[] args) {

        Usuario usuario = new Usuario(1, "Miguel", "miguel@mail.com");
        usuario.registrarse();

        Producto producto = new Producto(10, "Audifonos", 150000);
        producto.mostrarDetalle();

        Orden orden = new Orden(1001);
        orden.calcularTotal(producto.obtenerPrecio());

        MetodoPago pago = new PagoPayPal("miguel@mail.com", "1234", 200000);

        ProcesadorPago procesador = new ProcesadorPago();
        procesador.seleccionarMetodo(pago);
        procesador.ejecutarPago(orden.getTotal());
        procesador.confirmarPago();

        orden.confirmarOrden();
    }
}