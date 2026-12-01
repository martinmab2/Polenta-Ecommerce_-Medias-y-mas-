package MartinBonari.Proyecto.Final.POO.manager;

import java.util.ArrayList;
import java.util.List;

import MartinBonari.Proyecto.Final.POO.modelo.Carrito;
import MartinBonari.Proyecto.Final.POO.modelo.Cliente;
import MartinBonari.Proyecto.Final.POO.modelo.Compra;
import MartinBonari.Proyecto.Final.POO.modelo.Usuario;

public class ManagerEcommerce {
	private List<Compra> historialCompras;
	private List<Usuario> usuarios;
	
	public ManagerEcommerce() {
		this.historialCompras = new ArrayList<>();
		this.usuarios = new ArrayList<>();
	}
	
	public void registrarCliente(String dni, String nombre, String email, String password) {
		if(existeEmail(email)) {
			throw new IllegalArgumentException("El email ya esta asociado a otro Usuario vigente");
		}
		if(existeDni(dni)) {
			throw new IllegalArgumentException("El dni ya esta asociado a otro Usuario vigente");
		}
		Cliente cliente = new Cliente(dni, nombre, email, password);
		Carrito carrito = new Carrito(cliente);
		cliente.setCarrito(carrito);
		usuarios.add(cliente);
	}
	
	private boolean existeDni(String dni) {
		for(Usuario usuario : usuarios) {
			if(usuario.getDni().equalsIgnoreCase(dni)) {
				return true;
			}
		}
		return false;
	}
	private boolean existeEmail(String email) {
		for (Usuario u : usuarios) {
			if(u.getEmail().equalsIgnoreCase(email)) {
				return true;
			}
		}
		return false;
	}
}
