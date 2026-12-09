package MartinBonari.Proyecto.Final.POO.manager;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import MartinBonari.Proyecto.Final.POO.excepcion.*;
import MartinBonari.Proyecto.Final.POO.modelo.*;
import MartinBonari.Proyecto.Final.POO.repository.ClienteRepository;
import MartinBonari.Proyecto.Final.POO.repository.CompraRepository;
@Service
public class ManagerCarrito {

    private final ManagerProducto managerProducto;
    private final ManagerPromociones managerPromociones;
    private final ManagerCashback managerCashback;
    private final ClienteRepository clienteRepository;
    private final CompraRepository compraRepository;
    public ManagerCarrito(
            ManagerProducto managerProducto,
            ManagerPromociones managerPromociones,
            ManagerCashback managerCashback,
            ClienteRepository clienteRepository,
            CompraRepository compraRepository) {
        if (managerProducto == null|| managerPromociones == null|| managerCashback == null|| clienteRepository == null|| compraRepository == null) {
            throw new DatosInvalidosException("Las dependencias no pueden ser nulas");
        }
        this.managerProducto = managerProducto;
        this.managerPromociones = managerPromociones;
        this.managerCashback = managerCashback;
        this.clienteRepository = clienteRepository;
        this.compraRepository = compraRepository;
    }

    @Transactional
    public void agregarProducto(Cliente cliente, Producto producto, int cantidad) {
        Cliente clienteRegistrado = obtenerClienteRegistrado(cliente);
        if (cantidad < 1) {
            throw new DatosInvalidosException("La cantidad debe ser mayor a cero");
        }
        Producto productoRegistrado=managerProducto.obtenerProductoRegistrado(producto);
        ItemCarrito existente=clienteRegistrado.getCarrito().buscarItem(productoRegistrado);
        int cantidadTotal = cantidad;
        if (existente != null) {
            cantidadTotal += existente.getCantidad();
        }
        if (cantidadTotal > productoRegistrado.getStock()) {
            throw new StockInsuficienteException("Stock insuficiente");
        }
        ItemCarrito item=new ItemCarrito(productoRegistrado, cantidad);
        clienteRegistrado.getCarrito().agregarProducto(item);
    }

    @Transactional
    public void eliminarProducto(Cliente cliente, Producto producto) {
        Cliente clienteRegistrado=obtenerClienteRegistrado(cliente);
        Producto productoRegistrado=managerProducto.obtenerProductoRegistrado(producto);
        clienteRegistrado.getCarrito().eliminarProducto(productoRegistrado);
    }

    @Transactional
    public void modificarCantidad(Cliente cliente, Producto producto, int cantidad) {
        Cliente clienteRegistrado = obtenerClienteRegistrado(cliente);
        if (cantidad < 1) {
            throw new DatosInvalidosException("La cantidad debe ser mayor a cero");
        }
        Producto productoRegistrado=managerProducto.obtenerProductoRegistrado(producto);
        ItemCarrito item = clienteRegistrado.getCarrito().buscarItem(productoRegistrado);
        if (item == null) {
            throw new RecursoNoEncontradoException("El producto no está en el carrito");
        }
        if (cantidad > productoRegistrado.getStock()) {
            throw new StockInsuficienteException("Stock insuficiente");
        }
        clienteRegistrado.getCarrito().eliminarProducto(productoRegistrado);
        clienteRegistrado.getCarrito().agregarProducto(new ItemCarrito(productoRegistrado, cantidad));
    }

    @Transactional
    public Compra finalizarCompra(Cliente cliente) {
        Cliente clienteRegistrado=obtenerClienteRegistrado(cliente);
        List<ItemCarrito> items=clienteRegistrado.getCarrito().getItems();
        if (items.isEmpty()) {
            throw new CarritoVacioException("El carrito está vacío");
        }
        for (ItemCarrito item : items) {
            Producto producto = item.getProducto();
            if (item.getCantidad() > producto.getStock()) {
                throw new StockInsuficienteException("Stock insuficiente para el producto: "+ producto.getNombre());
            }
        }
        double subtotal=clienteRegistrado.getCarrito().calcularSubTotal();
        double descuento = managerPromociones.calcularDescuento(clienteRegistrado.getCarrito(), LocalDate.now());
        double totalConDescuento = subtotal - descuento;
        double cashback = managerCashback.calcularCashback(clienteRegistrado, totalConDescuento);
        List<DetalleCompra> detalles = new ArrayList<>();
        for (ItemCarrito item : items) {
            detalles.add(
                new DetalleCompra(item.getProducto(),item.getCantidad(),item.getProducto().getPrecio()));
        }
        Compra compra = new Compra(subtotal,totalConDescuento,cashback,detalles,clienteRegistrado);
        for (ItemCarrito item : items) {
            Producto producto = item.getProducto();
            producto.setStock(producto.getStock() - item.getCantidad());
        }
        registrarCompra(compra);
        clienteRegistrado.getCarrito().vaciarCarrito();
        return compra;
    }

    @Transactional
    public void registrarCompra(Compra compra) {
        if (compra == null) {
            throw new DatosInvalidosException("La compra no puede ser nula");
        }
        if (compra.getCliente() == null) {
            throw new DatosInvalidosException("La compra debe tener un cliente");
        }
        Cliente clienteRegistrado=obtenerClienteRegistrado(compra.getCliente());
        Compra compraGuardada = compraRepository.save(compra);
        clienteRegistrado.registrarCompra(compraGuardada);
    }
    @Transactional(readOnly = true)
    public List<Compra> consultarComprasGenerales() {
        return Collections.unmodifiableList(compraRepository.findAll());
    }

    @Transactional(readOnly = true)
    public List<Compra> consultarComprasCliente(Cliente cliente) {
        if (cliente == null || cliente.getId() == null) {
            throw new DatosInvalidosException("El cliente no está registrado");
        }
        List<Compra> compras=compraRepository.findByCliente_Id(cliente.getId());
        return Collections.unmodifiableList(compras);
    }

    @Transactional(readOnly = true)
    public double consultarSubtotal(Cliente cliente) {
        Cliente clienteRegistrado = obtenerClienteRegistrado(cliente);
        return clienteRegistrado.getCarrito().calcularSubTotal();
    }

    @Transactional
    public void vaciarCarrito(Cliente cliente) {
        Cliente clienteRegistrado = obtenerClienteRegistrado(cliente);
        clienteRegistrado.getCarrito().vaciarCarrito();
    }

    private Cliente obtenerClienteRegistrado(Cliente cliente) {
        if (cliente == null) {
            throw new DatosInvalidosException("El cliente es nulo");
        }
        if (cliente.getId() == null) {
            throw new RecursoNoEncontradoException("El cliente no está registrado");
        }
        return clienteRepository.findById(cliente.getId()).orElseThrow(() -> new RecursoNoEncontradoException("El cliente no está registrado"));
    }
    
    @Transactional(readOnly = true)
    public Carrito consultarCarrito(Long clienteId) {
        if (clienteId == null) {
            throw new DatosInvalidosException("El identificador del cliente es nulo");
        }

        Cliente cliente = clienteRepository.findById(clienteId)
                .orElseThrow(() ->
                    new RecursoNoEncontradoException("Cliente no encontrado"));

        return cliente.getCarrito();
    }
}

