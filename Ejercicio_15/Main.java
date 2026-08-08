public class Main {
    public static void main(String[] args) {

        Empleado[] empleados = {
            new EmpleadoTiempoCompleto("Ana López", 1200.0),
            new EmpleadoPorHoras("Carlos Ruiz", 80, 7.5),
            new EmpleadoTiempoCompleto("María Pérez", 1500.0)
        };

        for (Empleado e : empleados) {
            System.out.println(e.getNombre() + " -> Pago: $" + e.calcularPago());
        }

        // Ejemplo de validación de datos (descomentar para probar el error):
        // Empleado invalido = new EmpleadoPorHoras("Test", -5, 10);
    }
}
