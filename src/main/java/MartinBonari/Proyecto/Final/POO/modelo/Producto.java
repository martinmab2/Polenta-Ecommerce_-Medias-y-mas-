package MartinBonari.Proyecto.Final.POO.modelo;
import java.time.LocalDate;

public abstract class Producto {
	private Integer id;
	private int stock;
	private String codigo;
	private String nombre;
	private String detalle;
	private double precio;
	private Categoria categoria;
	
	public Integer getId() {
		return id;
	}

	public String getCodigo() {
		return codigo;
	}

	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	
	public int Stock() {
		return stock;
	}
	public void setStock(int stock) {
		this.stock = stock;
	}

	public String getDetalle() {
		return detalle;
	}
	public void setDetalle(String detalle) {
		this.detalle = detalle;
	}

	public double getPrecio() {
		return precio;
	}
	public void setPrecio(double precio) {
		this.precio = precio;
	}

	public Categoria getCategoria() {
		return categoria;
	}
	public void setCategoria(Categoria categoria) {
		this.categoria = categoria;
	}

	/**
	 * @param nombre
	 * @param detalle
	 * @param precio
	 * @param categoria
	 */
	public Producto(String nombre, String detalle, double precio, Categoria categoria) {
		this.nombre = nombre;
		this.detalle = detalle;
		this.precio = precio;
		this.categoria = categoria;
	}
	
	
	public abstract double calcularDescuento(int cantidad, LocalDate fecha);
}
