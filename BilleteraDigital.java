public class BilleteraDigital implements MetodoPago {

    private String numeroCelular;
    private String proveedor;
    private double saldoDisponible;

    public BilleteraDigital(String numeroCelular, String proveedor, double saldoDisponible) {
        this.numeroCelular = numeroCelular;
        this.proveedor = proveedor;
        this.saldoDisponible = saldoDisponible;
    }

    @Override
    public boolean validarPago(double monto) {
        return saldoDisponible >= monto;
    }

    @Override
    public boolean procesarPago(double monto) {
        saldoDisponible -= monto;
        System.out.println("Pago con billetera digital por $" + monto);
        return true;
    }

    @Override
    public String generarComprobante() {
        return "Pago aprobado - Billetera: " + proveedor;
    }
}