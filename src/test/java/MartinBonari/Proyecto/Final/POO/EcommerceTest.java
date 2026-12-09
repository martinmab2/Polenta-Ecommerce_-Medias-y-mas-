package MartinBonari.Proyecto.Final.POO;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import MartinBonari.Proyecto.Final.POO.enumerado.NivelAdministrador;
import MartinBonari.Proyecto.Final.POO.excepcion.*;
import MartinBonari.Proyecto.Final.POO.manager.*;
import MartinBonari.Proyecto.Final.POO.modelo.*;
import MartinBonari.Proyecto.Final.POO.repository.CategoriaRepository;
import MartinBonari.Proyecto.Final.POO.repository.ClienteRepository;
import MartinBonari.Proyecto.Final.POO.repository.CompraRepository;
import MartinBonari.Proyecto.Final.POO.repository.ProductoRepository;
import jakarta.transaction.Transactional;

/**
 * Pruebas unitarias generales del ecommerce Polenta. Se agrupan las pruebas de
 * todos los managers en un único archivo.
 */

@SpringBootTest
@Transactional
class EcommerceTest {
	private Categoria categoria;
	@Autowired
	private ManagerProducto managerProducto;
	@Autowired
	private ManagerLoginEcommerce login;
	@Autowired
	private ManagerCashback cashback;
	@Autowired
	private ManagerCarrito managerCarrito;
	@Autowired
	private ClienteRepository clienteRepository;
	@Autowired
	private CompraRepository compraRepository;
	@Autowired
	private CategoriaRepository categoriaRepository;
	@Autowired
	private ProductoRepository productoRepository;

	private Categoria nuevaCategoria(String nombre, String codigo) {
		return new Categoria(nombre, codigo);
	}

	private MediaSoquete soquete(int stock, String codigo, double precio, Categoria cat, int talle) {
		return new MediaSoquete(stock, codigo, "Soquete " + codigo, "Algodon", precio, cat, talle);
	}

	private MediaLarga larga(int stock, String codigo, double precio, Categoria cat, String talle) {
		return new MediaLarga(stock, codigo, "Media larga " + codigo, "Algodon", precio, cat, talle);
	}

	private void prepararCatalogo() {
		categoria = nuevaCategoria("Deportivas", "CAT-01");
		managerProducto.registrarCategoria(categoria);
	}

	@Nested
	class PruebasManagerProducto {
		@BeforeEach
		void preparar() {
			prepararCatalogo();
		}

		@Test
		void registraCategoriaCorrectamente() {
			Categoria otra = nuevaCategoria("Invierno", "CAT-02");
			assertDoesNotThrow(() -> managerProducto.registrarCategoria(otra));
		}

		@Test
		void rechazaCategoriaNula() {
			assertThrows(DatosInvalidosException.class, () -> managerProducto.registrarCategoria(null));
		}

		@Test
		void rechazaCategoriaDuplicada() {
			assertThrows(RecursoDuplicadoException.class,
					() -> managerProducto.registrarCategoria(nuevaCategoria("Otra", "CAT-01")));
		}

		@Test
		void registraProductoTest() {
			MediaSoquete producto = soquete(10, "MED-01", 5000, categoria, 40);
			managerProducto.registrarProducto(producto);
			assertSame(producto, categoria.getProductos().get(0));
			assertSame(categoria, producto.getCategoria());
			assertSame(producto, managerProducto.obtenerProductoRegistrado(producto));
		}

		@Test
		void rechazaProductoConCategoriaNoRegistrada() {
			Categoria falsa = nuevaCategoria("Falsa", "CAT-99");
			assertThrows(RecursoNoEncontradoException.class,
					() -> managerProducto.registrarProducto(soquete(5, "MED-02", 3000, falsa, 39)));
		}

		@Test
		void rechazaProductoDuplicado() {
			MediaSoquete producto = soquete(10, "MED-01", 5000, categoria, 40);
			managerProducto.registrarProducto(producto);
			assertThrows(RecursoDuplicadoException.class,
					() -> managerProducto.registrarProducto(soquete(5, "med-01", 3000, categoria, 39)));
		}

		@Test
		void rechazaRangoDeTalleVacio() {
			assertThrows(DatosInvalidosException.class,
					() -> managerProducto.registrarProducto(larga(5, "LAR-01", 4000, categoria, " ")));
		}

