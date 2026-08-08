public class PagoEfectivo extends Pago {

    private double montoRecibido;

    public PagoEfectivo(double monto, double montoRecibido) {
        super(monto);
        this.montoRecibido = montoRecibido;
    }

    public double getMontoRecibido() {
        return montoRecibido;
    }

    @Override
    public void procesarPago() {
        double cambio = montoRecibido - monto;
        if (cambio < 0) {
            System.out.println("Error: el monto recibido es insuficiente.");
        } else {
            System.out.println("Procesando pago en efectivo por $" + monto
                    + ". Cambio a devolver: $" + cambio);
        }
    }
}