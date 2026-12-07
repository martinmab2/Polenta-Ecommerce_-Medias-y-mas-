package MartinBonari.Proyecto.Final.POO.modelo;

public abstract class Producto {
	private Long id;
	private int stock;
	private String codigo;
	private String nombre;
	private String detalle;
	private double precio;
	private Categoria categoria;
	
	public Long getId() {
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
	
	public int getStock() {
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

	/**
	 * @param nombre
	 * @param detalle
	 * @param precio
	 * @param categoria
	 */
	public Producto(int stock, String codigo, String nombre, String detalle, double precio, Categoria categoria) {
		this.stock = stock;
		this.codigo = codigo;
		this.nombre = nombre;
		this.detalle = detalle;
		this.precio = precio;
		this.categoria = categoria;
	}
	
	public void asignarCategoria(Categoria categoria) {
		this.categoria=categoria;
	}
	
	public void actualizarDatos(Producto productoActualizado, Categoria categoria) {
	    if(productoActualizado==null) {
	    	throw new IllegalArgumentException("el producto es nulo");
	    }
	    if(getClass()!=productoActualizado.getClass()) {
	    	throw new IllegalArgumentException("no se puede modificar la clase");
	    }
	    productoActualizado.validarDatos();
	    this.stock = productoActualizado.stock;
	    this.nombre = productoActualizado.nombre;
	    this.detalle = productoActualizado.detalle;
	    this.precio = productoActualizado.precio;
	    this.categoria = categoria;
	    actualizarDatosEspecificos(productoActualizado);
	}
	
	public void validarDatos() {
		if(codigo==null || codigo.isBlank()) {
			throw new IllegalArgumentException("el codigo esta vacio o nulo");
		}
		if(nombre==null || nombre.isBlank()) {
			throw new IllegalArgumentException("el nombre no puede estar vacio");
		}
		if(categoria==null) {
			throw new IllegalArgumentException("la categoria no existe");
		}
		if(stock<0) {
			throw new IllegalArgumentException("el stock no puede ser negativo");
		}
		if(precio<=0) {
			throw new IllegalArgumentException("el precio no puede ser negativo");
		}
		validarDatosEspecificos();
	}
	
	protected abstract void validarDatosEspecificos();
	protected abstract void actualizarDatosEspecificos(Producto productoActualizado);
}