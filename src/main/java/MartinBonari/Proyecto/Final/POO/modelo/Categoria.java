package MartinBonari.Proyecto.Final.POO.modelo;

import java.util.ArrayList;
import java.util.List;

public class Categoria {
	private Long id;
	private String nombre;
	private String codigo;
	private List<Producto> productos = new ArrayList<>();
	
	public Long getId() {
		return id;
	}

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
	 * @param codigo
	 */
	public Categoria(String nombre, String codigo) {
		this.nombre = nombre;
		this.codigo = codigo;
	}
}
