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
	public MediaLarga(int stock, String codigo, String nombre, String detalle, double precio, Categoria categoria, String rangoTalle) {
		super(stock, codigo, nombre, detalle, precio, categoria);
		this.rangoTalle = rangoTalle;
	}
	
	
}
