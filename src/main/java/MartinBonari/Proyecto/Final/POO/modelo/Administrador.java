package MartinBonari.Proyecto.Final.POO.modelo;

import MartinBonari.Proyecto.Final.POO.enumerado.NivelAdministrador;

public class Administrador extends Usuario {

	private Administrador superior;
	private NivelAdministrador nivel; 
	
	
	public Administrador getSuperior() {
		return superior;
	}

	public void setSuperior(Administrador superior) {
		this.superior = superior;
	}

	public NivelAdministrador getNivel() {
		return nivel;
	}

	public void setNivel(NivelAdministrador nivel) {
		this.nivel = nivel;
	}


	public Administrador(String dni, String nombre, String email, String password, NivelAdministrador nivel, Administrador superior) {
		super(dni, nombre, email, password);
		this.nivel = nivel;
		this.superior = superior;
	}

}
