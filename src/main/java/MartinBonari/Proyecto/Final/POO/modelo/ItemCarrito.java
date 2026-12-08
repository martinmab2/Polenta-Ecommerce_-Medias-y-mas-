package MartinBonari.Proyecto.Final.POO.modelo;

public class ItemCarrito {
	private Producto producto;
	private int cantidad;
	
	public Producto getProducto() {
		return producto;
	}
	public int getCantidad() {
		return cantidad;
	}
	
	/**
	 * @param producto
	 * @param cantidad
	 * @param precioUnitario
	 */
	public ItemCarrito(Producto producto, int cantidad) {
		if(producto==null) {
			throw new IllegalArgumentException("el producto es nulo");
		}
		this.producto = producto;
		this.cantidad = cantidad;
		validarCantidad();
	}
	
	private void validarCantidad() {
		if(cantidad<1) {
			throw new IllegalArgumentException("cantidad invalida");
		}
	}
	
	public void agregarItem() {
		cantidad++;
	}
	
	public void quitarItem() {
		if(cantidad==1) {
			throw new IllegalArgumentException("La cantidad no puede ser menor a uno");
		}
		cantidad--;
	}
	
	public double calcularPrecio() {
		return cantidad*producto.getPrecio();
	}
}