package MartinBonari.Proyecto.Final.POO;

import MartinBonari.Proyecto.Final.POO.manager.ManagerEcommerce;
import MartinBonari.Proyecto.Final.POO.modelo.Usuario;
import MartinBonari.Proyecto.Final.POO.modelo.Administrador;
import MartinBonari.Proyecto.Final.POO.enumerado.NivelAdministrador;

public class PruebaLogin {

    public static void main(String[] args) {

        ManagerEcommerce manager = new ManagerEcommerce();

        // 1. Inicializar administrador SUPERIOR
        manager.inicializarAdministradorSuperior(
                "12345678", "Administrador Principal",
                "admin@polenta.com", "Polenta12345"
        );

        // 2. Iniciar sesión
        Usuario usuario = manager.iniciarSesion(
                "admin@polenta.com", "Polenta12345"
        );

        System.out.println("Sesión iniciada: " + usuario.getNombre());

        // 3. Registrar administrador COMUN
        Administrador superior = (Administrador) usuario;

        manager.registrarAdministrador(
                "87654321", "Administrador Secundario",
                "admin2@polenta.com", "Polenta54321",
                NivelAdministrador.COMUN, superior
        );

        System.out.println("Administrador común registrado correctamente.");

        // 4. Cerrar sesión
        manager.cerrarSesion();

        System.out.println("Sesión cerrada.");
        
        try {
            Usuario usuarioComun = manager.iniciarSesion(
                "admin2@polenta.com",
                "Polenta54321"
            );

            manager.registrarAdministrador(
                "11222333",
                "Administrador Tercero",
                "admin3@polenta.com",
                "Polenta12345",
                NivelAdministrador.COMUN,
                (Administrador) usuarioComun
            );

        } catch (IllegalArgumentException e) {
            System.out.println("Acceso rechazado: " + e.getMessage());
        }

        try {
            manager.registrarAdministrador(
                    "11222333", "Otro Administrador",
                    "admin3@polenta.com", "Polenta98765",
                    NivelAdministrador.COMUN, superior
            );
        } catch (IllegalArgumentException e) {
            System.out.println("Acceso rechazado: " + e.getMessage());
        }
        
        try {
            manager.iniciarSesion(
                "admin@polenta.com",
                "ContraseñaIncorrecta123"
            );
        } catch (IllegalArgumentException e) {
            System.out.println("Acceso rechazado: " + e.getMessage());
        }
    }
}