public abstract class Animal {

    protected String nombre;

    public Animal(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    // Método abstracto: no tiene cuerpo aquí,
    // cada clase hija está OBLIGADA a implementarlo.
    public abstract void hacerSonido();
}