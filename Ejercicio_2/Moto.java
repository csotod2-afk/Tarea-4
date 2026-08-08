public class Moto extends Vehiculo {

    private int cilindraje;

    public Moto(String marca, String modelo, int anio, int cilindraje) {
        super(marca, modelo, anio);
        this.cilindraje = cilindraje;
    }

    public int getCilindraje() {
        return cilindraje;
    }

    public void setCilindraje(int cilindraje) {
        this.cilindraje = cilindraje;
    }

    @Override
    public void mostrarDatos() {
        super.mostrarDatos();
        System.out.println("Tipo: Moto, Cilindraje: " + cilindraje + "cc");
    }
}