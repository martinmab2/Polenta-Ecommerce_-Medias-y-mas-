package MartinBonari.Proyecto.Final.POO.excepcion;

/**
 * Excepción para intentar finalizar una compra sin productos.
 */
public class CarritoVacioException extends IllegalArgumentException {
    private static final long serialVersionUID = 1L;

    public CarritoVacioException(String mensaje) {
        super(mensaje);
    }
}
