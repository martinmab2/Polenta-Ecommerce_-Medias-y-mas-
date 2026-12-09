
package MartinBonari.Proyecto.Final.POO.modelo;

import MartinBonari.Proyecto.Final.POO.excepcion.DatosInvalidosException;

import jakarta.persistence.*;

@Entity
@Table(name = "productos")
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private int stock;
    @Column(nullable = false, unique = true)
    private String codigo;
    @Column(nullable = false)
    private String nombre;
    private String detalle;
    private double precio;
    @ManyToOne
    @JoinColumn(name = "categoria_id", nullable = false)
    private Categoria categoria;
    protected Producto() {
    }
    public Producto(int stock, String codigo, String nombre,
                    String detalle, double precio, Categoria categoria) {
        this.stock = stock;
        this.codigo = codigo;
        this.nombre = nombre;
        this.detalle = detalle;
        this.precio = precio;
        this.categoria = categoria;
    }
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
    public void asignarCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    public void actualizarDatos(Producto productoActualizado, Categoria categoria) {
        if (productoActualizado == null) {
            throw new DatosInvalidosException("el producto es nulo");
        }
        if (getClass() != productoActualizado.getClass()) {
            throw new DatosInvalidosException("no se puede modificar la clase");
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
        if (codigo == null || codigo.isBlank()) {
            throw new DatosInvalidosException("el codigo esta vacio o nulo");
        }
        if (nombre == null || nombre.isBlank()) {
            throw new DatosInvalidosException("el nombre no puede estar vacio");
        }
        if (categoria == null) {
            throw new DatosInvalidosException("la categoria no existe");
        }
        if (stock < 0) {
            throw new DatosInvalidosException("el stock no puede ser negativo");
        }
        if (precio <= 0) {
            throw new DatosInvalidosException("el precio debe ser mayor a cero");
        }
        validarDatosEspecificos();
    }
    protected abstract void validarDatosEspecificos();
    protected abstract void actualizarDatosEspecificos(Producto productoActualizado);
}
