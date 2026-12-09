package MartinBonari.Proyecto.Final.POO.excepcion;

/**
 * Excepción para credenciales de acceso incorrectas.
 */
public class CredencialesInvalidasException extends IllegalArgumentException {
    private static final long serialVersionUID = 1L;

    public CredencialesInvalidasException(String mensaje) {
        super(mensaje);
    }
}