		@Test
		void rechazaDatosInvalidosProducto() {
			assertThrows(DatosInvalidosException.class,
					() -> managerProducto.registrarProducto(soquete(-1, "MED-02", 3000, categoria, 39)));
			assertThrows(DatosInvalidosException.class,
					() -> managerProducto.registrarProducto(soquete(5, "MED-03", 0, categoria, 39)));
			assertThrows(DatosInvalidosException.class,
					() -> managerProducto.registrarProducto(soquete(5, "MED-04", 3000, categoria, 61)));
		}

		@Test
		void modificaCategoria() {
			MediaSoquete original = soquete(10, "MED-01", 5000, categoria, 40);
			managerProducto.registrarProducto(original);
			Categoria invierno = nuevaCategoria("Invierno", "CAT-02");
			managerProducto.registrarCategoria(invierno);
			managerProducto.modificarProducto(soquete(15, "MED-01", 6500, invierno, 41));
			assertEquals(15, original.getStock());
			assertEquals(6500, original.getPrecio());
			assertSame(invierno, original.getCategoria());
			assertTrue(categoria.getProductos().isEmpty());
			assertEquals(1, invierno.getProductos().size());
			assertSame(original, invierno.getProductos().get(0));
		}

		@Test
		void ModificarProductoInexistente() {
			assertThrows(RecursoNoEncontradoException.class,
					() -> managerProducto.modificarProducto(soquete(5, "NO-EXISTE", 3000, categoria, 39)));
		}

		@Test
		void EliminarCategoriaConProductos() {
			managerProducto.registrarProducto(soquete(5, "MED-01", 3000, categoria, 39));
			assertThrows(DatosInvalidosException.class, () -> managerProducto.eliminarCategoria(categoria));
		}

		@Test
		void eliminaProductoTest() {
			MediaSoquete producto = soquete(5, "MED-01", 3000, categoria, 39);
			managerProducto.registrarProducto(producto);
			managerProducto.eliminarProducto(producto);
			assertTrue(categoria.getProductos().isEmpty());
			assertDoesNotThrow(() -> managerProducto.eliminarCategoria(categoria));
		}
	}

	@Nested
	class PruebasManagerLogin {
		@BeforeEach
		void preparar() {
			login.cerrarSesion();
		}

		@Test
		void registraClienteEIniciaSesion() {
			login.registrarCliente("123", "Cliente", "cliente@mail.com", "Cliente12345");
			Usuario usuario = login.iniciarSesion("CLIENTE@mail.com", "Cliente12345");
			assertInstanceOf(Cliente.class, usuario);
			assertNotNull(((Cliente) usuario).getCarrito());
			assertSame(usuario, login.getUsuarioAutenticado());
		}

		@Test
		void rechazaDniOEmailDuplicado() {
			login.registrarCliente("123", "Cliente", "cliente@mail.com", "Cliente12345");
			assertThrows(RecursoDuplicadoException.class,
					() -> login.registrarCliente("123", "Otro", "otro@mail.com", "Otro123456"));
			assertThrows(RecursoDuplicadoException.class,
					() -> login.registrarCliente("456", "Otro", "CLIENTE@mail.com", "Otro123456"));
		}

		@Test
		void rechazaPasswordDebil() {
			assertThrows(DatosInvalidosException.class,
					() -> login.registrarCliente("123", "Cliente", "c@mail.com", "corta"));
			assertThrows(DatosInvalidosException.class,
					() -> login.registrarCliente("124", "Cliente", "d@mail.com", "sololetras"));
		}

		@Test
		void rechazaCredencialesIncorrectasTest() {
			login.registrarCliente("123", "Cliente", "cliente@mail.com", "Cliente12345");
			assertThrows(CredencialesInvalidasException.class,
					() -> login.iniciarSesion("cliente@mail.com", "Incorrecta123"));
			assertNull(login.getUsuarioAutenticado());
		}

		@Test
		void registraAdministradorComunSoloConSuperiorAutenticado() {
			login.inicializarAdminSuperior("111", "Superior", "sup@mail.com", "Superior123");
			assertThrows(PermisoDenegadoException.class, () -> login.registrarAdministrador("222", "Comun",
					"comun@mail.com", "Comun123456", NivelAdministrador.COMUN, null));
			Administrador superior = (Administrador) login.iniciarSesion("sup@mail.com", "Superior123");
			login.registrarAdministrador("222", "Comun", "comun@mail.com", "Comun123456", NivelAdministrador.COMUN,
					superior);
			assertNotNull(login.iniciarSesion("comun@mail.com", "Comun123456"));
		}

