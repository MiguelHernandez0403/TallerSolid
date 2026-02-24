
public interface MetodoPago
{
    boolean validarPago(double monto);

    boolean procesarPago(double monto);

    String generarComprobante();
}