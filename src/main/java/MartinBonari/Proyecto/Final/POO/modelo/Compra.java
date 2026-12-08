package MartinBonari.Proyecto.Final.POO.modelo;
import java.time.LocalDateTime;
import java.util.List;

public class Compra {
	private Long id;
	private LocalDateTime fecha;
	private double totalSinDescuento;
	private double totalConDescuento;
	private List<DetalleCompra> detalleDeLaCompra;
	private Cliente cliente;
	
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
	public List<DetalleCompra> getDetalleDeLaCompra() {
		return detalleDeLaCompra;
	}
	public Cliente getCliente() {
		return cliente;
	}

	/**
	 * @param fecha
	 * @param totalSinDescuento
	 * @param totalConDescuento
	 * @param detalleDeLaCompra
	 */
	public Compra(LocalDateTime fecha, double totalSinDescuento, double totalConDescuento,
			List<DetalleCompra> detalleDeLaCompra, Cliente cliente) {
		this.fecha = LocalDateTime.now();
		this.totalSinDescuento = totalSinDescuento;
		this.totalConDescuento = totalConDescuento;
		this.detalleDeLaCompra = detalleDeLaCompra;
		this.cliente = cliente;
	}
}