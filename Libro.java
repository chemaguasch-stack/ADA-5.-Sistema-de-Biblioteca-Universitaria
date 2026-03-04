package biblioteca.modelo;

import biblioteca.interfaces.Prestable;

public class Libro extends MaterialBiblioteca implements Prestable {

    private String isbn;
    private int numeroPaginas;

    public Libro(String id, String titulo, String autor, int anio,
                 String isbn, int numeroPaginas) {
        super(id, titulo, autor, anio);
        this.isbn = isbn;
        this.numeroPaginas = numeroPaginas;
    }

    public String getIsbn()        { return isbn; }
    public int getNumeroPaginas()  { return numeroPaginas; }
    public void setIsbn(String isbn) { this.isbn = isbn; }
    public void setNumeroPaginas(int n) { this.numeroPaginas = n; }

    @Override
    public void mostrarInfo() {
        System.out.println("┌─────────────────────────────────────────┐");
        System.out.println("│  LIBRO                                  │");
        System.out.printf( "│  ID        : %-27s│%n", getId());
        System.out.printf( "│  Título    : %-27s│%n", getTitulo());
        System.out.printf( "│  Autor     : %-27s│%n", getAutor());
        System.out.printf( "│  Año       : %-27d│%n", getAnio());
        System.out.printf( "│  ISBN      : %-27s│%n", isbn);
        System.out.printf( "│  Páginas   : %-27d│%n", numeroPaginas);
        System.out.printf( "│  Estado    : %-27s│%n", isDisponible() ? "DISPONIBLE" : "PRESTADO");
        System.out.println("└─────────────────────────────────────────┘");
    }

    @Override
    public boolean prestar(Usuario usuario) {
        if (!isDisponible()) return false;
        setDisponible(false);
        usuario.getMaterialesPrestados().add(this);
        return true;
    }

    @Override
    public boolean devolver(Usuario usuario) {
        if (isDisponible()) return false;
        setDisponible(true);
        usuario.getMaterialesPrestados().remove(this);
        return true;
    }
}
