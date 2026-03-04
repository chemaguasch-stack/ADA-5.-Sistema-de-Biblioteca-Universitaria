package biblioteca.modelo;

import biblioteca.interfaces.Prestable;

public class Revista extends MaterialBiblioteca implements Prestable {

    private int numeroEdicion;
    private String periodicidad; // mensual, trimestral, etc.

    public Revista(String id, String titulo, String autor, int anio,
                   int numeroEdicion, String periodicidad) {
        super(id, titulo, autor, anio);
        this.numeroEdicion = numeroEdicion;
        this.periodicidad  = periodicidad;
    }

    public int getNumeroEdicion()       { return numeroEdicion; }
    public String getPeriodicidad()     { return periodicidad; }
    public void setNumeroEdicion(int n) { this.numeroEdicion = n; }
    public void setPeriodicidad(String p) { this.periodicidad = p; }

    @Override
    public void mostrarInfo() {
        System.out.println("┌─────────────────────────────────────────┐");
        System.out.println("│  REVISTA                                │");
        System.out.printf( "│  ID          : %-25s│%n", getId());
        System.out.printf( "│  Título      : %-25s│%n", getTitulo());
        System.out.printf( "│  Editorial   : %-25s│%n", getAutor());
        System.out.printf( "│  Año         : %-25d│%n", getAnio());
        System.out.printf( "│  Edición     : %-25d│%n", numeroEdicion);
        System.out.printf( "│  Periodicidad: %-25s│%n", periodicidad);
        System.out.printf( "│  Estado      : %-25s│%n", isDisponible() ? "DISPONIBLE" : "PRESTADO");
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
