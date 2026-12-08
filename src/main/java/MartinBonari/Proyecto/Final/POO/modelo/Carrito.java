package MartinBonari.Proyecto.Final.POO.modelo;

import java.util.ArrayList;
import java.util.List;

public class Carrito {
	private Long id;
	private Cliente cliente;
	private List<ItemCarrito> items;
	
	public Long getId() {
		return id;
	}
	
	public Cliente getCliente() {
		return cliente;
	}
	
	public List<ItemCarrito> getItems() {
		return items;
	}

	
	/**
	 * @param cliente
	 * @param items
	 */
	public Carrito(Cliente cliente) {
		if(cliente==null) {
			throw new IllegalArgumentException("el cliente es nulo");
		}
		this.cliente = cliente;
		this.items = new ArrayList<>();
	}
	
	public void agregarProducto(ItemCarrito producto) {
		items.add(producto);
	}
	
	public void eliminarProducto(ItemCarrito producto) {
		items.remove(producto);
	}
	
	public void validarProducto(ItemCarrito producto) {
		if(producto==null) {
			throw new IllegalArgumentException("el item es nulo");
		}
	}
	
	public double calcularPrecioTotal() {
		double precioTotal=0;
		for(ItemCarrito ic:items) {
			precioTotal=precioTotal+ic.calcularPrecio();
		}
		return precioTotal;
	}
}