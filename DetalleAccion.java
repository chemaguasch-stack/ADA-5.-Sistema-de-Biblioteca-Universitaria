package biblioteca.transacciones;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Composición: DetalleAccion solo existe dentro de Transaccion.
 * Si se elimina la Transaccion, este objeto también desaparece.
 */
public class DetalleAccion {

    private LocalDateTime fecha;
    private String tipoAccion;  // PRÉSTAMO, DEVOLUCIÓN, REGISTRO_MATERIAL, REGISTRO_USUARIO
    private String descripcion;

    private static final DateTimeFormatter FMT =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

    public DetalleAccion(String tipoAccion, String descripcion) {
        this.fecha       = LocalDateTime.now();
        this.tipoAccion  = tipoAccion;
        this.descripcion = descripcion;
    }

    public LocalDateTime getFecha()    { return fecha; }
    public String getTipoAccion()      { return tipoAccion; }
    public String getDescripcion()     { return descripcion; }

    public void setTipoAccion(String t)  { this.tipoAccion = t; }
    public void setDescripcion(String d) { this.descripcion = d; }

    public String getFechaFormateada() {
        return fecha.format(FMT);
    }

    @Override
    public String toString() {
        return String.format("%s | %-22s | %s",
                getFechaFormateada(), tipoAccion, descripcion);
    }
}
