package MartinBonari.Proyecto.Final.POO.manager;

import java.util.ArrayList;
import java.util.List;

import MartinBonari.Proyecto.Final.POO.enumerado.NivelAdministrador;
import MartinBonari.Proyecto.Final.POO.modelo.Administrador;
import MartinBonari.Proyecto.Final.POO.modelo.Carrito;
import MartinBonari.Proyecto.Final.POO.modelo.Cliente;
import MartinBonari.Proyecto.Final.POO.modelo.Usuario;

public class ManagerLoginEcommerce {
	private List<Usuario> usuarios;
	private Usuario usuarioAutenticado;
	
	public ManagerLoginEcommerce() {
		this.usuarios = new ArrayList<>();
	}
	
	public void inicializarAdminSuperior(String dni, String nombre, String email, String password) {
		for(Usuario u:usuarios) {
			if(u instanceof Administrador administrador && administrador.esSuperior()) {
				throw new IllegalArgumentException("Ya existe administrador superior del sistema");
			}
		}
		validarDatosUsuario(dni, nombre, email, password);
		Administrador administrador = new Administrador(dni, nombre, email, password, NivelAdministrador.SUPERIOR, null);
		usuarios.add(administrador);
	}
		
	public void registrarCliente(String dni, String nombre, String email, String password) {
		validarDatosUsuario(dni, nombre, email, password);
		Cliente cliente = new Cliente(dni, nombre, email, password);
		Carrito carrito = new Carrito(cliente);
		cliente.setCarrito(carrito);
		usuarios.add(cliente);
	}
	
	public void registrarAdministrador(String dni, String nombre, String email, String password, NivelAdministrador nivel, Administrador superior) {
		validarPermisos();
		validarDatosUsuario(dni,nombre,email,password);
		validarDatosUsuarioAdministrador(nivel, superior);
		Administrador administrador = new Administrador(dni, nombre, email, password, nivel, superior);
		usuarios.add(administrador);
	}
	
	public Usuario iniciarSesion(String email, String password){
		cerrarSesion();
		Usuario usuario = buscarUsuarioPorEmail(email);
		if(usuario==null) {
			throw new IllegalArgumentException("Usuario no registrado");
		}
		if(!(usuario.validarCredenciales(password, email))) {
			throw new IllegalArgumentException("Las credenciales son incorrectas");
		}
		this.usuarioAutenticado = usuario;
		return usuario;
	}
	
	public void cerrarSesion() {
		this.usuarioAutenticado = null;
	}
	
	public Usuario getUsuarioAutenticado() {
	    return usuarioAutenticado;
	}
	
	private Usuario buscarUsuarioPorEmail(String email) {
		for(Usuario u : usuarios) {
			if(u.getEmail().equalsIgnoreCase(email)) {
				return u;
			}
		}
		return null;
	}
	
	private void validarDatosUsuario(String dni, String nombre, String email, String password) {
	    if (dni == null || dni.isBlank()|| nombre == null || nombre.isBlank()|| email == null || email.isBlank()) {
	        throw new IllegalArgumentException("Los datos del usuario no pueden estar vacíos");
	    }
	    if (existeEmail(email)) {
	        throw new IllegalArgumentException("El email ya está registrado");
	    }
	    if (existeDni(dni)) {
	        throw new IllegalArgumentException("El DNI ya está registrado");
	    }
	    validarPassword(password);
	}
	
	private void validarPassword(String password) {
		if(password==null || password.isBlank()) {
			throw new IllegalArgumentException("La contraseña no puede estar vacia o nula");	
		}
		if(password.length()<10) {
			throw new IllegalArgumentException("La contraseña debe tener almenos diez caracteres");
		}
		if (!password.matches(".*[a-zA-Z].*") || !password.matches(".*\\d.*")) {
	        throw new IllegalArgumentException("La contraseña debe contener letras y números");
	    }
	}
	
	private void validarDatosUsuarioAdministrador(NivelAdministrador nivel, Administrador superior) {
	    if (nivel == null) {
	        throw new IllegalArgumentException("El nivel es nulo");
	    }
	    if (nivel == NivelAdministrador.SUPERIOR) {
	        if (superior != null) {
	            throw new IllegalArgumentException("El administrador superior no puede tener superiores");
	        }
	        return;
	    }
	    if (superior == null) {
	        throw new IllegalArgumentException("El administrador común debe tener un superior");
	    }
	    if (superior.getNivel() != NivelAdministrador.SUPERIOR) {
	        throw new IllegalArgumentException("El superior debe ser un administrador SUPERIOR");
	    }
	    if (!existeAdministradorSuperior(superior)) {
	        throw new IllegalArgumentException("El administrador superior no está registrado");
	    }
	}
	
	private void validarPermisos() {
	    if (!(getUsuarioAutenticado() instanceof Administrador administrador)) {
	        throw new IllegalArgumentException("Se necesita permisos de usuario administrador");
	    }

	    if (!administrador.esSuperior()) {
	        throw new IllegalArgumentException("Se necesita permisos de administrador superior");
	    }
	}
	
	private boolean existeAdministradorSuperior(Administrador superior) {
		for(Usuario u:usuarios) {
			if(u instanceof Administrador) {
				Administrador administrador = (Administrador) u;
				if(administrador.getNivel()==NivelAdministrador.SUPERIOR && administrador==superior) {
					return true;	
				}
			}
		}
		return false;
	}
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