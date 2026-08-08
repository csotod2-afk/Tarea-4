public class Libro extends Material {

    private String isbn;

    public Libro(String titulo, String autor, String isbn) {
        super(titulo, autor);
        this.isbn = isbn;
    }

    public String getIsbn() {
        return isbn;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("Libro: " + titulo + " | Autor: " + autor + " | ISBN: " + isbn);
    }
}
