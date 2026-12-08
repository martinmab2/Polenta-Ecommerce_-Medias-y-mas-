package MartinBonari.Proyecto.Final.POO.modelo;
import java.util.ArrayList;
import java.util.List;

public class Cliente extends Usuario{
	private Carrito carrito;
	private List<Compra> compras;
	
	
	public Carrito getCarrito() {
		return carrito;
	}

	public List<Compra> getCompras() {
		return compras;
	}

	public Cliente(String dni, String nombre, String email, String password) {
		super(dni, nombre, email, password);
		this.compras = new ArrayList<>();
		this.carrito = new Carrito(this);
	}
	
	public void registrarCompra(Compra compra) {
		compras.add(compra);
	}
	
	public void validarCompra(Compra compra) {
		if(compra==null) {
			throw new IllegalArgumentException("compra es nula");
		}
	}
}