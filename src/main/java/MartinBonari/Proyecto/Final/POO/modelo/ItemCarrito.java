
package MartinBonari.Proyecto.Final.POO.modelo;

import jakarta.persistence.*;

@Entity
@Table(name = "items_carrito")
public class ItemCarrito {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    @JoinColumn(name = "producto_id", nullable = false)
    private Producto producto;
    private int cantidad;
    @ManyToOne
    @JoinColumn(name = "carrito_id", nullable = false)
    private Carrito carrito;
    protected ItemCarrito() {}

    public ItemCarrito(Producto producto, int cantidad) {
        if (producto == null) {
            throw new IllegalArgumentException("el producto es nulo");
        }
        this.producto = producto;
        this.cantidad = cantidad;
        validarCantidad();
    }

    public Producto getProducto() {
        return producto;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void asignarCarrito(Carrito carrito) {
        this.carrito = carrito;
    }

    private void validarCantidad() {
        if (cantidad < 1) {
            throw new IllegalArgumentException("cantidad invalida");
        }
    }

    public void agregarUnidad() {
        cantidad++;
    }

    public void quitarItem() {
        if (cantidad == 1) {
            throw new IllegalArgumentException("La cantidad no puede ser menor a uno");
        }
        cantidad--;
    }
    public double calcularPrecio() {
        return cantidad * producto.getPrecio();
    }
}