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
	
	public List<Producto> getProductos() {
		return productos;
	}

	/**
	 * @param nombre
	 * @param codigo
	 */
	public Categoria(String nombre, String codigo) {
		this.nombre = nombre;
		this.codigo = codigo;
	}
	
	public void validarCategoria() {
		if(this.nombre==null || this.nombre.isBlank()) {
			throw new IllegalArgumentException("el nombre esta vacio");
		}
		if(this.codigo==null || this.codigo.isBlank()) {
			throw new IllegalArgumentException("el codigo esta vacio");
		}
	}
	
	public void agregarProducto(Producto producto) {
		productos.add(producto);
	}
	public void quitarProducto(Producto producto) {
		productos.remove(producto);
	}
}