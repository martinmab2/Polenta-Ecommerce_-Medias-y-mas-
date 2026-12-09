
package MartinBonari.Proyecto.Final.POO.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import MartinBonari.Proyecto.Final.POO.modelo.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
}
