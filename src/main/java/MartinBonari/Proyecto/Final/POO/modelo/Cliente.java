
package MartinBonari.Proyecto.Final.POO.modelo;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.*;

@Entity
@Table(name = "clientes")
@PrimaryKeyJoinColumn(name = "usuario_id")
public class Cliente extends Usuario {

    @OneToOne(mappedBy = "cliente", cascade = CascadeType.ALL)
    private Carrito carrito;

    @OneToMany(mappedBy = "cliente")
    private List<Compra> compras = new ArrayList<>();

    protected Cliente() {
    }

    public Cliente(String dni, String nombre, String email, String password) {
        super(dni, nombre, email, password);
        this.compras = new ArrayList<>();
        this.carrito = new Carrito(this);
    }

    public Carrito getCarrito() {
        return carrito;
    }

    public List<Compra> getCompras() {
        return compras;
    }

    public void registrarCompra(Compra compra) {
        compras.add(compra);
    }
}
