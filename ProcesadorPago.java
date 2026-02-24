import java.util.Date;

public class ProcesadorPago {

    private MetodoPago metodoPago;
    private double monto;
    private Date fecha;

    public void seleccionarMetodo(MetodoPago metodoPago) {
        this.metodoPago = metodoPago;
    }

    public void ejecutarPago(double monto) {
        this.monto = monto;
        this.fecha = new Date();

        if (metodoPago.validarPago(monto)) {
            metodoPago.procesarPago(monto);
            System.out.println(metodoPago.generarComprobante());
        } else {
            System.out.println("Pago rechazado.");
        }
    }

    public void confirmarPago() {
        System.out.println("Pago confirmado en fecha: " + fecha);
    }
}