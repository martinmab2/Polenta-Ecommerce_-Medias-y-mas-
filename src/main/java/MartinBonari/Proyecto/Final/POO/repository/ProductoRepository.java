
package MartinBonari.Proyecto.Final.POO.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import MartinBonari.Proyecto.Final.POO.modelo.Producto;

public interface ProductoRepository extends JpaRepository<Producto, Long> {

    Optional<Producto> findByCodigoIgnoreCase(String codigo);

    boolean existsByCodigoIgnoreCase(String codigo);
}
