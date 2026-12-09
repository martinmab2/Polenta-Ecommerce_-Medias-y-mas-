
package MartinBonari.Proyecto.Final.POO.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import MartinBonari.Proyecto.Final.POO.manager.ManagerCarrito;
import MartinBonari.Proyecto.Final.POO.manager.ManagerProducto;
import MartinBonari.Proyecto.Final.POO.modelo.Carrito;
import MartinBonari.Proyecto.Final.POO.modelo.Cliente;
import MartinBonari.Proyecto.Final.POO.modelo.Compra;
import MartinBonari.Proyecto.Final.POO.modelo.Producto;
import MartinBonari.Proyecto.Final.POO.repository.ClienteRepository;

@RestController
@RequestMapping("/api/carritos")
public class CarritoController {

    private final ManagerCarrito managerCarrito;
    private final ManagerProducto managerProducto;
    private final ClienteRepository clienteRepository;

    public CarritoController(
            ManagerCarrito managerCarrito,
            ManagerProducto managerProducto,
            ClienteRepository clienteRepository) {

        this.managerCarrito = managerCarrito;
        this.managerProducto = managerProducto;
        this.clienteRepository = clienteRepository;
    }

    @GetMapping("/{clienteId}")
    public Carrito consultarCarrito(@PathVariable Long clienteId) {
        return managerCarrito.consultarCarrito(clienteId);
    }

    @PostMapping("/{clienteId}/items")
    public ResponseEntity<String> agregarProducto(
            @PathVariable Long clienteId,
            @RequestBody java.util.Map<String, Object> datos) {

        Cliente cliente = obtenerCliente(clienteId);

        String codigo = (String) datos.get("codigoProducto");
        int cantidad = ((Number) datos.get("cantidad")).intValue();

        Producto producto =
                managerProducto.obtenerProductoRegistradoPorCodigo(codigo);

        managerCarrito.agregarProducto(cliente, producto, cantidad);

        return ResponseEntity.ok("Producto agregado al carrito");
    }

    @PutMapping("/{clienteId}/items/{codigoProducto}")
    public ResponseEntity<String> modificarCantidad(
            @PathVariable Long clienteId,
            @PathVariable String codigoProducto,
            @RequestBody java.util.Map<String, Integer> datos) {

        Cliente cliente = obtenerCliente(clienteId);

        Producto producto =
                managerProducto.obtenerProductoRegistradoPorCodigo(codigoProducto);

        managerCarrito.modificarCantidad(
                cliente,
                producto,
                datos.get("cantidad")
        );

        return ResponseEntity.ok("Cantidad modificada correctamente");
    }

    @DeleteMapping("/{clienteId}/items/{codigoProducto}")
    public ResponseEntity<String> eliminarProducto(
            @PathVariable Long clienteId,
            @PathVariable String codigoProducto) {

        Cliente cliente = obtenerCliente(clienteId);

        Producto producto =
                managerProducto.obtenerProductoRegistradoPorCodigo(codigoProducto);

        managerCarrito.eliminarProducto(cliente, producto);

        return ResponseEntity.ok("Producto eliminado del carrito");
    }

    @PostMapping("/{clienteId}/compras")
    public Compra finalizarCompra(@PathVariable Long clienteId) {

        Cliente cliente = obtenerCliente(clienteId);

        return managerCarrito.finalizarCompra(cliente);
    }

    @GetMapping("/{clienteId}/compras")
    public List<Compra> consultarCompras(
            @PathVariable Long clienteId) {

        Cliente cliente = obtenerCliente(clienteId);

        return managerCarrito.consultarComprasCliente(cliente);
    }

    private Cliente obtenerCliente(Long clienteId) {
        return clienteRepository.findById(clienteId)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "No existe un cliente con ese identificador"
                        )
                );
    }
}
