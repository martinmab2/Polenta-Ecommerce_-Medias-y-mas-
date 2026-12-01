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
		this.cliente = cliente;
		this.items = new ArrayList<>();
	}
}