
package MartinBonari.Proyecto.Final.POO.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import MartinBonari.Proyecto.Final.POO.manager.ManagerProducto;
import MartinBonari.Proyecto.Final.POO.modelo.Categoria;
import MartinBonari.Proyecto.Final.POO.modelo.Producto;

@RestController
@RequestMapping("/api")
public class ProductoController {

    private final ManagerProducto managerProducto;

    public ProductoController(ManagerProducto managerProducto) {
        this.managerProducto = managerProducto;
    }

    @GetMapping("/productos")
    public List<Producto> listarProductos() {
        return managerProducto.listarProductos();
    }

    @GetMapping("/categorias")
    public List<Categoria> listarCategorias() {
        return managerProducto.listarCategorias();
    }
}

