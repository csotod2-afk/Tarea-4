public class Vehiculo {

    // Encapsulamiento: atributos private, solo accesibles vía getters/setters
    private String marca;
    private String modelo;
    private int anio;

    public Vehiculo(String marca, String modelo, int anio) {
        this.marca = marca;
        this.modelo = modelo;
        this.anio = anio;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        if (anio > 1885) { // año del primer automóvil, validación simple
            this.anio = anio;
        }
    }

    // Método que las hijas van a sobrescribir (polimorfismo)
    public void mostrarDatos() {
        System.out.println("Marca: " + marca + ", Modelo: " + modelo + ", Año: " + anio);
    }
}