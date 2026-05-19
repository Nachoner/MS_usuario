package cl.duoc.usuarios.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import cl.duoc.usuarios.model.Direccion;

@Repository
public interface DireccionRepository extends JpaRepository<Direccion, Integer> {

    //Buscar direccion por usuario
    Optional<Direccion> findByUsuarioId(Integer idUsuario);
}