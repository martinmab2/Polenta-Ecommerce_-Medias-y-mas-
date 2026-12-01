package MartinBonari.Proyecto.Final.POO.modelo;

public class MediaSoquete extends Producto {
	private int talleExacto;

	
	public int getTalleExacto() {
		return talleExacto;
	}
	public void setTalleExacto(int talleExacto) {
		this.talleExacto = talleExacto;
	}


	/**
	 * @param nombre
	 * @param detalle
	 * @param precio
	 * @param categoria
	 */
	public MediaSoquete(int stock, String codigo, String nombre, String detalle, double precio, Categoria categoria, int talleExacto) {
		super(stock, codigo, nombre, detalle, precio, categoria);
		this.talleExacto = talleExacto;
	}
	
}