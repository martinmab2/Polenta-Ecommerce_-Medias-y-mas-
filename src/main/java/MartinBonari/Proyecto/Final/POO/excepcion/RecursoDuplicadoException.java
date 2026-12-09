package MartinBonari.Proyecto.Final.POO.excepcion;

/**
 * Excepción para intentar registrar recursos duplicados.
 */
public class RecursoDuplicadoException extends IllegalArgumentException {
    private static final long serialVersionUID = 1L;

    public RecursoDuplicadoException(String mensaje) {
        super(mensaje);
    }
}