		@Test
		void rechazaCrearSegundoAdministradorSuperior() {
			login.inicializarAdminSuperior("111", "Superior", "sup@mail.com", "Superior123");
			assertThrows(DatosInvalidosException.class,
					() -> login.inicializarAdminSuperior("222", "Otro", "otro@mail.com", "Otro123456"));
		}
	}

	@Nested
	class PruebasManagerPromociones {
		private ManagerPromociones promociones;
		private Cliente cliente;

		@BeforeEach
		void preparar() {
			prepararCatalogo();
			promociones = new ManagerPromociones();
			cliente = new Cliente("123", "Cliente", "cliente@mail.com", "Cliente12345");
		}

		@Test
		void aplicaDescuentoDeSoquetesEnVerano() {
			MediaSoquete producto = soquete(20, "MED-01", 1000, categoria, 40);
			cliente.getCarrito().agregarProducto(new ItemCarrito(producto, 3));
			assertEquals(150, promociones.calcularDescuento(cliente.getCarrito(), LocalDate.of(2026, 12, 15)), 0.001);
		}

		@Test
		void aplicaDescuentoDeMediasLargasEnInvierno() {
			MediaLarga producto = larga(20, "LAR-01", 1000, categoria, "38-42");
			cliente.getCarrito().agregarProducto(new ItemCarrito(producto, 5));
			assertEquals(550, promociones.calcularDescuento(cliente.getCarrito(), LocalDate.of(2026, 7, 15)), 0.001);
		}

		@Test
		void aplicaDescuentoPorVolumen() {
			MediaSoquete producto = soquete(20, "MED-01", 1000, categoria, 40);
			cliente.getCarrito().agregarProducto(new ItemCarrito(producto, 10));
			assertEquals(2000, promociones.calcularDescuento(cliente.getCarrito(), LocalDate.of(2026, 12, 15)), 0.001);
		}

		@Test
		void rechazaCarritoOFechaNulos() {
			assertThrows(DatosInvalidosException.class, () -> promociones.calcularDescuento(null, LocalDate.now()));
			assertThrows(DatosInvalidosException.class,
					() -> promociones.calcularDescuento(cliente.getCarrito(), null));
		}
	}

	@Nested
	class PruebasManagerCashback {
		private Cliente cliente;

		@BeforeEach
		void preparar() {
			cliente = new Cliente("123", "Cliente", "cliente@mail.com", "Cliente12345");
			cliente = clienteRepository.save(cliente);
		}

		@Test
		void noOtorgaCashbackSiNoSuperaCompraMinima() {
			assertEquals(0, cashback.calcularCashback(cliente, 30000), 0.001);
		}

		@Test
		void calculaDocePorCiento() {
			assertEquals(12000, cashback.calcularCashback(cliente, 100000), 0.001);
		}

		@Test
		void respetaLimiteMensual() {
			Categoria categoria = new Categoria("Deportivas", "CAT-01");
			categoria = categoriaRepository.save(categoria);
			MediaSoquete producto = new MediaSoquete(20, "MED-01", "Soquete", "Algodon", 100000, categoria, 40);
			producto = productoRepository.save(producto);
			Compra anterior = new Compra(100000, 100000, 10000, List.of(new DetalleCompra(producto, 1, 100000)),
					cliente);
			compraRepository.save(anterior);
			assertEquals(5000, cashback.calcularCashback(cliente, 100000), 0.001);
		}

		@Test
		void rechazaClienteNuloOTotalNegativo() {
			assertThrows(DatosInvalidosException.class, () -> cashback.calcularCashback(null, 50000));
			assertThrows(DatosInvalidosException.class, () -> cashback.calcularCashback(cliente, -1));
		}
	}

	@Nested
	class PruebasManagerCarrito {
		private Cliente cliente;
		private MediaSoquete producto;

		@BeforeEach
		void preparar() {
			prepararCatalogo();
			cliente = new Cliente("123", "Cliente", "cliente@mail.com", "Cliente12345");
			cliente = clienteRepository.save(cliente);
			producto = soquete(10, "MED-01", 5000, categoria, 40);
			managerProducto.registrarProducto(producto);
		}

