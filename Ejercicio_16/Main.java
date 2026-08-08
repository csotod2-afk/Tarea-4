public class Main {
    public static void main(String[] args) {

        Producto[] productos = {
            new ProductoFisico("Teclado mecánico", 45.0, 1.2),
            new ProductoDigital("Curso de Java", 20.0, "www.tienda.com/descargas/curso-java"),
            new ProductoFisico("Monitor 24 pulgadas", 150.0, 4.5)
        };

        for (Producto p : productos) {
            p.mostrarDetalle();
        }
    }
}
