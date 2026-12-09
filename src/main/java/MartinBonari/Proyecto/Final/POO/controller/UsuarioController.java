
package MartinBonari.Proyecto.Final.POO.controller;

import java.util.Map;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import MartinBonari.Proyecto.Final.POO.manager.ManagerLoginEcommerce;
import MartinBonari.Proyecto.Final.POO.modelo.Usuario;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    private final ManagerLoginEcommerce managerLogin;

    public UsuarioController(ManagerLoginEcommerce managerLogin) {
        this.managerLogin = managerLogin;
    }

    @PostMapping("/clientes")
    public String registrarCliente(@RequestBody Map<String, String> datos) {

        managerLogin.registrarCliente(
                datos.get("dni"),
                datos.get("nombre"),
                datos.get("email"),
                datos.get("password")
        );

        return "Cliente registrado correctamente";
    }

    @PostMapping("/login")
    public Map<String, Object> iniciarSesion(
            @RequestBody Map<String, String> datos) {

        Usuario usuario = managerLogin.iniciarSesion(
                datos.get("email"),
                datos.get("password")
        );

        return Map.of(
                "id", usuario.getId(),
                "nombre", usuario.getNombre(),
                "email", usuario.getEmail(),
                "tipo", usuario.getClass().getSimpleName()
        );
    }

    @PostMapping("/logout")
    public String cerrarSesion() {
        managerLogin.cerrarSesion();
        return "Sesión cerrada correctamente";
    }
}

