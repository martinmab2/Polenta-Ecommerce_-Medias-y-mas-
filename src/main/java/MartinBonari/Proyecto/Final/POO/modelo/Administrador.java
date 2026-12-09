
package MartinBonari.Proyecto.Final.POO.modelo;

import MartinBonari.Proyecto.Final.POO.enumerado.NivelAdministrador;

import jakarta.persistence.*;

@Entity
@Table(name = "administradores")
@PrimaryKeyJoinColumn(name = "usuario_id")
public class Administrador extends Usuario {

    @ManyToOne
    @JoinColumn(name = "administrador_superior_id")
    private Administrador administradorSuperior;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private NivelAdministrador nivel;

    protected Administrador() {
    }

    public Administrador(String dni, String nombre, String email,
                         String password, NivelAdministrador nivel,
                         Administrador administradorSuperior) {
        super(dni, nombre, email, password);
        this.nivel = nivel;
        this.administradorSuperior = administradorSuperior;
    }
    public Administrador getSuperior() {
        return administradorSuperior;
    }
    public NivelAdministrador getNivel() {
        return nivel;
    }
    public boolean esSuperior() {
        return this.nivel == NivelAdministrador.SUPERIOR;
    }
}
