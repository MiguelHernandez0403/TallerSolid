public class TransferenciaBancaria implements MetodoPago {

    private String numeroCuenta;
    private String banco;
    private String titularCuenta;

    public TransferenciaBancaria(String numeroCuenta, String banco, String titularCuenta) {
        this.numeroCuenta = numeroCuenta;
        this.banco = banco;
        this.titularCuenta = titularCuenta;
    }

    @Override
    public boolean validarPago(double monto) {
        return numeroCuenta.length() >= 8;
    }

    @Override
    public boolean procesarPago(double monto) {
        System.out.println("Transferencia bancaria realizada por $" + monto);
        return true;
    }

    @Override
    public String generarComprobante() {
        return "Transferencia aprobada - Banco: " + banco;
    }
}