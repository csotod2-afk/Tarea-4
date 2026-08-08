public class Main {
    public static void main(String[] args) {

        Material[] materiales = {
            new Libro("Cien años de soledad", "Gabriel García Márquez", "978-0307474728"),
            new Revista("National Geographic", "Varios autores", 254),
            new Libro("El Principito", "Antoine de Saint-Exupéry", "978-0156012195")
        };

        for (Material m : materiales) {
            m.mostrarInformacion();
        }
    }
}
