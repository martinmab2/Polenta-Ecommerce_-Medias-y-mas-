package MartinBonari.Proyecto.Final.POO.modelo;

import java.util.List;

public class Categoria {
	private String nombre;
	private String codigo;
	private List<Producto> productos;

	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	
	public String getCodigo() {
		return codigo;
	}
	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}
	
	public List<Producto> getProductos() {
		return productos;
	}
	public void setProductos(List<Producto> productos) {
		this.productos = productos;
	}

	/**
	 * @param nombre
	 * @param productos
	 */
	public Categoria(String nombre, List<Producto> productos, String codigo) {
		this.nombre = nombre;
		this.productos = productos;
		this.codigo = codigo;
	}
}
