package MartinBonari.Proyecto.Final.POO.excepcion;

/**
 * Excepción para recursos que no existen o no están registrados.
 */
public class RecursoNoEncontradoException extends IllegalArgumentException {
    private static final long serialVersionUID = 1L;

    public RecursoNoEncontradoException(String mensaje) {
        super(mensaje);
    }
}
