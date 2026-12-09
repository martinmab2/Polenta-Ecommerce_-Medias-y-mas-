
package MartinBonari.Proyecto.Final.POO.modelo;

import jakarta.persistence.*;

@Entity
@Table(name = "detalles_compra")
public class DetalleCompra {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    @JoinColumn(name = "producto_id", nullable = false)
    private Producto producto;
    private int cantidad;
    private double precioUnitario;
    @ManyToOne
    @JoinColumn(name = "compra_id", nullable = false)
    private Compra compra;
    protected DetalleCompra() {
    }
    public DetalleCompra(Producto producto, int cantidad, double precioUnitario) {
        this.producto = producto;
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
    }
    public Producto getProducto() {
        return producto;
    }
    public int getCantidad() {
        return cantidad;
    }
    public double getPrecioUnitario() {
        return precioUnitario;
    }
    public double calcularSubtotal() {
        return cantidad * precioUnitario;
    }
    public void asignarCompra(Compra compra) {
        this.compra = compra;
    }
}
