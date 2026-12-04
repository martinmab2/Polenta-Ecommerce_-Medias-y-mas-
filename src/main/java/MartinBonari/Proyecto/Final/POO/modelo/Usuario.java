package MartinBonari.Proyecto.Final.POO.modelo;

public abstract class Usuario {
	private Long id;
	private String dni;
	private String nombre;
	private String email;
	private String password;
	
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	
	public Long getId() {
		return id;
	}
	public String getDni() {
		return dni;
	}
	/**
	 * @param dni
	 * @param nombre
	 * @param email
	 * @param password
	 */
	public Usuario(String dni, String nombre, String email, String password) {
		this.dni = dni;
		this.nombre = nombre;
		this.email = email;
		this.password = password;
	}
	
	public boolean validarCredenciales(String password, String email){
		return this.email.equals(email) && this.password.equals(password);
	}
	
	public void actualizarPassword(String nuevoPassword) {
		this.password = nuevoPassword;
	}
	
}