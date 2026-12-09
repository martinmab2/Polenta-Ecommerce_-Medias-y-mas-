
package MartinBonari.Proyecto.Final.POO.manager;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import MartinBonari.Proyecto.Final.POO.excepcion.*;
import MartinBonari.Proyecto.Final.POO.modelo.Categoria;
import MartinBonari.Proyecto.Final.POO.modelo.Producto;
import MartinBonari.Proyecto.Final.POO.repository.CategoriaRepository;
import MartinBonari.Proyecto.Final.POO.repository.ProductoRepository;

@Service
public class ManagerProducto {

    private final ProductoRepository productoRepository;
    private final CategoriaRepository categoriaRepository;
    public ManagerProducto(ProductoRepository productoRepository,CategoriaRepository categoriaRepository) {
        this.productoRepository = productoRepository;
        this.categoriaRepository = categoriaRepository;
    }

    @Transactional
    public void registrarCategoria(Categoria categoria) {
        if (categoria == null) {
            throw new DatosInvalidosException("La categoria es nula");
        }
        categoria.validarCategoria();
        if (categoriaRepository.existsByCodigoIgnoreCase(categoria.getCodigo())) {
            throw new RecursoDuplicadoException("La categoria ya fue cargada");
        }
        categoriaRepository.save(categoria);
    }

    @Transactional
    public void registrarProducto(Producto producto) {
        validarProducto(producto);
        if (productoRepository.existsByCodigoIgnoreCase(producto.getCodigo())) {
            throw new RecursoDuplicadoException("El producto ya fue cargado");
        }
        Categoria categoriaRegistrada=validarCategoriaRegistrada(producto.getCategoria());
        producto.asignarCategoria(categoriaRegistrada);
        categoriaRegistrada.agregarProducto(producto);
        productoRepository.save(producto);
    }

    @Transactional
    public void modificarProducto(Producto productoActualizado) {
        if (productoActualizado == null) {
            throw new DatosInvalidosException("El producto es nulo");
        }
        Producto producto = buscarProductoPorCodigo(productoActualizado.getCodigo());
        if (producto == null) {
            throw new RecursoNoEncontradoException("Producto no encontrado");
        }
        Categoria nuevaCategoria=validarCategoriaRegistrada(productoActualizado.getCategoria());
        Categoria categoriaAnterior = producto.getCategoria();
        producto.actualizarDatos(productoActualizado, nuevaCategoria);
        if (nuevaCategoria != categoriaAnterior) {
            categoriaAnterior.quitarProducto(producto);
            nuevaCategoria.agregarProducto(producto);
        }
    }

    @Transactional
    public void modificarCategoria(Categoria categoria) {
        if (categoria == null) {
            throw new DatosInvalidosException("La categoria es nula");
        }
        if (categoria.getNombre() == null || categoria.getNombre().isBlank()) {
            throw new DatosInvalidosException("El nombre no puede estar vacio");
        }
        Categoria categoriaEncontrada = buscarCategoria(categoria);
        if (categoriaEncontrada == null) {
            throw new RecursoNoEncontradoException("La categoria que intentas modificar no existe");
        }
        categoriaEncontrada.setNombre(categoria.getNombre());
    }

    @Transactional
    public void eliminarProducto(Producto producto) {
        if (producto == null) {
            throw new DatosInvalidosException("El producto es nulo");
        }
        Producto productoRegistrado=buscarProductoPorCodigo(producto.getCodigo());
        if (productoRegistrado == null) {
            throw new RecursoNoEncontradoException("El producto no existe en el catalogo");
        }
        Categoria categoria = productoRegistrado.getCategoria();
        categoria.quitarProducto(productoRegistrado);
        productoRepository.delete(productoRegistrado);
    }

    @Transactional
    public void eliminarCategoria(Categoria categoria) {
        if (categoria == null) {
            throw new DatosInvalidosException("La categoria es nula");
        }
        Categoria categoriaRegistrada = buscarCategoria(categoria);
        if (categoriaRegistrada == null) {
            throw new RecursoNoEncontradoException("La categoria no existe dentro del sistema");
        }
        if (!categoriaRegistrada.getProductos().isEmpty()) {
            throw new DatosInvalidosException("No es posible eliminar categorias con productos adheridos");
        }
        categoriaRepository.delete(categoriaRegistrada);
    }

    private Categoria buscarCategoria(Categoria categoria) {
        if (categoria == null || categoria.getCodigo() == null) {
            return null;
        }
        return categoriaRepository.findByCodigoIgnoreCase(categoria.getCodigo()).orElse(null);
    }

    private Producto buscarProductoPorCodigo(String codigo) {
        if (codigo == null) {
            return null;
        }
        return productoRepository.findByCodigoIgnoreCase(codigo).orElse(null);
    }

    private void validarProducto(Producto producto) {
        if (producto == null) {
            throw new DatosInvalidosException("El producto es nulo");
        }
        producto.validarDatos();
    }

    private Categoria validarCategoriaRegistrada(Categoria categoria) {
        if (categoria == null) {
            throw new DatosInvalidosException("La categoria es nula");
        }
        Categoria categoriaRegistrada = buscarCategoria(categoria);
        if (categoriaRegistrada == null) {
            throw new RecursoNoEncontradoException("La categoria no esta registrada");
        }
        return categoriaRegistrada;
    }

    @Transactional(readOnly = true)
    public Producto obtenerProductoRegistrado(Producto producto) {
        if (producto == null) {
            throw new DatosInvalidosException("El producto es nulo");
        }
        Producto productoRegistrado=buscarProductoPorCodigo(producto.getCodigo());
        if (productoRegistrado == null) {
            throw new RecursoNoEncontradoException("El producto no está registrado");
        }
        return productoRegistrado;
    }
    
    @Transactional(readOnly = true)
    public List<Producto> listarProductos() {
        return productoRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<Categoria> listarCategorias() {
        return categoriaRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Producto obtenerProductoRegistradoPorCodigo(String codigo) {
        if (codigo == null || codigo.isBlank()) {
            throw new DatosInvalidosException("El código es nulo o está vacío");
        }

        return productoRepository.findByCodigoIgnoreCase(codigo)
                .orElseThrow(() ->
                    new RecursoNoEncontradoException("Producto no encontrado"));
    }
}