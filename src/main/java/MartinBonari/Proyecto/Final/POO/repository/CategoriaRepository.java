
package MartinBonari.Proyecto.Final.POO.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import MartinBonari.Proyecto.Final.POO.modelo.Categoria;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {

    Optional<Categoria> findByCodigoIgnoreCase(String codigo);

    boolean existsByCodigoIgnoreCase(String codigo);
}
