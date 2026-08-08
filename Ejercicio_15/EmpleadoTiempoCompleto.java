public class EmpleadoTiempoCompleto extends Empleado {

    private double salarioFijo;

    public EmpleadoTiempoCompleto(String nombre, double salarioFijo) {
        super(nombre);
        if (salarioFijo < 0) {
            throw new IllegalArgumentException("El salario no puede ser negativo.");
        }
        this.salarioFijo = salarioFijo;
    }

    @Override
    public double calcularPago() {
        return salarioFijo;
    }
}
