public class Perro extends Animal {

    public Perro(String nombre) {
        super(nombre); // llama al constructor de Animal
    }

    @Override
    public void hacerSonido() {
        System.out.println(nombre + " dice: ¡Guau guau!");
    }
}