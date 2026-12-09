
package MartinBonari.Proyecto.Final.POO.modelo;

import jakarta.persistence.*;

@Entity
@Table(name = "usuarios")
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String dni;

    @Column(nullable = false)
    private String nombre;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String password;

    protected Usuario() {
    }

    public Usuario(String dni, String nombre, String email, String password) {
        this.dni = dni;
        this.nombre = nombre;
        this.email = email;
        this.password = password;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEmail() {
        return email;
    }

    public Long getId() {
        return id;
    }

    public String getDni() {
        return dni;
    }

    public boolean validarCredenciales(String password, String email) {
        return this.email.equalsIgnoreCase(email)
                && this.password.equals(password);
    }

    public void actualizarPassword(String nuevoPassword) {
        this.password = nuevoPassword;
    }
}
