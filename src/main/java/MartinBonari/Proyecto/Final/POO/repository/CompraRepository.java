
package MartinBonari.Proyecto.Final.POO.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import MartinBonari.Proyecto.Final.POO.modelo.Compra;

public interface CompraRepository extends JpaRepository<Compra, Long> {

    List<Compra> findByCliente_Id(Long clienteId);

    List<Compra> findByCliente_IdAndFechaBetween(
        Long clienteId,
        LocalDateTime inicio,
        LocalDateTime fin
    );
}
