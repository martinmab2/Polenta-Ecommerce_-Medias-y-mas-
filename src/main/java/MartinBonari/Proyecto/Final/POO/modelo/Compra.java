
package MartinBonari.Proyecto.Final.POO.modelo;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.*;

@Entity
@Table(name = "compras")
public class Compra {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime fecha;

    private double totalSinDescuento;

    private double totalConDescuento;

    private double cashbackObtenido;

    @OneToMany(mappedBy = "compra",
               cascade = CascadeType.ALL,
               orphanRemoval = true)
    private List<DetalleCompra> detalleDeLaCompra = new ArrayList<>();

    @ManyToOne
    @JoinColumn(name = "cliente_id", nullable = false)
    private Cliente cliente;

    protected Compra() {
    }

    public Compra(double totalSinDescuento, double totalConDescuento,double cashbackObtenido,List<DetalleCompra> detalleDeLaCompra, Cliente cliente) {
        this.fecha = LocalDateTime.now();
        this.totalSinDescuento = totalSinDescuento;
        this.totalConDescuento = totalConDescuento;
        this.cashbackObtenido = cashbackObtenido;
        this.detalleDeLaCompra = detalleDeLaCompra;
        this.cliente = cliente;
        for (DetalleCompra detalle : detalleDeLaCompra) {
            detalle.asignarCompra(this);
        }
    }
    public Long getId() {
        return id;
    }
    public LocalDateTime getFecha() {
        return fecha;
    }
    public double getTotalSinDescuento() {
        return totalSinDescuento;
    }
    public double getTotalConDescuento() {
        return totalConDescuento;
    }
    public double getCashbackObtenido() {
        return cashbackObtenido;
    }
    public List<DetalleCompra> getDetalleDeLaCompra() {
        return detalleDeLaCompra;
    }
    public Cliente getCliente() {
        return cliente;
    }
}
