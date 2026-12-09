
package MartinBonari.Proyecto.Final.POO.manager;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import MartinBonari.Proyecto.Final.POO.enumerado.NivelAdministrador;
import MartinBonari.Proyecto.Final.POO.excepcion.*;
import MartinBonari.Proyecto.Final.POO.modelo.*;
import MartinBonari.Proyecto.Final.POO.repository.UsuarioRepository;
import MartinBonari.Proyecto.Final.POO.repository.AdministradorRepository;

@Service
public class ManagerLoginEcommerce {

    private final UsuarioRepository usuarioRepository;
    private final AdministradorRepository administradorRepository;
    private Usuario usuarioAutenticado;
    public ManagerLoginEcommerce(
            UsuarioRepository usuarioRepository,
            AdministradorRepository administradorRepository) {
        this.usuarioRepository = usuarioRepository;
        this.administradorRepository = administradorRepository;
    }

    @Transactional
    public void inicializarAdminSuperior(String dni, String nombre, String email, String password) {
        if (administradorRepository.existsByNivel(NivelAdministrador.SUPERIOR)) {
            throw new DatosInvalidosException("Ya existe administrador superior del sistema");
        }
        validarDatosUsuario(dni, nombre, email, password);
        Administrador administrador = new Administrador(dni, nombre, email, password,NivelAdministrador.SUPERIOR, null
        );
        administradorRepository.save(administrador);
    }

    @Transactional
    public void registrarCliente(String dni, String nombre, String email, String password) {
        validarDatosUsuario(dni, nombre, email, password);
        Cliente cliente = new Cliente(dni, nombre, email, password);
        usuarioRepository.save(cliente);
    }

    @Transactional
    public void registrarAdministrador(String dni, String nombre, String email, String password,NivelAdministrador nivel, Administrador superior) {
        validarPermisos();
        validarDatosUsuario(dni, nombre, email, password);
        validarDatosUsuarioAdministrador(nivel, superior);
        Administrador superiorRegistrado = null;
        if (nivel == NivelAdministrador.COMUN) {
            superiorRegistrado = administradorRepository.findById(superior.getId()).orElseThrow(() -> new RecursoNoEncontradoException("El administrador superior no está registrado"));
        }
        Administrador administrador = new Administrador(dni, nombre, email, password, nivel, superiorRegistrado);
        administradorRepository.save(administrador);
    }

    @Transactional(readOnly = true)
    public Usuario iniciarSesion(String email, String password) {
        cerrarSesion();
        Usuario usuario = buscarUsuarioPorEmail(email);
        if (!usuario.validarCredenciales(password, email)) {
            throw new CredencialesInvalidasException("Las credenciales son incorrectas");
        }
        this.usuarioAutenticado = usuario;
        return usuario;
    }
    public void cerrarSesion() {
        this.usuarioAutenticado = null;
    }
    public Usuario getUsuarioAutenticado() {
        return usuarioAutenticado;
    }

    private Usuario buscarUsuarioPorEmail(String email) {
        if (email == null || email.isBlank()) {
            throw new DatosInvalidosException("El email es nulo o está vacío");
        }
        return usuarioRepository.findByEmailIgnoreCase(email).orElseThrow(() -> new RecursoNoEncontradoException("Usuario no registrado"));
    }

    private void validarDatosUsuario(String dni, String nombre, String email, String password) {
        if (dni == null || dni.isBlank()|| nombre == null || nombre.isBlank()|| email == null || email.isBlank()) {
            throw new DatosInvalidosException("Los datos del usuario no pueden estar vacíos");
        }
        if (usuarioRepository.existsByDniIgnoreCaseOrEmailIgnoreCase(dni, email)) {
            throw new RecursoDuplicadoException("Los datos pertenecen a un usuario que está registrado");
        }
        validarPassword(password);
    }

    private void validarPassword(String password) {
        if (password == null || password.isBlank()) {
            throw new DatosInvalidosException("La contraseña no puede estar vacía o nula");
        }
        if (password.length() < 10) {
            throw new DatosInvalidosException("La contraseña debe tener al menos diez caracteres");
        }
        if (!password.matches(".*[a-zA-Z].*")|| !password.matches(".*\\d.*")) {
            throw new DatosInvalidosException("La contraseña debe contener letras y números");
        }
    }

    private void validarDatosUsuarioAdministrador(NivelAdministrador nivel, Administrador superior) {
        if (nivel == null) {
            throw new DatosInvalidosException("El nivel es nulo");
        }
        if (nivel == NivelAdministrador.SUPERIOR) {
            if (superior != null) {
                throw new DatosInvalidosException("El administrador superior no puede tener superiores");
            }
            throw new DatosInvalidosException("No se puede registrar otro administrador superior");
        }
        if (superior == null) {
            throw new DatosInvalidosException("El administrador común debe tener un superior");
        }
        if (superior.getNivel() != NivelAdministrador.SUPERIOR) {
            throw new DatosInvalidosException("El superior debe ser un administrador SUPERIOR");
        }
        if (superior.getId() == null|| !administradorRepository.existsById(superior.getId())) {
            throw new RecursoNoEncontradoException("El administrador superior no está registrado");
        }
    }

    private void validarPermisos() {
        if (!(usuarioAutenticado instanceof Administrador administrador)) {
            throw new PermisoDenegadoException(
                "Se necesitan permisos de usuario administrador");
        }
        if (!administrador.esSuperior()) {
            throw new PermisoDenegadoException(
                "Se necesitan permisos de administrador superior");
        }
    }
}
