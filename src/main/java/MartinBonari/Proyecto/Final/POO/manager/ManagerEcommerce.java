package MartinBonari.Proyecto.Final.POO.manager;

import java.util.ArrayList;
import java.util.List;

import MartinBonari.Proyecto.Final.POO.modelo.Carrito;
import MartinBonari.Proyecto.Final.POO.modelo.Cliente;
import MartinBonari.Proyecto.Final.POO.modelo.Compra;
import MartinBonari.Proyecto.Final.POO.modelo.Producto;
import MartinBonari.Proyecto.Final.POO.modelo.Usuario;

public class ManagerEcommerce {
	private List<Compra> historialCompras;
	private List<Usuario> usuarios;
	
	public ManagerEcommerce() {
		this.historialCompras = new ArrayList<>();
		this.usuarios = new ArrayList<>();
	}
	
	
	/**
	 * Metodo que registra un usuario de tipo Cliente, en el proceso crea su carrito inicialmente vacio
	 */	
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
	
	public Usuario iniciarSesion(String password, String email){
		Usuario usuario = buscarUsuarioPorEmail(email);
		if(usuario==null) {
			throw new IllegalArgumentException("Usuario no registrado");
		}
		if(usuario.validarCredenciales(password, email)) {
			throw new IllegalArgumentException("La contraseña es incorrecta o no coincide");
		}
		return usuario;
	}
	
	private Usuario buscarUsuarioPorEmail(String email) {
		for(Usuario u : usuarios) {
			if(u.getEmail().equalsIgnoreCase(email)) {
				return u;
			}
		}
		return null;
	}
	/**
	 * metodos validatorios para comprobar la validez del cliente al momento de crearse
	 * @return true en caso de ya existir un usuario con mismo dni o mismo email lo cual se consideraria como registro invalido
	 * @return false en caso de que no encuentre previamente registrado un cliente con el mismo dni o mail, registro valido
	 */
	private boolean existeDni(String dni) {
		for(Usuario u : usuarios) {
			if(u.getDni().equalsIgnoreCase(dni)) {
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
