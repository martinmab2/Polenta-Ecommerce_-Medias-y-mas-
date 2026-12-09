
package MartinBonari.Proyecto.Final.POO.modelo;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.*;

@Entity
@Table(name = "carritos")
public class Carrito {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @OneToOne
    @JoinColumn(name = "cliente_id", nullable = false, unique = true)
    private Cliente cliente;
    @OneToMany(mappedBy = "carrito",
               cascade = CascadeType.ALL,
               orphanRemoval = true)
    private List<ItemCarrito> items = new ArrayList<>();
    protected Carrito() {}

    public Carrito(Cliente cliente) {
        if (cliente == null) {
            throw new IllegalArgumentException("el cliente es nulo");
        }
        this.cliente = cliente;
    }

    public Long getId() {
        return id;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public List<ItemCarrito> getItems() {
        return items;
    }

    public void agregarProducto(ItemCarrito item) {
        validarProducto(item);
        ItemCarrito existente = buscarItem(item.getProducto());
        if (existente != null) {
            for (int i = 0; i < item.getCantidad(); i++) {
                existente.agregarUnidad();
            }
        } else {
            item.asignarCarrito(this);
            items.add(item);
        }
    }

    public void eliminarProducto(Producto producto) {
        ItemCarrito item = buscarItem(producto);
        if (item == null) {
            throw new IllegalArgumentException("El producto no fue encontrado");
        }
        items.remove(item);
    }

    public void validarProducto(ItemCarrito item) {
        if (item == null) {
            throw new IllegalArgumentException("el item es nulo");
        }
    }

    public double calcularSubTotal() {
        double precioTotal = 0;
        for (ItemCarrito ic : items) {
            precioTotal += ic.calcularPrecio();
        }
        return precioTotal;
    }

    public ItemCarrito buscarItem(Producto producto) {
        if (producto == null) {
            throw new IllegalArgumentException("el producto es nulo");
        }
        for (ItemCarrito item : items) {
            if (item.getProducto().getCodigo().equalsIgnoreCase(producto.getCodigo())) {
                return item;
            }
        }
        return null;
    }

    public void vaciarCarrito() {
        items.clear();
    }
}
