package MartinBonari.Proyecto.Final.POO.modelo;

import java.time.LocalDate;

public class MediaSoquete extends Producto {
	public int talleExacto;

	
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
	public MediaSoquete(String nombre, String detalle, double precio, Categoria categoria, int talleExacto) {
		super(nombre, detalle, precio, categoria);
		this.talleExacto = talleExacto;
	}
	
	
	@Override
	public double calcularDescuento(int cantidad, LocalDate fecha) {
		if(cantidad>=2) {
			return 0.05;
		}else {
			return 0.0;
		}
	}
}