public class Carro extends Vehiculo {

    private int numPuertas;

    public Carro(String marca, String modelo, int anio, int numPuertas) {
        super(marca, modelo, anio); // reutiliza el constructor del padre
        this.numPuertas = numPuertas;
    }

    public int getNumPuertas() {
        return numPuertas;
    }

    public void setNumPuertas(int numPuertas) {
        this.numPuertas = numPuertas;
    }

    @Override
    public void mostrarDatos() {
        super.mostrarDatos(); // reutiliza la lógica del padre en vez de repetirla
        System.out.println("Tipo: Carro, Número de puertas: " + numPuertas);
    }
}