		@Test
		void agregaProductoYAcumulaCantidad() {
			managerCarrito.agregarProducto(cliente, producto, 2);
			managerCarrito.agregarProducto(cliente, producto, 3);
			assertEquals(1, cliente.getCarrito().getItems().size());
			assertEquals(5, cliente.getCarrito().getItems().get(0).getCantidad());
		}

		@Test
		void rechazaCantidadCeroONegativa() {
			assertThrows(DatosInvalidosException.class, () -> managerCarrito.agregarProducto(cliente, producto, 0));
			assertThrows(DatosInvalidosException.class, () -> managerCarrito.agregarProducto(cliente, producto, -1));
		}

		@Test
		void rechazaCantidadAcumuladaMayorAlStock() {
			managerCarrito.agregarProducto(cliente, producto, 7);
			assertThrows(StockInsuficienteException.class, () -> managerCarrito.agregarProducto(cliente, producto, 4));
			assertEquals(7, cliente.getCarrito().getItems().get(0).getCantidad());
		}

		@Test
		void rechazaProductoNoRegistrado() {
			MediaSoquete ajeno = soquete(10, "MED-99", 5000, categoria, 40);
			assertThrows(RecursoNoEncontradoException.class, () -> managerCarrito.agregarProducto(cliente, ajeno, 1));
		}

		@Test
		void modificarCantidadRespetaStock() {
			managerCarrito.agregarProducto(cliente, producto, 2);
			assertThrows(StockInsuficienteException.class,
					() -> managerCarrito.modificarCantidad(cliente, producto, 11));
			managerCarrito.modificarCantidad(cliente, producto, 5);
			assertEquals(5, cliente.getCarrito().getItems().get(0).getCantidad());
		}

		@Test
		void calculaSubtotalYEliminaProducto() {
			managerCarrito.agregarProducto(cliente, producto, 2);
			assertEquals(10000, managerCarrito.consultarSubtotal(cliente), 0.001);
			managerCarrito.eliminarProducto(cliente, producto);
			assertEquals(0, managerCarrito.consultarSubtotal(cliente), 0.001);
		}

		@Test
		void finalizaCompraActualizaStockHistorialYCarrito() {
			managerCarrito.agregarProducto(cliente, producto, 2);
			Compra compra = managerCarrito.finalizarCompra(cliente);
			assertNotNull(compra);
			assertEquals(10000, compra.getTotalSinDescuento(), 0.001);
			assertEquals(2, compra.getDetalleDeLaCompra().get(0).getCantidad());
			assertEquals(8, producto.getStock());
			assertTrue(cliente.getCarrito().getItems().isEmpty());
			assertEquals(1, cliente.getCompras().size());
			assertEquals(1, managerCarrito.consultarComprasGenerales().size());
		}

		@Test
		void noFinalizaCompraSiElStockDisminuyoLuegoDeAgregarAlCarrito() {
			managerCarrito.agregarProducto(cliente, producto, 2);
			producto.setStock(1);
			assertThrows(StockInsuficienteException.class, () -> managerCarrito.finalizarCompra(cliente));
			assertEquals(1, producto.getStock());
			assertEquals(2, cliente.getCarrito().getItems().get(0).getCantidad());
			assertTrue(cliente.getCompras().isEmpty());
		}

		@Test
		void rechazaRegistrarCompraNula() {
			assertThrows(DatosInvalidosException.class, () -> managerCarrito.registrarCompra(null));
		}

		@Test
		void noPermiteFinalizarCarritoVacio() {
			assertThrows(CarritoVacioException.class, () -> managerCarrito.finalizarCompra(cliente));
		}

		@Test
		void historialGeneralNoPuedeModificarseDesdeAfuera() {
			managerCarrito.agregarProducto(cliente, producto, 1);
			managerCarrito.finalizarCompra(cliente);
			assertThrows(UnsupportedOperationException.class, () -> managerCarrito.consultarComprasGenerales().clear());
		}

		@Test
		void rechazaManagersNulosEnConstructor() {
			assertThrows(DatosInvalidosException.class,
					() -> new ManagerCarrito(managerProducto, null, cashback, clienteRepository, compraRepository));
		}
	}

}