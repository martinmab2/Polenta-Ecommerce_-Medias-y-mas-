package MartinBonari.Proyecto.Final.POO.modelo;

public class MediaLarga extends Producto {
	private String rangoTalle;

	
	public String getRangoTalle() {
		return rangoTalle;
	}
	public void setRangoTalle(String rangoTalle) {
		this.rangoTalle = rangoTalle;
	}

	
	/**
	 * @param nombre
	 * @param detalle
	 * @param precio
	 * @param categoria
	 */
	public MediaLarga(String nombre, String detalle, double precio, Categoria categoria, String rangoTalle) {
		super(nombre, detalle, precio, categoria);
		this.rangoTalle = rangoTalle;
	}
	
	
}
