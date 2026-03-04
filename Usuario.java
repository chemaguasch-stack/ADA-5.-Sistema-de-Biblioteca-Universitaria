package biblioteca.modelo;

import java.util.ArrayList;
import java.util.List;

public class Usuario {

    private String id;
    private String nombre;
    private String correo;
    private String tipoUsuario; // Estudiante, Docente, Investigador

    // Agregación: los materiales existen independientemente del usuario
    private List<MaterialBiblioteca> materialesPrestados;

    public Usuario(String id, String nombre, String correo, String tipoUsuario) {
        this.id = id;
        this.nombre = nombre;
        this.correo = correo;
        this.tipoUsuario = tipoUsuario;
        this.materialesPrestados = new ArrayList<>();
    }

    // Getters
    public String getId()          { return id; }
    public String getNombre()      { return nombre; }
    public String getCorreo()      { return correo; }
    public String getTipoUsuario() { return tipoUsuario; }
    public List<MaterialBiblioteca> getMaterialesPrestados() { return materialesPrestados; }

    // Setters
    public void setId(String id)               { this.id = id; }
    public void setNombre(String nombre)       { this.nombre = nombre; }
    public void setCorreo(String correo)       { this.correo = correo; }
    public void setTipoUsuario(String tipo)    { this.tipoUsuario = tipo; }

    public void mostrarInfo() {
        System.out.println("┌─────────────────────────────────────────┐");
        System.out.println("│  USUARIO                                │");
        System.out.printf( "│  ID      : %-29s│%n", id);
        System.out.printf( "│  Nombre  : %-29s│%n", nombre);
        System.out.printf( "│  Correo  : %-29s│%n", correo);
        System.out.printf( "│  Tipo    : %-29s│%n", tipoUsuario);
        System.out.printf( "│  Préstamos activos: %-20d│%n", materialesPrestados.size());
        System.out.println("└─────────────────────────────────────────┘");
    }

    public void mostrarMaterialesPrestados() {
        if (materialesPrestados.isEmpty()) {
            System.out.println("  (Sin préstamos activos)");
            return;
        }
        for (MaterialBiblioteca m : materialesPrestados) {
            System.out.println("  → " + m);
        }
    }

    @Override
    public String toString() {
        return String.format("[%s] %s (%s)", id, nombre, tipoUsuario);
    }
}
