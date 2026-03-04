package biblioteca.modelo;

import biblioteca.interfaces.Consultable;
import biblioteca.interfaces.Prestable;

public class Tesis extends MaterialBiblioteca implements Prestable, Consultable {

    private String carrera;
    private String grado;        // Licenciatura, Maestría, Doctorado
    private boolean soloSala;

    public Tesis(String id, String titulo, String autor, int anio,
                 String carrera, String grado, boolean soloSala) {
        super(id, titulo, autor, anio);
        this.carrera  = carrera;
        this.grado    = grado;
        this.soloSala = soloSala;
    }

    public String getCarrera()     { return carrera; }
    public String getGrado()       { return grado; }
    public void setCarrera(String c) { this.carrera = c; }
    public void setGrado(String g)   { this.grado = g; }
    public void setSoloSala(boolean s) { this.soloSala = s; }

    @Override
    public void mostrarInfo() {
        System.out.println("┌─────────────────────────────────────────┐");
        System.out.println("│  TESIS                                  │");
        System.out.printf( "│  ID       : %-28s│%n", getId());
        System.out.printf( "│  Título   : %-28s│%n", getTitulo());
        System.out.printf( "│  Autor    : %-28s│%n", getAutor());
        System.out.printf( "│  Año      : %-28d│%n", getAnio());
        System.out.printf( "│  Carrera  : %-28s│%n", carrera);
        System.out.printf( "│  Grado    : %-28s│%n", grado);
        System.out.printf( "│  Sala     : %-28s│%n", soloSala ? "Solo consulta en sala" : "Préstamo permitido");
        System.out.printf( "│  Estado   : %-28s│%n", isDisponible() ? "DISPONIBLE" : "PRESTADO");
        System.out.println("└─────────────────────────────────────────┘");
    }

    @Override
    public boolean prestar(Usuario usuario) {
        if (soloSala) {
            System.out.println("  ⚠ Esta tesis es solo para consulta en sala. No se puede prestar.");
            return false;
        }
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

    @Override
    public void consultarEnSala() {
        System.out.printf("  📖 Consultando en sala: \"%s\" (%s — %s)%n",
                getTitulo(), getAutor(), grado);
    }

    @Override
    public boolean esSoloSala() { return soloSala; }
}
