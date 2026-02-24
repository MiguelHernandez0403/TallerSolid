public class PagoPayPal implements MetodoPago {

    private String correo;
    private String contrasena;
    private double saldo;

    public PagoPayPal(String correo, String contrasena, double saldo) {
        this.correo = correo;
        this.contrasena = contrasena;
        this.saldo = saldo;
    }

    @Override
    public boolean validarPago(double monto) {
        return saldo >= monto;
    }

    @Override
    public boolean procesarPago(double monto) {
        saldo -= monto;
        System.out.println("Pago realizado con PayPal por $" + monto);
        return true;
    }

    @Override
    public String generarComprobante() {
        return "Pago PayPal aprobado - Cuenta: " + correo;
    }
}