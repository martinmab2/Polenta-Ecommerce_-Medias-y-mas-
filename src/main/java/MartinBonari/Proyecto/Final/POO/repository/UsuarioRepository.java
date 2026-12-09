
package MartinBonari.Proyecto.Final.POO.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import MartinBonari.Proyecto.Final.POO.modelo.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    Optional<Usuario> findByEmailIgnoreCase(String email);

    boolean existsByDniIgnoreCaseOrEmailIgnoreCase(String dni, String email);
}

