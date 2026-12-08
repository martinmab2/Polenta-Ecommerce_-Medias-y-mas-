package MartinBonari.Proyecto.Final.POO.manager;

import java.util.ArrayList;
import java.util.List;

import MartinBonari.Proyecto.Final.POO.modelo.Categoria;
import MartinBonari.Proyecto.Final.POO.modelo.Producto;

public class ManagerProducto {
	private List<Producto> productos;
	private List<Categoria> categorias;
	
	public ManagerProducto() {
		productos = new ArrayList<>();
		categorias = new ArrayList<>();
	}
	
	public void registrarCategoria(Categoria categoria) {
		if(categoria==null) {
			throw new IllegalArgumentException("la categoria es nula");
		}
		categoria.validarCategoria();
		if(existeCategoria(categoria)) {
			throw new IllegalArgumentException("la categoria ya fue cargada");
		}
		categorias.add(categoria);
	}
	
	public void registrarProducto(Producto producto) {
	    validarProducto(producto);
	    if(existeProducto(producto)) {
	        throw new IllegalArgumentException("el producto ya fue cargado");
		}
	    Categoria categoriaRegistrada = validarCategoriaRegistrada(producto.getCategoria());
	    producto.asignarCategoria(categoriaRegistrada);
	    categoriaRegistrada.agregarProducto(producto);
		productos.add(producto);
	}
	
	public void modificarProducto(Producto productoActualizado) {
	    if(productoActualizado==null) throw new IllegalArgumentException("el producto es nulo");
	    Producto producto = buscarProductoPorCodigo(productoActualizado.getCodigo());
	    if(producto==null) throw new IllegalArgumentException("producto no encontrado");
	    Categoria nuevaCategoria = validarCategoriaRegistrada(productoActualizado.getCategoria());
	    Categoria categoriaAnterior = producto.getCategoria();
	    producto.actualizarDatos(productoActualizado, nuevaCategoria);
	    if(nuevaCategoria!=categoriaAnterior) {
	        nuevaCategoria.agregarProducto(producto);
	        categoriaAnterior.quitarProducto(producto);
	    }
	}
	
	public void modificarCategoria(Categoria categoria) {
		if(categoria==null) {
			throw new IllegalArgumentException("La categoria es nula");
		}
		if(categoria.getNombre()==null || categoria.getNombre().isBlank()) {
			throw new IllegalArgumentException("el nombre no puede estar vacio");
		}
		Categoria categoriaEncontrada = buscarCategoria(categoria);
		if(categoriaEncontrada==null) {
			throw new IllegalArgumentException("la categoria que intentas modificar no existe");
		}
		categoriaEncontrada.setNombre(categoria.getNombre());
	}
	
	public void eliminarProducto(Producto producto) {
		if(producto==null) {
			throw new IllegalArgumentException("El producto es nulo");
		}
		Producto productoRegistrado = buscarProductoPorCodigo(producto.getCodigo());
		if(productoRegistrado==null) {
			throw new IllegalArgumentException("el producto no existe en el catalogo");
		}
		Categoria categoria = productoRegistrado.getCategoria();
		categoria.quitarProducto(productoRegistrado);
		productos.remove(productoRegistrado);
	}
	
	public void eliminarCategoria(Categoria categoria) {
		if(categoria==null) {
			throw new IllegalArgumentException("La categoria es nula");
		}
		Categoria categoriaRegistrada = buscarCategoria(categoria);
		if(categoriaRegistrada==null) {
			throw new IllegalArgumentException("La categoria no existe dentro del sistema");
		}
		if(!categoriaRegistrada.getProductos().isEmpty()) {
			throw new IllegalArgumentException("no es posible eliminar categorias con productos adheridos");
		}
		categorias.remove(categoriaRegistrada);
	}
	
	private boolean existeCategoria(Categoria categoria) {
		return buscarCategoria(categoria)!=null;
	}
	private boolean existeProducto(Producto producto) {
		return buscarProductoPorCodigo(producto.getCodigo())!=null;
	}
	
	private Categoria buscarCategoria(Categoria categoria) {
		for(Categoria c:categorias) {
			if(c.getCodigo().equalsIgnoreCase(categoria.getCodigo())) {
				return c;
			}
		}
		return null;
	}
	
	private Producto buscarProductoPorCodigo(String codigo) {
		for(Producto p:productos) {
			if(p.getCodigo().equalsIgnoreCase(codigo)) {
				return p;
			}
		}
		return null;
	}
	
	private void validarProducto(Producto producto) {
	    if(producto==null) {
	        throw new IllegalArgumentException("el producto es nulo");
	    }

	    producto.validarDatos();
	}
	
	private Categoria validarCategoriaRegistrada(Categoria categoria) {
	    if(categoria==null) {
	        throw new IllegalArgumentException("la categoria es nula");
	    }

	    Categoria categoriaRegistrada = buscarCategoria(categoria);

	    if(categoriaRegistrada==null) {
	        throw new IllegalArgumentException("la categoria no esta registrada");
	    }

	    return categoriaRegistrada;
	}
}