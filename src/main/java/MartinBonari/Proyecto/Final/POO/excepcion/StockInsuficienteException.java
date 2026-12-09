package MartinBonari.Proyecto.Final.POO.excepcion;

/**
 * Excepción para operaciones que superan el stock disponible.
 */
public class StockInsuficienteException extends IllegalArgumentException {
    private static final long serialVersionUID = 1L;

    public StockInsuficienteException(String mensaje) {
        super(mensaje);
    }
}
