package MartinBonari.Proyecto.Final.POO;

import MartinBonari.Proyecto.Final.POO.manager.ManagerLoginEcommerce;
import MartinBonari.Proyecto.Final.POO.modelo.Administrador;
import MartinBonari.Proyecto.Final.POO.modelo.Cliente;
import MartinBonari.Proyecto.Final.POO.modelo.Usuario;
import MartinBonari.Proyecto.Final.POO.enumerado.NivelAdministrador;

public class PruebaLogin {

    public static void main(String[] args) {

        ManagerLoginEcommerce manager = new ManagerLoginEcommerce();

        // 1. Inicializar administrador superior
        manager.inicializarAdminSuperior(
            "12345678",
            "Administrador Principal",
            "admin@polenta.com",
            "Polenta12345"
        );

        // 2. Impedir un segundo administrador superior
        try {
            manager.inicializarAdminSuperior(
                "11111111",
                "Segundo Superior",
                "admin3@polenta.com",
                "Polenta12345"
            );
        } catch (IllegalArgumentException e) {
            System.out.println("Inicialización rechazada: " + e.getMessage());
        }

        // 3. Iniciar sesión como administrador superior
        Usuario usuario = manager.iniciarSesion(
            "admin@polenta.com",
            "Polenta12345"
        );

        System.out.println("Sesión iniciada: " + usuario.getNombre());

        Administrador superior = (Administrador) usuario;

        // 4. Registrar administrador común
        manager.registrarAdministrador(
            "87654321",
            "Administrador Secundario",
            "admin2@polenta.com",
            "Polenta54321",
            NivelAdministrador.COMUN,
            superior
        );

        System.out.println("Administrador común registrado correctamente.");

        // 5. Comprobar que nadie sin sesión pueda registrar administradores
        manager.cerrarSesion();

        try {
            manager.registrarAdministrador(
                "11222333",
                "Administrador Tercero",
                "admin4@polenta.com",
                "Polenta12345",
                NivelAdministrador.COMUN,
                superior
            );
        } catch (IllegalArgumentException e) {
            System.out.println("Acceso rechazado: " + e.getMessage());
        }

        // 6. Comprobar que un administrador común no tenga permisos
        Usuario usuarioComun = manager.iniciarSesion(
            "admin2@polenta.com",
            "Polenta54321"
        );

        try {
            manager.registrarAdministrador(
                "11222333",
                "Administrador Tercero",
                "admin4@polenta.com",
                "Polenta12345",
                NivelAdministrador.COMUN,
                (Administrador) usuarioComun
            );
        } catch (IllegalArgumentException e) {
            System.out.println("Acceso rechazado: " + e.getMessage());
        }

        // 7. Comprobar contraseña incorrecta
        try {
            manager.iniciarSesion(
                "admin@polenta.com",
                "ContraseñaIncorrecta123"
            );
        } catch (IllegalArgumentException e) {
            System.out.println("Acceso rechazado: " + e.getMessage());
        }

        // 8. Comprobar email duplicado
        try {
            manager.registrarCliente(
                "22333444",
                "Cliente de prueba",
                "admin@polenta.com",
                "Cliente12345"
            );
        } catch (IllegalArgumentException e) {
            System.out.println("Registro rechazado: " + e.getMessage());
        }

        // 9. Comprobar DNI duplicado
        try {
            manager.registrarCliente(
                "12345678",
                "Cliente de prueba",
                "cliente@polenta.com",
                "Cliente12345"
            );
        } catch (IllegalArgumentException e) {
            System.out.println("Registro rechazado: " + e.getMessage());
        }

        // 10. Registrar un cliente correctamente
        manager.registrarCliente(
            "33444555",
            "Martín Cliente",
            "martin@polenta.com",
            "Cliente12345"
        );

        Usuario usuarioCliente = manager.iniciarSesion(
            "martin@polenta.com",
            "Cliente12345"
        );

        if (usuarioCliente instanceof Cliente cliente) {
            System.out.println("Cliente registrado: " + cliente.getNombre());
            System.out.println("Carrito inicializado: " + (cliente.getCarrito() != null));
        }

        manager.cerrarSesion();
    }
    
    
}