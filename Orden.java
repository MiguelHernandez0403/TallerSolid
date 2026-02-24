public class Orden {

    private int idOrden;
    private double total;
    private String estado;

    public Orden(int idOrden) {
        this.idOrden = idOrden;
        this.estado = "PENDIENTE";
    }

    public void calcularTotal(double monto) {
        this.total = monto;
    }

    public void confirmarOrden() {
        estado = "CONFIRMADA";
        System.out.println("Orden confirmada.");
    }

    public void cancelarOrden() {
        estado = "CANCELADA";
        System.out.println("Orden cancelada.");
    }

    public double getTotal() {
        return total;
    }
}