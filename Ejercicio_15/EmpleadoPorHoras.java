public class EmpleadoPorHoras extends Empleado {

    private double horasTrabajadas;
    private double tarifaHora;

    public EmpleadoPorHoras(String nombre, double horasTrabajadas, double tarifaHora) {
        super(nombre);
        if (horasTrabajadas < 0 || tarifaHora < 0) {
            throw new IllegalArgumentException("Las horas y la tarifa no pueden ser negativas.");
        }
        this.horasTrabajadas = horasTrabajadas;
        this.tarifaHora = tarifaHora;
    }

    @Override
    public double calcularPago() {
        return horasTrabajadas * tarifaHora;
    }
}
