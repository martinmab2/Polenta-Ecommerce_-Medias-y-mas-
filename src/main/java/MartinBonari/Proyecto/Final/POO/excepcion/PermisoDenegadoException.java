package MartinBonari.Proyecto.Final.POO.excepcion;

/**
 * Excepción para operaciones que el usuario autenticado no está autorizado a realizar.
 */
public class PermisoDenegadoException extends IllegalArgumentException {
    private static final long serialVersionUID = 1L;

    public PermisoDenegadoException(String mensaje) {
        super(mensaje);
    }
}
