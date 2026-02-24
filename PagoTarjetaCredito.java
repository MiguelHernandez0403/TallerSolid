public class PagoTarjetaCredito implements MetodoPago {

    private String numeroTarjeta;
    private String titular;
    private int cvv;

    public PagoTarjetaCredito(String numeroTarjeta, String titular, int cvv) {
        this.numeroTarjeta = numeroTarjeta;
        this.titular = titular;
        this.cvv = cvv;
    }

    @Override
    public boolean validarPago(double monto) {
        return numeroTarjeta.length() == 16 && cvv > 99;
    }

    @Override
    public boolean procesarPago(double monto) {
        System.out.println("Procesando pago con Tarjeta de Crédito por $" + monto);
        return true;
    }

    @Override
    public String generarComprobante() {
        return "Pago con tarjeta crédito aprobado - Titular: " + titular;
    }
}