public class PagoTarjetaDebito implements MetodoPago {

    private String numeroTarjeta;
    private String banco;
    private String clave;

    public PagoTarjetaDebito(String numeroTarjeta, String banco, String clave) {
        this.numeroTarjeta = numeroTarjeta;
        this.banco = banco;
        this.clave = clave;
    }

    @Override
    public boolean validarPago(double monto) {
        return clave.length() >= 4;
    }

    @Override
    public boolean procesarPago(double monto) {
        System.out.println("Pago con Tarjeta Débito por $" + monto);
        return true;
    }

    @Override
    public String generarComprobante() {
        return "Pago débito aprobado - Banco: " + banco;
    }
}