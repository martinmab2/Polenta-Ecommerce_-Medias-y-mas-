package MartinBonari.Proyecto.Final.POO.modelo;

public class DetalleCompra {
	private Producto producto;
	private int cantidad;
	private double precioUnitario;
	
	public Producto getProducto() {
		return producto;
	}
	
	public int getCantidad() {
		return cantidad;
	}
	
	public double getPrecioUnitario() {
		return precioUnitario;
	}
	
	
	/**
	 * @param producto
	 * @param cantidad
	 * @param precioUnitario
	 */
	public DetalleCompra(Producto producto, int cantidad, double precioUnitario) {
		this.producto = producto;
		this.cantidad = cantidad;
		this.precioUnitario = precioUnitario;
	}
	
	public double calcularSubtotal() {
		return cantidad*precioUnitario;
	}
}