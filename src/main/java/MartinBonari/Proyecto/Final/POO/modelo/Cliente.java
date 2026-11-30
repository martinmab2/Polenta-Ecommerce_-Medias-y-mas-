package MartinBonari.Proyecto.Final.POO.modelo;

import java.util.List;

public class Cliente extends Usuario{
	private Carrito carrito;
	private List<Compra> compras;
	
	
	public Carrito getCarrito() {
		return carrito;
	}

	public void setCarrito(Carrito carrito) {
		this.carrito = carrito;
	}

	public List<Compra> getCompras() {
		return compras;
	}

	public void setCompras(List<Compra> compras) {
		this.compras = compras;
	}

	public Cliente(String dni, String nombre, String email, String password, Carrito carrito, List<Compra> compras) {
		super(dni, nombre, email, password);
		this.carrito = carrito;
		this.compras = compras;
	}

}
