package biblioteca.modelo;

public abstract class MaterialBiblioteca {

    private String id;
    private String titulo;
    private String autor;
    private int anio;
    private boolean disponible;

    public MaterialBiblioteca(String id, String titulo, String autor, int anio) {
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.anio = anio;
        this.disponible = true;
    }

    // Getters
    public String getId()       { return id; }
    public String getTitulo()   { return titulo; }
    public String getAutor()    { return autor; }
    public int getAnio()        { return anio; }
    public boolean isDisponible() { return disponible; }

    // Setters
    public void setId(String id)           { this.id = id; }
    public void setTitulo(String titulo)   { this.titulo = titulo; }
    public void setAutor(String autor)     { this.autor = autor; }
    public void setAnio(int anio)          { this.anio = anio; }
    public void setDisponible(boolean disponible) { this.disponible = disponible; }

    // Método abstracto — polimorfismo
    public abstract void mostrarInfo();

    @Override
    public String toString() {
        return String.format("[%s] %s — %s (%d) | %s",
                id, titulo, autor, anio,
                disponible ? "DISPONIBLE" : "PRESTADO");
    }
}
