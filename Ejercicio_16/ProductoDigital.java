public class ProductoDigital extends Producto {

    private String enlaceDescarga;

    public ProductoDigital(String nombre, double precio, String enlaceDescarga) {
        super(nombre, precio);
        this.enlaceDescarga = enlaceDescarga;
    }

    @Override
    public void mostrarDetalle() {
        System.out.println("Producto digital: " + nombre + " | Precio: $" + precio
                + " | Descarga: " + enlaceDescarga);
    }
}
