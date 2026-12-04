package MartinBonari.Proyecto.Final.POO.modelo;

import MartinBonari.Proyecto.Final.POO.enumerado.NivelAdministrador;

public class Administrador extends Usuario {

	private Administrador administradorSuperior;
	private NivelAdministrador nivel; 
	
	
	public Administrador getSuperior() {
		return administradorSuperior;
	}

	public void setSuperior(Administrador administradorSuperior) {
		this.administradorSuperior = administradorSuperior;
	}

	public NivelAdministrador getNivel() {
		return nivel;
	}

	public void setNivel(NivelAdministrador nivel) {
		this.nivel = nivel;
	}


	public Administrador(String dni, String nombre, String email, String password, NivelAdministrador nivel, Administrador administradorSuperior) {
		super(dni, nombre, email, password);
		this.nivel = nivel;
		this.administradorSuperior = administradorSuperior;
	}
	
	public boolean esSuperior() {
		return this.nivel==NivelAdministrador.SUPERIOR;
	}

}
