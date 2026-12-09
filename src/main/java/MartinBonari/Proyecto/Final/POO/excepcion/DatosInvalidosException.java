package MartinBonari.Proyecto.Final.POO.excepcion;

/**
 * Excepción para datos que no cumplen las reglas de validación.
 */
public class DatosInvalidosException extends IllegalArgumentException {
    private static final long serialVersionUID = 1L;

    public DatosInvalidosException(String mensaje) {
        super(mensaje);
    }
}
