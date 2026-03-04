package biblioteca.transacciones;

/**
 * Composición: Transaccion CONTIENE un DetalleAccion.
 * El DetalleAccion no tiene sentido fuera de esta clase.
 */
public class Transaccion {

    private static int contadorGlobal = 1;

    private int numeroTransaccion;
    private String idUsuario;
    private String idMaterial;

    // Composición — el detalle es parte integral de la transacción
    private final DetalleAccion detalle;

    public Transaccion(String idUsuario, String idMaterial,
                       String tipoAccion, String descripcion) {
        this.numeroTransaccion = contadorGlobal++;
        this.idUsuario         = idUsuario;
        this.idMaterial        = idMaterial;
        this.detalle           = new DetalleAccion(tipoAccion, descripcion);
    }

    public int getNumeroTransaccion()  { return numeroTransaccion; }
    public String getIdUsuario()       { return idUsuario; }
    public String getIdMaterial()      { return idMaterial; }
    public DetalleAccion getDetalle()  { return detalle; }

    public void setIdUsuario(String id)   { this.idUsuario = id; }
    public void setIdMaterial(String id)  { this.idMaterial = id; }

    @Override
    public String toString() {
        return String.format("#%04d | Usuario: %-8s | Material: %-8s | %s",
                numeroTransaccion,
                idUsuario   != null ? idUsuario   : "N/A",
                idMaterial  != null ? idMaterial  : "N/A",
                detalle.toString());
    }
}
