package MartinBonari.Proyecto.Final.POO.manager;

import java.util.ArrayList;
import java.util.List;

import MartinBonari.Proyecto.Final.POO.enumerado.NivelAdministrador;
import MartinBonari.Proyecto.Final.POO.modelo.Administrador;
import MartinBonari.Proyecto.Final.POO.modelo.Carrito;
import MartinBonari.Proyecto.Final.POO.modelo.Cliente;
import MartinBonari.Proyecto.Final.POO.modelo.Usuario;

public class ManagerEcommerce {
	private List<Usuario> usuarios;
	private Usuario usuarioAutenticado;
	
	public ManagerEcommerce() {
		this.usuarios = new ArrayList<>();
	}
	
	//LOGIN
	
	//REGISTRO DE USUARIOS
	
	public void inicializarAdministradorSuperior(String dni, String nombre, String email, String password) {
		for(Usuario u:usuarios) {
			if(u instanceof Administrador administrador && administrador.esSuperior()) {
				throw new IllegalArgumentException("Ya existe administrador superior del sistema");
			}
		}
		validarDatosUsuario(dni, nombre, email, password);
		Administrador administrador = new Administrador(dni, nombre, email, password, NivelAdministrador.SUPERIOR, null);
		usuarios.add(administrador);
	}
	
	/**
	 * Metodo que registra un usuario de tipo Cliente, en el proceso crea su carrito inicialmente vacio
	 */	
	public void registrarCliente(String dni, String nombre, String email, String password) {
		validarDatosUsuario(dni, email, password, nombre);
		Cliente cliente = new Cliente(dni, nombre, email, password);
		Carrito carrito = new Carrito(cliente);
		cliente.setCarrito(carrito);
		usuarios.add(cliente);
	}
	
	/**
	 * Metodo que registra un tipo de usuario Administrador
	 */
	
	public void registrarAdministrador(String dni, String nombre, String email, String password, NivelAdministrador nivel, Administrador superior) {
		validarPermisos();
		validarDatosUsuario(dni,nombre,email,password);
		validarDatosUsuarioAdministrador(nivel, superior);
		Administrador administrador = new Administrador(dni, nombre, email, password, nivel, superior);
		usuarios.add(administrador);
	}
	
	//INICIO DE SESION
	
	/**
	 * metodo de inicio de sesion que busca al usuario haciendo coincidir sus credenciales con un usuario previamente registrado
	 * @param password
	 * @param email
	 * @return
	 */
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
	
	//OPERACIONES AUXILIARES DEL LOGIN
	
	/**
	 * Metodo que cierra la sesion, asignando a usuarioAutenticado el valor null
	 */
	public void cerrarSesion() {
		this.usuarioAutenticado = null;
	}
	
	/**
	 * metodo para obtener o buscar usuarios con sesion iniciada o activa, returnara lo encontrado dentro de la variable usuarioautenticado
	 * @return
	 */
	
	public Usuario getUsuarioAutenticado() {
	    return usuarioAutenticado;
	}
	
	//VALIDACIONES DEL LOGIN
	
	/**
	 * metodo validatorio que utiliza el inicio de sesion para buscar un usuario que coincida con el email recibido para dar pie al inicio de sesion
	 * @param email
	 * @return
	 */
	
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
}