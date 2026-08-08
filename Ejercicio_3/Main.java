public class Main {
    public static void main(String[] args) {

        Pago[] pagos = {
            new PagoTarjeta(150.0, "4523987612345678"),
            new PagoEfectivo(80.0, 100.0),
            new PagoEfectivo(50.0, 40.0) // caso de monto insuficiente
        };

        for (Pago p : pagos) {
            p.procesarPago();
            System.out.println("-------------------------");
        }
    }
}