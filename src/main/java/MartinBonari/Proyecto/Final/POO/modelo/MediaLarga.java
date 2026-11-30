package MartinBonari.Proyecto.Final.POO.modelo;

import java.time.LocalDate;

public class MediaLarga extends Producto {
	public String rangoTalle;

	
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
	
	
	@Override
	public double calcularDescuento(int cantidad, LocalDate fecha) {
		double descuento;
		if(cantidad>=3) {
			descuento=0.05;
		}else {
			descuento=0.0;
		}
		
		
		return descuento;
	}
}
