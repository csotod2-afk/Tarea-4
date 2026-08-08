public class ProductoFisico extends Producto {

    private double pesoKg;

    public ProductoFisico(String nombre, double precio, double pesoKg) {
        super(nombre, precio);
        this.pesoKg = pesoKg;
    }

    public double calcularCostoEnvio() {
        // ejemplo simple: $2 por kilogramo
        return pesoKg * 2.0;
    }

    @Override
    public void mostrarDetalle() {
        System.out.println("Producto físico: " + nombre + " | Precio: $" + precio
                + " | Peso: " + pesoKg + "kg | Envío estimado: $" + calcularCostoEnvio());
    }
}
