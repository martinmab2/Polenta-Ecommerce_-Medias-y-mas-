
package MartinBonari.Proyecto.Final.POO.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import MartinBonari.Proyecto.Final.POO.enumerado.NivelAdministrador;
import MartinBonari.Proyecto.Final.POO.modelo.Administrador;

public interface AdministradorRepository extends JpaRepository<Administrador, Long> {

    boolean existsByNivel(NivelAdministrador nivel);
}
