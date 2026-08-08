public class Main {
    public static void main(String[] args) {

        Animal[] animales = {
            new Perro("Rex"),
            new Gato("Michi"),
            new Perro("Toby")
        };

        for (Animal a : animales) {
            a.hacerSonido();
        }
    }
}